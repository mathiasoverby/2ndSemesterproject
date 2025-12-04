package dk.sdu.ecommerceprototype.shop.frontend;

public class InputValidator {
    public static boolean validateEmail(String email) {
        return email.contains("@");
    }
    public static boolean validateText(String text) {
        return text != null && !text.isEmpty();
    }




}
