package br.com.cmontenegro.dao.mocks;

import br.com.cmontenegro.dao.IContratoDao;

// Substitui o banco de dados nos testes: responde sem gravar nada.
public class ContratoDaoMock implements IContratoDao {

    @Override
    public void salvar() {
    }

    @Override
    public void excluir() {
    }

    @Override
    public void atualizar() {
    }

    @Override
    public String buscar() {
        return "Contrato 1";
    }
}
