package br.cesul.spacecargo.view;

import br.cesul.spacecargo.config.MongoConfig;
import br.cesul.spacecargo.model.CargoModel;
import br.cesul.spacecargo.repository.CargoRepository;
import br.cesul.spacecargo.viewmodel.CargoListViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Apenas liga a tela à ViewModel (Bindings).
 * NÃO implemente regras de negócio aqui.
 */
public class SpaceCargoView {

    @FXML private TextField txtDesc;
    @FXML private TextField txtDest;
    @FXML private Spinner<Double> spnWeight;

    @FXML private TableView<CargoModel> table;
    @FXML private TableColumn<CargoModel, String> colDesc;
    @FXML private TableColumn<CargoModel, String> colDest;
    @FXML private TableColumn<CargoModel, Double> colWeight;
    @FXML private TableColumn<CargoModel, Boolean> colFragile;

    @FXML private ProgressIndicator progress;
    @FXML private Label lblError;

    private CargoListViewModel vm;

    @FXML
    public void initialize() {
        spnWeight.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.1, 1000.0, 10.0, 0.5));

        CargoRepository repo = new CargoRepository(MongoConfig.database());
        vm = new CargoListViewModel(repo);

        table.setItems(vm.getItems());
        progress.visibleProperty().bind(vm.loadingProperty());
        lblError.textProperty().bind(vm.errorProperty());

        colDesc.setCellValueFactory(new PropertyValueFactory<>("description"));
        colDest.setCellValueFactory(new PropertyValueFactory<>("destination"));
        colWeight.setCellValueFactory(new PropertyValueFactory<>("weight"));
        colFragile.setCellValueFactory(new PropertyValueFactory<>("fragile"));

        vm.loadAll();
    }

    @FXML
    public void onAdd() {
        vm.addNew(txtDesc.getText(), txtDest.getText(), spnWeight.getValue());
        
        txtDesc.clear();
        txtDest.clear();
        spnWeight.getValueFactory().setValue(10.0);
    }

    @FXML
    public void onToggle() {
        CargoModel selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            vm.toggleFragile(selected.getId());
            table.refresh();
        }
    }

    @FXML
    public void onUpdate() {
        CargoModel selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            vm.updateWeight(selected.getId(), spnWeight.getValue());
            table.refresh();
        }
    }
}
