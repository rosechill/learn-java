package programmer.zaman.now.application;

import programmer.zaman.now.data.LoginRequest;
import programmer.zaman.now.error.ValidationException;
import programmer.zaman.now.util.ValidatonUtil;

public class ValidationApp {
    public static void main(String[] args) {

        LoginRequest loginRequest = new LoginRequest("bagas", "password");

        try {
            ValidatonUtil.validate(loginRequest);
            System.out.println("Data valid");
        } catch (ValidationException | NullPointerException | IllegalArgumentException exception) {
            System.out.println("Data tidak valid: " + exception.getMessage());
        } finally {
            System.out.println("tetap dipanggil walau tidak error");
        }

        LoginRequest loginRequest2 = new LoginRequest(null, null);
        ValidatonUtil.validateRuntime(loginRequest2);

    }
}
