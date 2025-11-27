package br.cesul.spacecargo.repository;

import br.cesul.spacecargo.config.MongoConfig;
import br.cesul.spacecargo.model.CargoModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//Classe pronta, nao precisa mexer
class CargoRepositoryTest {

    private CargoRepository repo;

    @BeforeEach
    void setup() {
        repo = new CargoRepository(MongoConfig.database(), "cargos_test");
        repo.deleteAll();
    }

    @Test
    @DisplayName("save + findAll: deve persistir e retornar dados")
    void saveAndFindAll() {
        // ARRANGE
        CargoModel c = new CargoModel("Robô", "Lua", 100.0, false);

        // ACT
        repo.save(c);
        List<CargoModel> list = repo.findAll();

        // ASSERT
        assertEquals(1, list.size());
        assertEquals("Robô", list.get(0).getDescription());
        assertEquals("Lua", list.get(0).getDestination());
    }

    @Test
    @DisplayName("toggleFragile deve alternar o status booleano no banco")
    void toggleFragile() {
        // ARRANGE
        CargoModel c = new CargoModel("Vidro", "Terra", 10.0, false); // Começa false
        repo.save(c);
        String id = c.getId();

        // ACT
        repo.toggleFragile(id);

        // ASSERT
        CargoModel updated = repo.findAll().get(0);
        assertTrue(updated.isFragile(), "Deveria ter mudado para TRUE");

        // ACT 2 (Toggle de volta)
        repo.toggleFragile(id);
        assertFalse(repo.findAll().get(0).isFragile(), "Deveria ter voltado para FALSE");
    }

    @Test
    @DisplayName("updateWeight deve atualizar apenas o peso")
    void updateWeight() {
        // ARRANGE
        CargoModel c = new CargoModel("Ferro", "Marte", 50.0, false);
        repo.save(c);
        String id = c.getId();

        // ACT
        repo.updateWeight(id, 99.9);

        // ASSERT
        CargoModel updated = repo.findAll().get(0);
        assertEquals(99.9, updated.getWeight(), 0.0001);
        assertEquals("Ferro", updated.getDescription(), "Descrição não deve mudar");
    }
}