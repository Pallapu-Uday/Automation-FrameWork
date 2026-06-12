package testng;

import org.testng.annotations.Test;

public class TestDemo {

    @Test(groups = {"Smoke"})
    public void login() {
        System.out.println("Login Test");
    }

    @Test(groups = {"Regression"})
    public void addToCart() {
        System.out.println("Add to Cart Test");
    }

    @Test(groups = {"Smoke"})
    public void logout() {
        System.out.println("Logout Test");
    }
} 