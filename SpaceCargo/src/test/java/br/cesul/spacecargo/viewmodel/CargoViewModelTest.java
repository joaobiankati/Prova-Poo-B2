package br.cesul.spacecargo.viewmodel;

import br.cesul.spacecargo.config.MongoConfig;
import br.cesul.spacecargo.model.CargoModel;
import br.cesul.spacecargo.repository.CargoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CargoViewModelTest {

    private CargoRepository repo;
    private CargoListViewModel vm;

    @BeforeEach
    void setup() {
        repo = new CargoRepository(MongoConfig.database(), "cargos_vm_test");
        repo.deleteAll();
        vm = new CargoListViewModel(repo);
    }

    @Test
    @DisplayName("addNew deve BLOQUEAR dados inválidos e reportar ERRO")
    void addNew_invalidData() {
        vm.addNew("Carga Teste", "Marte", -5.0);

        assertTrue(vm.getItems().isEmpty(), "Lista deve estar vazia após dados inválidos");
        assertFalse(vm.errorProperty().get().isEmpty(), "Erro deve ser reportado");
    }

    @Test
    @DisplayName("addNew deve SALVAR dados válidos e ATUALIZAR a lista")
    void addNew_validData() {
        vm.addNew("Carga Válida", "Marte", 100.0);

        assertEquals(1, vm.getItems().size(), "Lista deve ter 1 item");
        assertTrue(vm.errorProperty().get().isEmpty(), "Erro deve estar vazio");
    }

    @Test
    @DisplayName("loadAll deve preencher a lista com dados do banco")
    void loadAll_populatesList() {
        repo.save(new CargoModel("Carga 1", "Lua", 50.0, false));
        repo.save(new CargoModel("Carga 2", "Marte", 100.0, true));

        vm.loadAll();

        assertEquals(2, vm.getItems().size(), "Lista deve ter 2 itens");
    }
}
