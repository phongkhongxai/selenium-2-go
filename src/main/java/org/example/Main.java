package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebDriver myBrowser; //bien object
        System.out.println("Hello world!");
        System.setProperty("webdriver.edge.driver", "msedgedriver.exe");
        EdgeOptions opt = new EdgeOptions();
        opt.addArguments("--inprivate");

        myBrowser = new EdgeDriver(opt);
        myBrowser.manage().window().maximize();
        myBrowser.get("https://www.google.com/");
        Thread.sleep(4000);
        myBrowser.quit();

    }
}