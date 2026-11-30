package repositorio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import modelo.Colaborador;
import modelo.ColaboradorComissionado;
import modelo.ColaboradorPadrao;
import modelo.ColaboradorProducao;

/**
 * Persistência dos colaboradores por JDBC em uma tabela única do SQLite (a coluna "tipo" guarda
 * PADRAO, COMISSIONADO ou PRODUCAO). Mantém uma conexão aberta até close().
 */
public class ColaboradorRepositorio implements AutoCloseable {

    /** Script da pasta 06_Banco_Dados, empacotado junto com o sistema. */
    private static final String SCRIPT_CRIAR_TABELA = "/01_criar_tabela.sql";

    private static final String CODIGO_PADRAO = "PADRAO";
    private static final String CODIGO_COMISSIONADO = "COMISSIONADO";
    private static final String CODIGO_PRODUCAO = "PRODUCAO";

    private static final String SQL_INSERIR
            = "INSERT INTO colaborador (matricula, nome, tipo, salario_base,"
            + " valor_vendas, percentual_comissao, quantidade_produzida, valor_por_unidade)"
            + " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ALTERAR
            = "UPDATE colaborador SET nome = ?, tipo = ?, salario_base = ?,"
            + " valor_vendas = ?, percentual_comissao = ?, quantidade_produzida = ?,"
            + " valor_por_unidade = ? WHERE matricula = ?";

    private static final String SQL_BUSCAR
            = "SELECT * FROM colaborador WHERE matricula = ?";

    private static final String SQL_EXISTE
            = "SELECT 1 FROM colaborador WHERE matricula = ?";

    private static final String SQL_EXCLUIR
            = "DELETE FROM colaborador WHERE matricula = ?";

    private static final String SQL_LISTAR
            = "SELECT * FROM colaborador ORDER BY matricula";

    private final Connection conexao;

    /**
     * Abre o banco indicado e cria a tabela, com o script de 06_Banco_Dados, se ela não existir.
     * @param urlJdbc endereço do banco (ex.: "jdbc:sqlite:folha_pagamento.db")
     * @throws RepositorioException se não for possível abrir o banco ou criar a tabela
     */
    public ColaboradorRepositorio(String urlJdbc) {
        Connection nova;
        try {
            nova = DriverManager.getConnection(urlJdbc);
        } catch (SQLException e) {
            throw new RepositorioException("Não foi possível abrir o banco de dados.", e);
        }

        try {
            criarTabela(nova);
        } catch (SQLException e) {
            fecharSemErro(nova);
            throw new RepositorioException("Não foi possível criar a tabela de colaboradores.", e);
        } catch (RuntimeException e) {
            fecharSemErro(nova);
            throw e;
        }
        this.conexao = nova;
    }

    private static void criarTabela(Connection conexao) throws SQLException {
        String sql = lerScript();
        try (Statement st = conexao.createStatement()) {
            st.execute(sql);
        }
    }

    private static String lerScript() {
        try (InputStream in = ColaboradorRepositorio.class.getResourceAsStream(SCRIPT_CRIAR_TABELA)) {
            if (in == null) {
                throw new RepositorioException(
                        "Script do banco não encontrado: " + SCRIPT_CRIAR_TABELA);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RepositorioException("Não foi possível ler o script do banco.", e);
        }
    }

    private static void fecharSemErro(Connection conexao) {
        try {
            conexao.close();
        } catch (SQLException e) {
            // a falha original é a que importa; nada a fazer aqui
        }
    }

    /**
     * Grava um colaborador novo.
     * @param colaborador colaborador a gravar
     * @throws IllegalArgumentException se a matrícula já estiver cadastrada (RN001) ou se o tipo
     *         ainda não for gravado pelo repositório
     */
    public void salvar(Colaborador colaborador) {
        if (existeMatricula(colaborador.getMatricula())) {
            throw new IllegalArgumentException(
                    "Matrícula já cadastrada: " + colaborador.getMatricula() + ".");
        }
        String codigo = codigoDoTipo(colaborador);
        try (PreparedStatement ps = conexao.prepareStatement(SQL_INSERIR)) {
            ps.setInt(1, colaborador.getMatricula());
            preencherDados(ps, colaborador, codigo, 2);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao salvar colaborador.", e);
        }
    }

    /**
     * Altera os dados de um colaborador já gravado.
     * @param colaborador colaborador com os novos valores
     * @throws IllegalArgumentException se a matrícula não existir
     */
    public void alterar(Colaborador colaborador) {
        String codigo = codigoDoTipo(colaborador);
        try (PreparedStatement ps = conexao.prepareStatement(SQL_ALTERAR)) {
            preencherDados(ps, colaborador, codigo, 1);
            ps.setInt(8, colaborador.getMatricula());
            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException(
                        "Colaborador não encontrado: matrícula " + colaborador.getMatricula() + ".");
            }
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao alterar colaborador.", e);
        }
    }

