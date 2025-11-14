package ejemplofx.ejemplofx;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Book;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

import static java.util.stream.Collectors.toList;

public class HelloController implements Initializable {

    //TODO add @FXML variables
    @FXML
    private TableView<Book> tbBooks;
    @FXML
    private TableColumn<Book, String> tcTitle;
    @FXML
    private TableColumn<Book, String> tcAuthor;
    @FXML
    private  TableColumn<Book, String> tcGenre;
    @FXML
    private  TableColumn<Book, String> tcSeries;
    @FXML
    private TextField txID;
    @FXML
    private TextField txTitle;
    @FXML
    private TextField txAuthor;
    @FXML
    private TextField txGenre;
    @FXML
    private TextField txSeries;
    @FXML
    private ChoiceBox cbOrder;
/*
    @FXML
    private ListView<Book> lvBooks;
*/
    //TODO add a static list with the information

    static List<Book> books;
    List <TextField> listText;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        listText = new ArrayList<>();
        listText.add(txTitle);
        listText.add(txSeries);
        listText.add(txAuthor);
        listText.add(txGenre);
            //TODO read file with books and add them to lvBooks
            loadBooks();

        //TODO listener for the listView
        tbBooks.getSelectionModel().selectedItemProperty()
                .addListener(((observableValue, oldValue, newValue) -> {
                  txID.setText((newValue.getId() + ""));
                  txTitle.setText((newValue.getTitle()));
                  txAuthor.setText(newValue.getAuthor());
                  txGenre.setText(newValue.getGenre());
                  txSeries.setText(newValue.getSeries());
                }));

        //Initialize the tableView
        tbBooks.setPlaceholder(new Label("No books"));
        tcTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        tcAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        tcGenre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        tcSeries.setCellValueFactory(new PropertyValueFactory<>("series"));



        //TODO initialize the choiceBox
        String[] options = {"Series", "Title", "Author", "ID"};
        cbOrder.setItems(FXCollections.observableArrayList(Arrays.asList(options)));

        //TODO listener to the choiceBox
        cbOrder.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, t1) ->
                showOrderedBy(cbOrder.getValue().toString()));


    }
    public void showOrderedBy(String order) {
        //TODO sort the list  in the order received
        switch (order){
            case "Series":
                books.sort((b1, b2) -> b1.getSeries().compareTo(b2.getSeries()));
                break;
            case "Title":
                books.sort((b1,b2) -> b1.getTitle().compareTo(b2.getTitle()));
                break;
            case "Author":
                books.sort((b1,b2) -> b1.getAuthor().compareTo(b2.getAuthor()));
                break;
            case "ID":
                books.sort((b1,b2) -> Integer.compare(b1.getId(), b2.getId()));
        }
        //TODO show the list sorted
        tbBooks.setItems(FXCollections.observableList(books));
        }

    public void loadBooks() {
        //TODO read the file and fill the list books
        books = new ArrayList<>();
        try{
            books.addAll(Files.lines(Paths.get("books.txt")).map(
                    s -> new Book(
                            Integer.parseInt(s.split(";")[0]),
                            s.split(";")[1],
                            s.split(";")[2],
                            s.split(";")[3],
                            s.length() < 5 ? " " : s.split(";")[4])
            ).toList());
        }catch (IOException e){
            throw new RuntimeException(e);
        }
       //TODO set the listView with the list books
        tbBooks.setItems(FXCollections.observableList(books));

    }

    public boolean anyEmptyField()
    {
        //TODO return if any of the textbox is empty

        return txID.getText().isEmpty() || txAuthor.getText().isEmpty() ||
                txTitle.getText().isEmpty() || txGenre.getText().isEmpty();

    }
    public void addBook(ActionEvent actionEvent) {
        //TODO add a new book to the list of books
        //TODO first you have to check the textFields. Any of them can't be empty.
            if(anyEmptyField()){
                writeMessage("Error", "it can't be any empty field");
            }else{
                books.add(new Book(Integer.parseInt(txID.getText()),
                        txTitle.getText(),
                        txAuthor.getText(),
                        txGenre.getText(),
                        txSeries.getText()));
                tbBooks.setItems(FXCollections.observableList(books));
            }
            //TODO set the listview again with books to show the changes

        }


    public void writeMessage(String title, String message) {
        //TODO a function to show a new Alert with the title and  message provided
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.show();
    }
    public void updateBook(ActionEvent actionEvent) {
        //TODO update a book in the list
        if(anyEmptyField()){
            writeMessage("Update Error", "It can't be any empty field");
        }else {
            tbBooks.getSelectionModel().getSelectedItem().setTitle(txTitle.getText());
            tbBooks.getSelectionModel().getSelectedItem().setAuthor(txAuthor.getText());
            tbBooks.getSelectionModel().getSelectedItem().setGenre(txGenre.getText());
            tbBooks.getSelectionModel().getSelectedItem().setSeries(txSeries.getText());
            tbBooks.setItems(FXCollections.observableList(books));
        }

        //TODO set the listview with books again to show the changes

    }

    public void deleteBook(ActionEvent actionEvent) {
        //TODO delete a book of the list
        books.remove(tbBooks.getSelectionModel().getSelectedItem());
        //TODO set the listview with books again to show the changes
        tbBooks.setItems(FXCollections.observableList(books));

    }

    public static void WriteFile() {
        //TODO write en the file the list books in the same format
        try(PrintWriter writer = new PrintWriter("books.txt")){
            books.stream().forEach(b ->
                writer.println(b.write()));


        }catch (FileNotFoundException e){
            throw new RuntimeException(e);
        }
    }


}
