package br.cesul.spacecargo.viewmodel;

import br.cesul.spacecargo.model.CargoModel;
import br.cesul.spacecargo.repository.CargoRepository;
import br.cesul.spacecargo.utils.CargoValidators;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

/**
 * Gerenciar estado (items, loading, error) e regras de negócio.
 */
public class CargoListViewModel {
    private final ObservableList<CargoModel> items = FXCollections.observableArrayList();
    private final BooleanProperty loading = new SimpleBooleanProperty(false);
    private final StringProperty error = new SimpleStringProperty("");

    private final CargoRepository repo;

    public CargoListViewModel(CargoRepository repo) {
        this.repo = repo;
    }

    /**
     * Carrega dados do banco para a tabela.
     */
    public void loadAll() {
        loading.set(true);
        error.set("");
        try {
            List<CargoModel> result = repo.findAll();
            items.setAll(result);
        } catch (Throwable ex) {
            error.set(ex.getMessage());
        } finally {
            loading.set(false);
        }
    }

    /**
     * Adiciona nova carga.
     */
    public void addNew(String desc, String dest, double weight) {
        if (!CargoValidators.notBlank(desc)) {
            error.set("Descrição inválida");
            return;
        }
        if (!CargoValidators.validDestination(dest)) {
            error.set("Destino inválido");
            return;
        }
        if (!CargoValidators.validWeight(weight)) {
            error.set("Peso inválido");
            return;
        }

        loading.set(true);
        error.set("");
        try {
            CargoModel cargo = new CargoModel(desc, dest, weight, false);
            repo.save(cargo);
            items.setAll(repo.findAll());
        } catch (Throwable ex) {
            error.set(ex.getMessage());
        } finally {
            loading.set(false);
        }
    }

    /**
     * Alterna status frágil.
     */
    public void toggleFragile(String id) {
        loading.set(true);
        try {
            repo.toggleFragile(id);
            items.setAll(repo.findAll());
        } catch (Throwable ex) {
            error.set(ex.getMessage());
        } finally {
            loading.set(false);
        }
    }

    /**
     * Atualiza peso.
     */
    public void updateWeight(String id, double newWeight) {
        if (!CargoValidators.validWeight(newWeight)) {
            error.set("Peso inválido");
            return;
        }

        loading.set(true);
        try {
            repo.updateWeight(id, newWeight);
            items.setAll(repo.findAll());
        } catch (Throwable ex) {
            error.set(ex.getMessage());
        } finally {
            loading.set(false);
        }
    }

    // GETTERS DAS PROPERTIES (Para o Controller fazer Bind)

    public ObservableList<CargoModel> getItems() {
        return items;
    }

    public BooleanProperty loadingProperty() {
        return loading;
    }

    public StringProperty errorProperty() {
        return error;
    }
}