    /**
     * Exclui um colaborador.
     * @param matricula matrícula do colaborador
     * @throws IllegalArgumentException se a matrícula não existir
     */
    public void excluir(int matricula) {
        try (PreparedStatement ps = conexao.prepareStatement(SQL_EXCLUIR)) {
            ps.setInt(1, matricula);
            if (ps.executeUpdate() == 0) {
                throw new IllegalArgumentException(
                        "Colaborador não encontrado: matrícula " + matricula + ".");
            }
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao excluir colaborador.", e);
        }
    }

    /**
     * Busca um colaborador pela matrícula.
     * @param matricula matrícula procurada
     * @return o colaborador, ou null se não existir
     */
    public Colaborador buscarPorMatricula(int matricula) {
        try (PreparedStatement ps = conexao.prepareStatement(SQL_BUSCAR)) {
            ps.setInt(1, matricula);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao buscar colaborador.", e);
        }
    }

    /**
     * Lista todos os colaboradores gravados.
     * @return colaboradores ordenados por matrícula (lista vazia se não houver nenhum)
     */
    public List<Colaborador> listarTodos() {
        List<Colaborador> lista = new ArrayList<>();
        try (Statement st = conexao.createStatement();
                ResultSet rs = st.executeQuery(SQL_LISTAR)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao listar colaboradores.", e);
        }
    }

    /**
     * Informa se já existe um colaborador com a matrícula.
     * @param matricula matrícula procurada
     * @return true se a matrícula já estiver cadastrada
     */
    public boolean existeMatricula(int matricula) {
        try (PreparedStatement ps = conexao.prepareStatement(SQL_EXISTE)) {
            ps.setInt(1, matricula);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao consultar a matrícula.", e);
        }
    }

    /** Fecha a conexão com o banco. */
    @Override
    public void close() {
        try {
            conexao.close();
        } catch (SQLException e) {
            throw new RepositorioException("Erro ao fechar o banco de dados.", e);
        }
    }

    /** Código gravado na coluna "tipo". Tipos novos precisam ser acrescentados aqui (ver Manual Técnico). */
    private static String codigoDoTipo(Colaborador c) {
        if (c instanceof ColaboradorPadrao) {
            return CODIGO_PADRAO;
        }
        if (c instanceof ColaboradorComissionado) {
            return CODIGO_COMISSIONADO;
        }
        if (c instanceof ColaboradorProducao) {
            return CODIGO_PRODUCAO;
        }
        throw new IllegalArgumentException("O banco ainda não guarda o tipo \"" + c.getTipo()
                + "\". Acrescente o tipo em ColaboradorRepositorio.");
    }

    /** Preenche nome, tipo, salário base e campos específicos a partir do índice i. */
    private void preencherDados(PreparedStatement ps, Colaborador c, String codigo, int i)
            throws SQLException {
        ps.setString(i, c.getNome());
        ps.setString(i + 1, codigo);
        ps.setDouble(i + 2, c.getSalarioBase());

        if (c instanceof ColaboradorComissionado) {
            ColaboradorComissionado cc = (ColaboradorComissionado) c;
            ps.setDouble(i + 3, cc.getValorVendas());
            ps.setDouble(i + 4, cc.getPercentualComissao());
        } else {
            ps.setNull(i + 3, Types.REAL);
            ps.setNull(i + 4, Types.REAL);
        }

        if (c instanceof ColaboradorProducao) {
            ColaboradorProducao cp = (ColaboradorProducao) c;
            ps.setInt(i + 5, cp.getQuantidadeProduzida());
            ps.setDouble(i + 6, cp.getValorPorUnidade());
        } else {
            ps.setNull(i + 5, Types.INTEGER);
            ps.setNull(i + 6, Types.REAL);
        }
    }

    private Colaborador mapear(ResultSet rs) throws SQLException {
        int matricula = rs.getInt("matricula");
        String nome = rs.getString("nome");
        double base = rs.getDouble("salario_base");
        String codigo = rs.getString("tipo");

        switch (codigo) {
            case CODIGO_PADRAO:
                return new ColaboradorPadrao(matricula, nome, base);
            case CODIGO_COMISSIONADO:
                return new ColaboradorComissionado(matricula, nome, base,
                        rs.getDouble("valor_vendas"),
                        rs.getDouble("percentual_comissao"));
            case CODIGO_PRODUCAO:
                return new ColaboradorProducao(matricula, nome, base,
                        rs.getInt("quantidade_produzida"),
                        rs.getDouble("valor_por_unidade"));
            default:
                throw new SQLException("Tipo de colaborador desconhecido no banco: " + codigo);
        }
    }
}
