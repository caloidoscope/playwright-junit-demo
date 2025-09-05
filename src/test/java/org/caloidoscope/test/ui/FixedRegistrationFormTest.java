package org.caloidoscope.test.ui;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.BeforeEach;

public class FixedRegistrationFormTest extends RegistrationFormTest {

    @BeforeEach
    void fixPage() {

        Locator phoneLabel = page.locator("label", new Page.LocatorOptions().setHasText("Phone"));
        if (phoneLabel.count() == 1) {
            phoneLabel.evaluate("el => el.setAttribute('for','phone')");
            phoneLabel.evaluate("el => el.textContent = 'Phone Number*'");
        }

        Locator countryLabel = page.locator("label", new Page.LocatorOptions().setHasText("Country"));
        if (countryLabel.count() == 1) {
            countryLabel.evaluate("el => el.setAttribute('for','country')");
        }

        Locator agreeTermsLabel = page.locator("label", new Page.LocatorOptions().setHasText("I agree with the terms and conditions"));
        if (agreeTermsLabel.count() == 1) {
            agreeTermsLabel.evaluate("el => el.setAttribute('for','agreeTerms')");
            agreeTermsLabel.evaluate("el => el.textContent = 'I agree with the terms and conditions*'");
        }

        Locator emailLabel = page.locator("label", new Page.LocatorOptions().setHasText("Email"));
        if (emailLabel.count() == 1) {
            emailLabel.evaluate("el => el.setAttribute('for','emailAddress')");
            emailLabel.evaluate("el => el.textContent = 'Email Address*'");
        }

        Locator passwordLabel = page.locator("label", new Page.LocatorOptions().setHasText("Password"));
        if (passwordLabel.count() == 1) {
            passwordLabel.evaluate("el => el.setAttribute('for','password')");
        }


        Locator lastNameInput = page.locator("#lastName");
        if (lastNameInput.count() == 1) {
            lastNameInput.evaluate("el => el.setAttribute('required','true')");
        }

        Locator countryInput = page.locator("#countries_dropdown_menu");
        if (countryInput.count() == 1) {
            countryInput.evaluate("el => el.setAttribute('id','country')");
        }


        Locator emailInput = page.locator("#emailAddress");
        if (emailInput.count() == 1) {
            emailInput.evaluate("el => el.setAttribute('type','email')");
            emailInput.evaluate("el => el.setAttribute('required','true')");
        }


        Locator passwordInput = page.locator("#password");
        if (passwordInput.count() == 1) {
            passwordInput.evaluate("el => el.setAttribute('pattern','^.{6,20}$')");
            passwordInput.evaluate("el => el.setAttribute('type','password')");
            passwordInput.evaluate("el => el.setAttribute('required','true')");
        }

        Locator phoneInput = page.locator("#phone");
        if (phoneInput.count() == 1) {
            phoneInput.evaluate("el => el.setAttribute('pattern','\\\\d{10,}')");
            phoneInput.evaluate("el => el.setAttribute('required','true')");
        }


        Locator termsCheckbox = page.locator("#exampleCheck1");
        if (termsCheckbox.count() == 1) {
            termsCheckbox.evaluate("el => el.setAttribute('required','true')");
            termsCheckbox.evaluate("el => el.removeAttribute('disabled')");
            termsCheckbox.evaluate("el => el.setAttribute('id','agreeTerms')");
        }
    }
}
