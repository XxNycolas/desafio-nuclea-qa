package tests;

import base.AmazonTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;

public class AmazonHomeTest extends AmazonTest {

    @Test
    public void testeSugestao() {
        HomePage homePage = new HomePage(driver);
        homePage.typeInSearch("Iphone 16");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assertions.assertTrue(
                homePage.waitAndGetSuggestions().size() > 0,
                "As sugestões de autocomplete deveriam aparecer."
        );
    }

    @Test
    public void testeMenuNavegacao() {
        HomePage homePage = new HomePage(driver);
        Assertions.assertTrue(
                homePage.waitAndGetSuggestions().size()>0,
                "O menu navegação deveria estar visivel."
        );
    }
}
