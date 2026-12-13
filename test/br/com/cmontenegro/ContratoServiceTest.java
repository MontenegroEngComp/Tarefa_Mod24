package br.com.cmontenegro;

import br.com.cmontenegro.dao.ContratoDao;
import br.com.cmontenegro.dao.mocks.ContratoDaoMock;
import br.com.cmontenegro.service.ContratoService;
import br.com.cmontenegro.service.IContratoService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ContratoServiceTest {

    private IContratoService service;

    // Executado antes de cada teste: cada um começa com um serviço novo.
    @Before
    public void preparar() {
        service = new ContratoService(new ContratoDaoMock());
    }

    @Test
    public void salvarTest() {
        String retorno = service.salvar();
        Assert.assertEquals("Sucesso", retorno);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void esperadoErroNoSalvarComBancoDeDadosTest() {
        IContratoService serviceComBanco = new ContratoService(new ContratoDao());
        serviceComBanco.salvar();
    }

    @Test
    public void excluirTest() {
        String retorno = service.excluir();
        Assert.assertEquals("Sucesso", retorno);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void esperadoErroNoExcluirComBancoDeDadosTest() {
        IContratoService serviceComBanco = new ContratoService(new ContratoDao());
        serviceComBanco.excluir();
    }

    @Test
    public void atualizarTest() {
        String retorno = service.atualizar();
        Assert.assertEquals("Sucesso", retorno);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void esperadoErroNoAtualizarComBancoDeDadosTest() {
        IContratoService serviceComBanco = new ContratoService(new ContratoDao());
        serviceComBanco.atualizar();
    }

    @Test
    public void buscarTest() {
        String retorno = service.buscar();
        Assert.assertEquals("Contrato 1", retorno);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void esperadoErroNoBuscarComBancoDeDadosTest() {
        IContratoService serviceComBanco = new ContratoService(new ContratoDao());
        serviceComBanco.buscar();
    }
}
