package fantasyfx;

import fantasyfx.utils.FileUtils;

import fantasyfx.model.Item;
import fantasyfx.utils.MessageUtils;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MainController implements Initializable {

    //Tabla y columnas
   @FXML
    private TableView<Item> tbItems;
   @FXML
    private TableColumn<Item, String> txCode;
   @FXML
    private TableColumn<Item, String> txName;
   @FXML
    private TableColumn<Item, String> txType;
   @FXML
    private TableColumn<Item, String> txRarity;
   @FXML
    private TableColumn<Item, LocalDate> txObtained;
   //Campos para introducir datos
   @FXML
    private TextField tfCode;
   @FXML
    private TextField tfName;
   @FXML
    private TextField tfSearch;
   @FXML
    private ComboBox<String> cbType;
   @FXML
    private ComboBox<String> cbRarity;
   @FXML
    private ComboBox<String> cbFilter;
   @FXML
    private Button btnAdd;
   @FXML
    private Button btnDelete;
   @FXML
    private Button btnUpdate;
   @FXML
   private DatePicker dataObtained;

    //Variables
    static List<Item> items;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        //Inicializacmos la tabla y los combo box
        comboBoxesInicialize();
        tableInicialize();

        //Cargamos los items del fichero y ponemos new Array list para que sea mutable
        items = new ArrayList<>(FileUtils.loadItems());

        //Los mostramos en la tabla
        tbItems.setItems(FXCollections.observableArrayList(items));

        //Listener de los combo, comprobamos que es no es null para mandar al switch y que no pete
        cbFilter.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                showFilter(newValue);
            }
        });

    }

    //Inicializamos los comboBox en un método aparte para tenerlo todo más organizado
    public void comboBoxesInicialize(){
        //Creamos los strings de los desplegables
        String[] rareza = {"Common", "Rare", "Epic", "Legendary"};
        String[] tipos = {"Weapon", "Potion", "Artifact", "Armor"};
        String[] filtros = {"Show all items", "Show items of the same type as selected",
                "Show Legendary items", "Show last 5 obtained items", "Show average rarity distribution"};

        //Los inicializamos
        cbType.setItems(FXCollections.observableArrayList(Arrays.asList(tipos)));
        cbRarity.setItems(FXCollections.observableArrayList(Arrays.asList(rareza)));
        cbFilter.setItems(FXCollections.observableArrayList(Arrays.asList(filtros)));
    }

    public void tableInicialize(){
        //Inicializamos la tableView
        tbItems.setPlaceholder(new Label("No Items"));
        txCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        txName.setCellValueFactory(new PropertyValueFactory<>("name"));
        txType.setCellValueFactory(new PropertyValueFactory<>("type"));
        txRarity.setCellValueFactory(new PropertyValueFactory<>("rarity"));
        txObtained.setCellValueFactory(new PropertyValueFactory<>("date"));

    }


    //Método para agregar items
    public void addItem(ActionEvent actionEvent){
        if(anyEmptyField())
            MessageUtils.showError("Error", "It can't be any empty field");
        else
        {
            items.add(new Item(tfCode.getText(),
                    tfName.getText(),
                    cbType.getValue(),
                    cbRarity.getValue(),
                    dataObtained.getValue()));
            tbItems.setItems(FXCollections.observableArrayList(items));
            //Limpiamos los campos
            clearFields();
        }
    }
    //Método para limpiar los campos
    public void clearFields(){
        if(!anyEmptyField()){
            tfCode.clear();
            tfName.clear();
            tfSearch.clear();
            dataObtained.setValue(null);
            cbType.getSelectionModel().clearSelection();
            cbRarity.getSelectionModel().clearSelection();
            //Ponemos esto para que no nos salte excepión
            if (cbFilter != null) {
                cbFilter.getSelectionModel().clearSelection();
                cbFilter.setValue(null); // Esto también asegura que el valor visual sea nulo
            }

        }

    }

    //Método para buscar items en el momento
    public void searchItems(KeyEvent event){
        String filter = tfSearch.getText().toLowerCase();

        if (filter.isEmpty()) {
            tbItems.setItems(FXCollections.observableArrayList(items));
        }
        else{
            List<Item> filteredList = items.stream()
                .filter(it ->
                        it.getCode().toLowerCase().contains(filter) ||
                                it.getName().toLowerCase().contains(filter) ||
                                it.getType().toLowerCase().contains(filter) ||
                                it.getRarity().toLowerCase().contains(filter) ||
                                it.getDate().toString().contains(filter))
                .toList();
            tbItems.setItems(FXCollections.observableArrayList(filteredList));
        }
    }



    //Método para actualizar los items
    public void updateItem(ActionEvent actionEvent){
        Item i = tbItems.getSelectionModel().getSelectedItem();

        if(i == null){
            MessageUtils.showError("Error", "No item selected to update");
        }
        else if(!anyEmptyField()){
            i.setCode(tfCode.getText());
            i.setDate(dataObtained.getValue());
            i.setName(tfName.getText());
            i.setType(cbType.getValue());
            i.setRarity(cbRarity.getValue());

            tbItems.refresh();
        }
        else
            MessageUtils.showError("Error", "All fields must have information");
        clearFields();
    }

    //Método para eliminar items
    public void deleteItem(ActionEvent actionEvent){
        items.remove(tbItems.getSelectionModel().getSelectedItem());

        tbItems.setItems(FXCollections.observableList(items));
    }

    //Método para comprobar que no haya ningún campo vacio.
    public boolean anyEmptyField(){

        return tfCode.getText().isEmpty() || tfName.getText().isEmpty() || cbRarity.getValue() == null
            || cbType.getValue() == null || dataObtained.getValue() == null;
    }

    //Método para filtrar por las distintas opciones, verificamos siempre el null para evitar excepciones
    public void showFilter(String filtro)
    {
        List<Item> filteredList = new ArrayList<>(items);
        switch (filtro)
        {
            //Mostramos los el tipo seleccionado en la vista, sino salta mensaje
            case "Show items of the same type as selected":
                Item selected = tbItems.getSelectionModel().getSelectedItem();
                if (selected != null && selected.getType() != null) {
                    long total = items.stream()
                            .filter(it -> it.getType() != null &&
                                    it.getType().equalsIgnoreCase(selected.getType()))
                            .count();

                    MessageUtils.showMessage("Items with " + selected.getType() + " type",
                            "Total: " + total);

                    filteredList = items.stream()
                            .filter(it -> it.getType() != null &&
                                    it.getType().equalsIgnoreCase(selected.getType()))
                            .toList();
                } else {
                    MessageUtils.showMessage("Error", "No item selected or type is null");
                }
                break;
                //Mostramos los lengendarios
            case "Show Legendary items":
                filteredList = items.stream()
                        .filter(it -> it.getRarity() != null &&
                                it.getRarity().equalsIgnoreCase("Legendary"))
                        .toList();
                break;
                //Mostramos los ultimos 5 obtenidos
            case "Show last 5 obtained items":
                filteredList = items.stream()
                        .filter(it -> it.getDate() != null)
                        .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                        .limit(5)
                        .toList();
                break;
            case "Show average rarity distribution":
                showRarityDistribution(items);
                return;
            //Esta tambien sirve para mostrar todos y evitamos la redundancia.
            default:
                filteredList = items;
                break;

        }
        //Muestra la lista ordenada
        tbItems.setItems(FXCollections.observableList(filteredList));
    }

    //Método para sacar el average
    public static void showRarityDistribution(List<Item> items){
        if (items.isEmpty()) {
            MessageUtils.showMessage("Information", "No items available.");
        }
        else{
            long total = items.size();

            Map<String, Long> rarityCount = items.stream()
                    .collect(Collectors.groupingBy(Item::getRarity, Collectors.counting()));

            // Usa Stream para construir el mensaje con formato
            String message = "Rarity Distribution:\n" +
                    List.of("Common", "Rare", "Epic", "Legendary").stream()
                            .map(rarity -> {
                                long count = rarityCount.getOrDefault(rarity, 0L);
                                double percent = (count * 100.0) / total;
                                return rarity + ": " + String.format("%.2f", percent) + "% (" + count + " items)";
                            })
                            .collect(Collectors.joining("\n"));

            MessageUtils.showMessage("Average Rarity Distribution", message);
        }
    }

    //Método para pasarle la lista de items a la app para guardarlo en ficheros.
    public static List<Item> getItems() {
        return items;
    }

}