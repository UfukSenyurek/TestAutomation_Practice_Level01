package com.UfukS.PROJECT_EXPERIMENTS_n_EXAMPLES;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * EGEMSOFT Ekstra / Bonus Görev (İsteğe Bağlı)
 * 
 * API 1: Get All Products List
 * API URL: https://automationexercise.com/api/productsList
 * Request Method: GET
 * Response Code: 200
 * 
 * Görev: Yukarıdaki API uç noktasına GET isteği atarak dönen cevaptaki
 * ilk 10 ürünün adını (product name) konsola yazdıran kurguyu oluşturunuz.
 */
public class ApiBonusTask {


    WebDriver driver =new ChromeDriver();

    @Test
    public void testGetFirstTenProducts() {
        System.out.println("---  testGetFirstTenProducts initiating ---\n====================================\n");
        try {

            driver.get("https://automationexercise.com/api/productsList");
            String rawJson = driver.findElement(By.tagName("body")).getText();

            if (!rawJson.contains("\"responseCode\": 200")) {
                throw new IllegalStateException("Response kodu 200 degil hata olustu ");
            }

            String[] parts = rawJson.split("\"name\": \"");

            if (parts.length < 2) {
                throw new RuntimeException("Urun bulunamadi.");
            }

            System.out.println("--- İlk 10 Urun listesi ---");

            for (int i = 1; i <= 10 && i < parts.length; i++) {
                String productName = parts[i].substring(0, parts[i].indexOf("\""));
                System.out.println(i + ". Urun: " + productName);
            }

        } catch (Exception e) {
            System.err.println("An error occurred during execution.");
            throw new RuntimeException("Test execution failed: " + e.getMessage(), e);
        }finally {
            driver.quit();
            System.out.println("====================================\n---  testGetFirstTenProducts done Browser Closed --- ");


        }
    }




}
