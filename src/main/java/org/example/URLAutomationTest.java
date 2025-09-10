package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class URLAutomationTest {

    public static void main(String[] args) {
        // ✅ Do NOT set chromedriver path, Selenium Manager will handle it

        WebDriver driver = new ChromeDriver();

        String[] urls = {
                "https://registration.lycamobile.com.au/en/activate-sim",
                "https://prepay.lycamobile.pt/en/registration/?noheaderfooter=1",
                "https://www.lycamobile.us/en/registration/",
                "https://www.lycamobile.be/en/customer-registration/",
                "https://prepay.lycamobile.dk/en/registration/?noheaderfooter=1",
                "https://prepay.lycamobile.de/en/registration/",
                "https://prepay.lycamobile.fr/en/registration/",
                "https://prepay.lycamobile.ie/en/registration/?noheaderfooter=1",
                "https://reg.lycamobile.it/ITA/Registration",
                "https://www.lyca-mobile.no/en/registration/",
                "https://prepay.lycamobile.nl/en/registration/?noheaderfooter=1",
                "https://prepay.lycamobile.se/en/user-registration/?noheaderfooter=1",
                "https://www.lycamobile.ch/en/registration/",
                "https://prepay.lycamobile.co.uk/en/registration/",
                "https://prepay.lycamobile.at/en/registration/?noheaderfooter=1"
        };

        for (String url : urls) {
            driver.get(url);
            System.out.println("Opened URL: " + url);
            System.out.println("Page Title: " + driver.getTitle());
        }

        driver.quit();
    }
}
