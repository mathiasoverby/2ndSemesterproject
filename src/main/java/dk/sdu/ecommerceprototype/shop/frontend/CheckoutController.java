package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.shop.backend.Checkout;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import org.controlsfx.control.textfield.TextFields;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CheckoutController {
    @FXML
    Text TotalLabel;
    private final ShopLogic shopLogic = ShopLogic.getInstance();

    Checkout checkout;
    @FXML
    private Text addressMissingTxt;

    @FXML
    private TextField addressTxtArea;

    @FXML
    private TextField zipTxtArea;

    @FXML
    private TextField cityTxtArea;

    @FXML
    private Button BuyBTN;

    @FXML
    private Button ContinueBTN;

    @FXML
    private Text EmailMissingTxt;

    @FXML
    private TextField EmailTxtArea;

    @FXML
    private Text dateLabel;

    @FXML
    private Text cvcLabel;

    @FXML
    private Label paymentInformationLabel;

    @FXML
    private Text MustBeFilled;

    @FXML
    private TextField firstNameText;

    @FXML
    private TextField lastNameText;

    @FXML
    private Text NewCustomer;

    @FXML
    private Text OrderOverview;

    @FXML
    private Text PhoneNumberMissingTxt;

    @FXML
    private TextField PhoneNumberTxtArea;


    @FXML
    private Text cityMissingLabel;

    @FXML
    private Text firstNameMissingLabel;

    @FXML
    private Text lastNameMissingLabel;

    @FXML
    private Text paymentInformationMissingLabel;

    @FXML
    private Text zipCodeMissingLabel;

    @FXML
    private RadioButton CreditCardBTN, MobilePayBTN, PayPalBTN;
    @FXML
    private PrimaryController primaryController;

    @FXML
    private ToggleGroup toggleGroup;
    @FXML
    private TextField PaymentInformationTxtArea, DateTxtArea, CVCTxtArea;
    @FXML
    private Text dateMissingLabel, cvcMissingLabel;
    @FXML
    private Text NoProductsInBasket;
    @FXML
    private Text orderSentConfirmed;

    private RadioButton selectedBTN;

    private String PaymentOption;

    @FXML
    public void ContinueToPaymentOption() {
        update();
        if (validateCustomerInformation()) {
            showPaymentInformation(true);
        } else {
            showPaymentInformation(false);
        }
    }

    @FXML
    public void PurchaseBTNPressed() {
        update();
        updatePayment(getPaymentOption());
        if (validatePaymentInformation()) {
            CheckoutFinal();
        }
    }

    @FXML
    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    public void init() {
        TotalLabel.setText(String.valueOf(shopLogic.getTotalPrice()));
        toggleGroup = new ToggleGroup();
        PayPalBTN.setToggleGroup(toggleGroup);
        MobilePayBTN.setToggleGroup(toggleGroup);
        CreditCardBTN.setToggleGroup(toggleGroup);
    }


    public String getEmailTxtArea() {
        return EmailTxtArea.getText();
    }

    public String getFirstNameText() {
        return firstNameText.getText();
    }

    public String getLastNameText() {
        return lastNameText.getText();
    }

    public HashMap<String, String> getAddressTxtArea() {
        HashMap<String, String> addressHashMap = new HashMap<>();
        addressHashMap.put("Street", addressTxtArea.getText());
        addressHashMap.put("City", cityTxtArea.getText());
        addressHashMap.put("Zip", zipTxtArea.getText());
        return addressHashMap;
    }

    public String getPhoneNumbeTxtArea() {
        return PhoneNumberTxtArea.getText();
    }

    public String getCVCInformation() {
        return CVCTxtArea.getText();
    }

    public String getDateInformation() {
        return DateTxtArea.getText();
    }

    public String getPaymentInformation() {
        return PaymentInformationTxtArea.getText();
    }

    public String getPaymentOption() {
        return PaymentOption;
    }

    public boolean validateCustomerInformation() {
        return (InputValidator.validateEmail(EmailTxtArea.getText()) && InputValidator.validateText(firstNameText.getText()) && InputValidator.validateText(lastNameText.getText()) && InputValidator.validateText(addressTxtArea.getText()) && InputValidator.validateText(cityTxtArea.getText()) && InputValidator.validateText(zipTxtArea.getText()) && InputValidator.validateText(PhoneNumberTxtArea.getText()));
    }

    public boolean validatePaymentInformation() {
        if (PaymentOption.equals("PayPal") || PaymentOption.equals("MobilePay")) {
            return InputValidator.validateText(PaymentInformationTxtArea.getText());
        }
        return (InputValidator.validateText(PaymentInformationTxtArea.getText()) && InputValidator.validateText(DateTxtArea.getText()) && InputValidator.validateText(CVCTxtArea.getText()));
    }

    public boolean getMissingPaymentInformation(String PaymenOption) {
        if (PaymenOption.equals("Credit Card")) {
            return (InputValidator.validateText(PaymentInformationTxtArea.getText()) && InputValidator.validateText(CVCTxtArea.getText()) && InputValidator.validateText(DateTxtArea.getText()));
        } else {
            return (InputValidator.validateText(PaymentInformationTxtArea.getText()));
        }
    }

    public void update() {
        EmailMissingTxt.setVisible(!InputValidator.validateEmail(EmailTxtArea.getText()));
        firstNameMissingLabel.setVisible(!InputValidator.validateText(firstNameText.getText()));
        lastNameMissingLabel.setVisible(!InputValidator.validateText(lastNameText.getText()));
        addressMissingTxt.setVisible(!InputValidator.validateText(addressTxtArea.getText()));
        cityMissingLabel.setVisible(!InputValidator.validateText(cityTxtArea.getText()));
        zipCodeMissingLabel.setVisible(!InputValidator.validateText(zipTxtArea.getText()));
        PhoneNumberMissingTxt.setVisible(!InputValidator.validateText(PhoneNumberTxtArea.getText()));
    }

    public void showPaymentInformation(boolean x) {
        CreditCardBTN.setVisible(x);
        MobilePayBTN.setVisible(x);
        PayPalBTN.setVisible(x);
        BuyBTN.setVisible(x);
        paymentInformationLabel.setVisible(x);
        PaymentInformationTxtArea.setVisible(x);
    }

    public void updatePayment(String PaymentOption) {
        paymentInformationMissingLabel.setVisible(!InputValidator.validateText(PaymentInformationTxtArea.getText()));

    }

    public void failedOrder() {
        orderSentConfirmed.setText("Your order has been cancelled, please try again later");
        orderSentConfirmed.setFill(Color.RED);
    }

    @FXML
    public void RadioBTNPressed() {
        selectedBTN = (RadioButton) toggleGroup.getSelectedToggle();
        if (selectedBTN != null) {
            PaymentOption = selectedBTN.getText();
        }
        if (selectedBTN.getText().equals("PayPal")) {
            PaymentInformationTxtArea.setPromptText("Fill in paypal e-mail information");
        } else if (selectedBTN.getText().equals("MobilePay")) {
            PaymentInformationTxtArea.setPromptText("Fill in Phone number for payment request");
        } else if (selectedBTN.getText().equals("Credit Card")) {
            PaymentInformationTxtArea.setPromptText("Fill in Credit Card number");
            DateTxtArea.setVisible(true);
            CVCTxtArea.setVisible(true);
            cvcLabel.setVisible(true);
            dateLabel.setVisible(true);
        }
        if (!selectedBTN.getText().equals("Credit Card")) {
            DateTxtArea.setVisible(false);
            CVCTxtArea.setVisible(false);
            dateMissingLabel.setVisible(false);
            cvcMissingLabel.setVisible(false);
            dateLabel.setVisible(false);
            cvcLabel.setVisible(false);
        }
    }

    public void CheckoutFinal() {
        if (getMissingPaymentInformation(PaymentOption)) {
            CreateOrder();
        } else {
            System.out.println("Missing payment information");
        }
    }

    public void CreateOrder() {
        checkout = new Checkout(shopLogic.getBasket(), getFirstNameText(), getLastNameText(), getEmailTxtArea(), getAddressTxtArea(),
                getPhoneNumbeTxtArea(), getPaymentOption(), getPaymentInformation(), getDateInformation(), getCVCInformation());
        shopLogic.checkoutOrder(checkout);
        primaryController.navigateToOrderConfirmation();
    }

    public String GetAllPaymentInformation(String PaymentOption) {
        if (PaymentOption.equals("Credit Card")) {
            return PaymentOption + ": " + getPaymentInformation() + ",cvc: " + getCVCInformation() + ",pin: " + getDateInformation();
        } else return PaymentOption + ": " + getPaymentInformation();

    }

    @Override
    public String toString() {
        return getEmailTxtArea() + "," + getFirstNameText() + "," + getAddressTxtArea() + "," + getPhoneNumbeTxtArea();
    }
}
