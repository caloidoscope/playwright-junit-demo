package org.caloidoscope.test.ui.testdata;

public record FormInputTestCaseFactory(String firstName, String lastName, String phone,
                                       String country, String email, String password, boolean shouldPass)
{
    public static FormInputTestCaseFactory valid() {
        return new FormInputTestCaseFactory(
                "Carlo",
                "Licup",
                "1234567890",
                "Philippines",
                "user@example.com",
                "validPass123",
                true
        );
    }

    public static FormInputTestCaseFactory invalidEmail() {
        return new FormInputTestCaseFactory(
                "Carlo",
                "Licup",
                "1234567890",
                "Philippines",
                "not-an-email",
                "validPass123",
                false
        );
    }

    public static FormInputTestCaseFactory missingPhone() {
        return new FormInputTestCaseFactory(
                "Carlo",
                "Licup",
                "",
                "Philippines",
                "user@example.com",
                "validPass123",
                false
        );
    }

    public static FormInputTestCaseFactory shortPassword() {
        return new FormInputTestCaseFactory(
                "Carlo",
                "Licup",
                "1234567890",
                "Philippines",
                "user@example.com",
                "123",
                false
        );
    }
}
