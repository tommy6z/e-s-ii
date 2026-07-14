package br.unesp.rc.springtutorial.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.unesp.rc.springtutorial.entity.Fisica;
import br.unesp.rc.springtutorial.util.InstanceGenerator;

/**
 * Casos de teste da camada service (Secao 2.5 do tutorial).
 *
 * ATENCAO: os testes estao anotados com @Disabled. Comente a anotacao
 * @Disabled do teste que deseja executar (e lembre-se de trocar o CPF e o
 * usuario, que sao campos unicos no banco).
 */
@SpringBootTest
public class FisicaServiceTest {

    private Fisica entity;

    @Autowired
    private FisicaService fs;

    @Disabled
    @Test
    @DisplayName("FisicaService.save(Fisica)")
    void testSave() {
        entity = InstanceGenerator.getPessoaFisica("222.333.444-55", "user1");

        Fisica f = fs.save(entity);
        System.out.println("----------------------------------------");
        System.out.println(f);
        System.out.println("----------------------------------------");

        assertEquals(entity, f);
    }

    @Disabled
    @Test
    @DisplayName("FisicaService.findByCpf(cpf)")
    void testFindByCpf() {
        entity = InstanceGenerator.getPessoaFisica("222.333.444-55", "user1");

        String cpf = "222.333.444-55";
        Fisica f = fs.findByCpf(cpf);
        System.out.println("Resultado do findByCpf: " + f);

        assertEquals(entity, f);
    }

    @Disabled
    @Test
    @DisplayName("FisicaService.update(Fisica)")
    void testUpdate() {
        String cpf = "222.333.444-55";
        Fisica f = fs.findByCpf(cpf);
        f.setNome("Juca Chaves ATUALIZADO");

        Fisica atualizada = fs.update(f);
        System.out.println("Resultado do update: " + atualizada);

        assertEquals("Juca Chaves ATUALIZADO", atualizada.getNome());
    }

    @Disabled
    @Test
    @DisplayName("FisicaService.delete(Fisica)")
    void testDelete() {
        String cpf = "222.333.444-55";
        Fisica f = fs.findByCpf(cpf);

        fs.delete(f);

        assertEquals(null, fs.findByCpf(cpf));
    }

    @Disabled
    @Test
    @DisplayName("FisicaService.findAll()")
    void testFindAll() {
        Fisica expResult = null;

        List<Fisica> result = fs.findAll();
        for (Fisica f : result) {
            System.out.println("FISICA: " + f);
        }

        assertNotEquals(expResult, result);
    }
}
