package org.caloidoscope.test.ui;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.caloidoscope.test.ui.components.FormFields;
import org.caloidoscope.test.ui.testdata.FormInputTestCaseFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.caloidoscope.test.ui.components.FormFields.*;
import static org.junit.jupiter.api.Assertions.*;

import static org.caloidoscope.test.ui.testdata.FormInputTestCaseFactory.*;

public class RegistrationFormTest extends BaseUITest{

    static Stream<FormInputTestCaseFactory> inputTestCases() {
        return Stream.of(
                valid(),
                invalidEmail(),
                missingPhone(),
                shortPassword()
        );
    }

    @BeforeEach
    void setup() {
        page = browser.newPage();
        page.navigate("https://qa-practice.netlify.app/bugs-form");
    }


    @ParameterizedTest
    @EnumSource(FormFields.class)
    void testInputRequirement(FormFields field) {
        Locator label = locateLabel(page, field);
        Locator input = locateInput(page, field);

        boolean isRequired = (boolean) input.evaluate("el => el.hasAttribute('required')");
        String labelText = label.textContent();
        if (field.isRequired()) {
            assertTrue(labelText.contains("*"),
                    "Bug: Input with id '" + field.name() +
                            "' is expected to be required but label is missing '*'");
            assertTrue(isRequired,
                    "Bug: Input with id '" + field.name() +
                            "' is expected to be required but missing 'required'");
        } else {
            assertFalse(labelText.contains("*"),
                    "Bug: Input with id '" + field.name() +
                            "' is not expected to be required but label has '*'");
            assertFalse(isRequired,
                    "Bug: Input with id '" + field.name() +
                            "' is not expected to be required but has 'required'");
        }
    }

    @ParameterizedTest
    @EnumSource(FormFields.class)
    void testInputValidation(FormFields field) {
        if(field.getPattern() != null) {
            Locator input = locateInput(page, field);
            String actualPattern = input.getAttribute("pattern");
            assertEquals(field.getPattern(), actualPattern,
                    "Bug:'"+input+"' is expected to have pattern '" +
                            field.getPattern() + "' but is '" + actualPattern + "'");
        }
    }

    @ParameterizedTest
    @EnumSource(FormFields.class)
    void testInputType(FormFields field) {
        Locator input = locateInput(page, field);
        boolean isSelect = input.evaluate("el => el.tagName").toString().equals("select");
        if(!isSelect) {
            String actualType = input.getAttribute("type");
            assertEquals(field.getInputType(), actualType,
                    "Bug: '"+input+"' is expected to be of type '"
                            + field.getInputType() + "' but is '" + actualType + "'");
        }
    }

    @ParameterizedTest
    @EnumSource(FormFields.class)
    void testLabelText(FormFields field) {
        Locator label = locateLabel(page, field);
        String actualText = label.textContent();
        assertEquals(field.getLabelText(),actualText,"Bug: '" + label + "' has wrong label text");
    }

    @ParameterizedTest
    @MethodSource("inputTestCases")
    void testFormSubmission(FormInputTestCaseFactory testCase) {
        locateInput(page,FIRST_NAME).fill(testCase.firstName());
        locateInput(page,LAST_NAME).fill(testCase.lastName());
        locateInput(page,PHONE).fill(testCase.phone());
        locateInput(page,COUNTRY).selectOption(testCase.country());
        locateInput(page,EMAIL).fill(testCase.email());
        locateInput(page,PASSWORD).fill(testCase.password());
        locateInput(page,AGREE_TERMS).click();
        locateInput(page,EMAIL).fill(testCase.email());
        page.click("button#registerBtn");

        if (testCase.shouldPass()) {
            Locator message = page.locator("div#message");
            assertThat(message).containsText("Successfully registered the following information");
        } else {
            assertTrue(page.locator("form:invalid").count() > 0
                            || page.locator(".error").count() > 0,
                    "Expected invalid case to fail: " + testCase);
        }
    }

    static Locator locateInput(Page page, FormFields field){
        Locator locator = page.locator(field.getInputSelector());
        if(locator.count() == 0){
            fail("Bug: " + field.getInputSelector() + " is not found");
        }
        return locator;
    }

    static Locator locateLabel(Page page, FormFields field){
        Locator locator = page.locator(field.getLabelSelector());
        if(locator.count() == 0){
            fail("Bug: " + field.getLabelSelector() + " is not found");
        }
        else if (locator.count() > 1){
            fail("Bug: Expected exactly 1 '" + field.getLabelSelector() + "', but found " + locator.count());
        }
        return locator;
    }

    @AfterEach
    void teardown() {
        page.close();
    }

}
