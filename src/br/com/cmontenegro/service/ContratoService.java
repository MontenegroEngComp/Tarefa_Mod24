package br.com.cmontenegro.service;

import br.com.cmontenegro.dao.IContratoDao;

public class ContratoService implements IContratoService {

    private final IContratoDao contratoDao;

    public ContratoService(IContratoDao dao) {
        // Sem esta verificação, o erro só apareceria depois, na primeira operação.
        if (dao == null) {
            throw new IllegalArgumentException("O serviço precisa de um DAO");
        }
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }

    @Override
    public String excluir() {
        contratoDao.excluir();
        return "Sucesso";
    }

    @Override
    public String atualizar() {
        contratoDao.atualizar();
        return "Sucesso";
    }

    @Override
    public String buscar() {
        return contratoDao.buscar();
    }
}
