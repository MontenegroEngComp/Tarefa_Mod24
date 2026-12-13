package br.com.cmontenegro.dao;

// O projeto ainda não tem banco de dados, então nenhuma operação funciona aqui.
public class ContratoDao implements IContratoDao {

    @Override
    public void salvar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public void excluir() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public void atualizar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public String buscar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }
}
