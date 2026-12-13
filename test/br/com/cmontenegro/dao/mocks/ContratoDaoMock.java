package br.com.cmontenegro.dao.mocks;

import br.com.cmontenegro.dao.IContratoDao;
import java.util.ArrayList;
import java.util.List;

// Substitui o banco de dados nos testes: responde sem gravar nada e anota o que foi chamado.
public class ContratoDaoMock implements IContratoDao {

    private final List<String> operacoes = new ArrayList<>();

    @Override
    public void salvar() {
        operacoes.add("salvar");
    }

    @Override
    public void excluir() {
        operacoes.add("excluir");
    }

    @Override
    public void atualizar() {
        operacoes.add("atualizar");
    }

    @Override
    public String buscar() {
        operacoes.add("buscar");
        return "Contrato 1";
    }

    public List<String> getOperacoes() {
        return operacoes;
    }
}
