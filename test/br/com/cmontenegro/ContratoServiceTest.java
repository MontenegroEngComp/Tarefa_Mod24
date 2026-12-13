package br.com.cmontenegro;

import br.com.cmontenegro.dao.ContratoDao;
import br.com.cmontenegro.dao.mocks.ContratoDaoMock;
import br.com.cmontenegro.service.ContratoService;
import br.com.cmontenegro.service.IContratoService;
import java.util.List;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ContratoServiceTest {

    private ContratoDaoMock dao;
    private IContratoService service;

    // Executado antes de cada teste: cada um começa com um mock e um serviço novos.
    @Before
    public void preparar() {
        dao = new ContratoDaoMock();
        service = new ContratoService(dao);
    }

    @Test
    public void salvarTest() {
        String retorno = service.salvar();
        Assert.assertEquals("Sucesso", retorno);
        Assert.assertEquals(List.of("salvar"), dao.getOperacoes());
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
        Assert.assertEquals(List.of("excluir"), dao.getOperacoes());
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
        Assert.assertEquals(List.of("atualizar"), dao.getOperacoes());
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
        Assert.assertEquals(List.of("buscar"), dao.getOperacoes());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void esperadoErroNoBuscarComBancoDeDadosTest() {
        IContratoService serviceComBanco = new ContratoService(new ContratoDao());
        serviceComBanco.buscar();
    }

    @Test(expected = IllegalArgumentException.class)
    public void esperadoErroAoCriarServicoSemDaoTest() {
        new ContratoService(null);
    }
}
