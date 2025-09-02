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
                homePage.isNavMenuVisible(),
                "O menu navegação deveria estar visivel."
        );
    }
    @Test
    public void testePerformanceCarregamento() {
        long inicio = System.currentTimeMillis();

        driver.get("https://www.amazon.com.br");

        long fim = System.currentTimeMillis();
        long duracao = fim - inicio;

        System.out.println("Tempo de carregamento: " + duracao + " ms");

        Assertions.assertTrue(
                duracao < 4000,
                "A página demorou mais de 4 segundos para carregar!"
                );
    }
}
