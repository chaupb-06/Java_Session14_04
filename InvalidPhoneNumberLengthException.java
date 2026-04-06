package bt04;

public class InvalidPhoneNumberLengthException extends Exception {
    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }
    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Ký tự không hợp lệ!");
        }
        if (!phone.matches("[0-9]+")) {
            throw new InvalidPhoneNumberLengthException("Ký tự không hợp lệ!");
        }
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Số điện thoại phải bao gồm 10 số!");
        }
    }
}
