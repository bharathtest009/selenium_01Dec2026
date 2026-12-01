package hooks;

import io.cucumber.java.*;
import org.openqa.selenium.*;
import base.BaseClass;

import java.io.*;

public class Hooks extends BaseClass {
    @AfterStep
    public void shot(Scenario s) {
        try {
            ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        } catch (Exception e) {
        }
    }
}