package com.juaracoding.pertemuan10;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class AppTest {

    @Test(enabled = false)
    public void addTest() throws InterruptedException {
        Calculator calculator = new Calculator();
        int expected = 30;
        int actual = calculator.add(10, 20);
        Assert.assertEquals(actual, expected);
    }

    @Ignore
    @Test(enabled = false)
    public void substractTest() {
        Calculator calculator = new Calculator();
        int expected = -10;
        int actual = calculator.substract(10, 20);
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void signinMustBeSuccessTest() throws Exception {
        String username = "andibudiman";
        String password = "123qwe";
        SignIn signIn = new SignIn();

        Assert.assertTrue(signIn.auth(username, password));
    }

    @Test(expectedExceptions = Exception.class)
    public void signInWithInvalidUsernameTest() throws Exception {
        String username = "fail_username";
        String password = "123qwe";
        SignIn signIn = new SignIn();
        signIn.auth(username, password);
    }

    @Test(expectedExceptions = Exception.class)
    public void signInWithInvalidPasswordTest() throws Exception {
        String username = "andibudiman";
        String password = "123dvorak";
        SignIn signIn = new SignIn();
        signIn.auth(username, password);
    }

    @Test
    public void signInWithEmptyCredentialTest() {

        String username = "";
        String password = "";
        SignIn signIn = new SignIn();

        try {
            signIn.auth(username, password);
            Assert.fail("Seharusnya lempar Exception, tapi tidak terjadi");
        } catch (Exception e) {
            // Test dianggap sukses kalau pesannya sesuai
            Assert.assertEquals(e.getMessage(), "Data tidak boleh kosong");
            Reporter.log("Pesan error diterima: " + e.getMessage(), true);
            System.out.println("Pesan error diterima: " + e.getMessage());
        }

    }

}