package org.caloidoscope.test.ui.components;

public enum FormFields {
    FIRST_NAME(
            "input#firstName",
            "label[for='firstName']",
            false,
            "text",
            null,
            "First Name"),
    LAST_NAME(
            "input#lastName",
            "label[for='lastName']",
            true,
            "text",
            null,
            "Last Name*"),
    PHONE(
            "input#phone",
            "label[for='phone']",
            true,
            "tel",
            "\\d{10,}",
            "Phone Number*"),
    COUNTRY(
            "select#country",
            "label[for='country']",
            false,
            null,
            null, "Country"),
    EMAIL(
            "input#emailAddress",
            "label[for='emailAddress']",
            true,
            "email",
            null, "Email Address*"),
    PASSWORD(
            "input#password",
            "label[for='password']",
            true,
            "password",
            "^.{6,20}$", "Password*"),
    AGREE_TERMS(
            "input#agreeTerms",
            "label[for='agreeTerms']",
            true,
            "checkbox",
            null, "I agree with the terms and conditions*");

    private final String inputSelector;
    private final String labelSelector;
    private final boolean required;
    private final String inputType; // optional
    private final String pattern;
    private final String labelText;// optional

    FormFields(String selector, String labelSelector, boolean required, String inputType, String pattern, String labelText) {
        this.inputSelector = selector;
        this.labelSelector = labelSelector;
        this.required = required;
        this.inputType = inputType;
        this.pattern = pattern;
        this.labelText = labelText;
    }

    public String getInputSelector() {
        return inputSelector;
    }

    public String getLabelSelector() {
        return labelSelector;
    }

    public boolean isRequired() {
        return required;
    }

    public String getInputType() {
        return inputType;
    }

    public String getPattern() {
        return pattern;
    }

    public String getLabelText() {
        return labelText;
    }
}
