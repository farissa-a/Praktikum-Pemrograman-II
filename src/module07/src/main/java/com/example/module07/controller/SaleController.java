package com.example.module07.controller;

import com.example.module07.model.Book;
import com.example.module07.model.Customer;
import com.example.module07.model.Sale;
import com.example.module07.service.BookService;
import com.example.module07.service.CustomerService;
import com.example.module07.service.SaleService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;

import java.time.LocalDate;

public class SaleController {
    @FXML private ComboBox<Customer> customerCombo;
    @FXML private ComboBox<Book> bookCombo;
    @FXML private TextField quantityField;
    @FXML private DatePicker saleDatePicker;
    @FXML private Label totalLabel;

    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, String> customerNameColumn;
    @FXML private TableColumn<Sale, String> bookTitleColumn;
    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> totalPriceColumn;
    @FXML private TableColumn<Sale, LocalDate> saleDateColumn;

    private final SaleService saleService = new SaleService();
    private final CustomerService customerService = new CustomerService();
    private final BookService bookService = new BookService();

    @FXML
    public void initialize() {
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        bookTitleColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        totalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        saleDateColumn.setCellValueFactory(new PropertyValueFactory<>("saleDate"));

        customerCombo.setConverter(new StringConverter<>() {
            @Override
            public String toString(Customer customer) {
                return customer == null ? "" : customer.getName();
            }

            @Override
            public Customer fromString(String string) {
                return null;
            }
        });

        bookCombo.setConverter(new StringConverter<>() {
            @Override
            public String toString(Book book) {
                return book == null ? "" : book.getTitle();
            }

            @Override
            public Book fromString(String string) {
                return null;
            }
        });

        bookCombo.valueProperty().addListener((obs, oldValue, newValue) -> updateTotal());
        quantityField.textProperty().addListener((obs, oldValue, newValue) -> updateTotal());

        saleTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, selectedSale) -> {
                    if (selectedSale != null) {
                        selectCustomer(selectedSale.getCustomerId());
                        selectBook(selectedSale.getBookId());
                        quantityField.setText(String.valueOf(selectedSale.getQuantity()));
                        saleDatePicker.setValue(selectedSale.getSaleDate());
                    }
                }
        );

        refreshOptions();
    }

    public void refreshOptions() {
        customerCombo.setItems(customerService.findAllCustomers());
        bookCombo.setItems(bookService.findAllBooks());
        loadSales();
        clearFields();
    }

    private void loadSales() {
        saleTable.setItems(saleService.findAllSales());
    }

    private void clearFields() {
        customerCombo.setValue(null);
        bookCombo.setValue(null);
        quantityField.clear();
        saleDatePicker.setValue(LocalDate.now());
        totalLabel.setText("0");
        saleTable.getSelectionModel().clearSelection();
    }

    private void selectCustomer(int customerId) {
        for (Customer customer : customerCombo.getItems()) {
            if (customer.getCustomerId() == customerId) {
                customerCombo.setValue(customer);
                return;
            }
        }
    }

    private void selectBook(int bookId) {
        for (Book book : bookCombo.getItems()) {
            if (book.getBookId() == bookId) {
                bookCombo.setValue(book);
                return;
            }
        }
    }

    private void updateTotal() {
        Book book = bookCombo.getValue();
        try {
            int quantity = Integer.parseInt(quantityField.getText().trim());
            double total = (book == null) ? 0 : book.getPrice() * quantity;
            totalLabel.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            totalLabel.setText("0");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private Sale buildSale(int saleId) {
        Customer customer = customerCombo.getValue();
        Book book = bookCombo.getValue();
        if (customer == null || book == null) {
            throw new IllegalArgumentException("Customer and book must be selected.");
        }
        int quantity = Integer.parseInt(quantityField.getText().trim());
        double total = book.getPrice() * quantity;
        return new Sale(saleId, quantity, total, saleDatePicker.getValue(),
                customer.getCustomerId(), book.getBookId());
    }

    @FXML
    private void handleAddSale() {
        try {
            saleService.addSale(buildSale(0));
            loadSales();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Quantity must be a number.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleEditSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to edit.");
            return;
        }

        try {
            saleService.updateSale(buildSale(selected.getSaleId()));
            loadSales();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Quantity must be a number.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to delete.");
            return;
        }

        saleService.deleteSale(selected.getSaleId());
        loadSales();
        clearFields();
    }
}