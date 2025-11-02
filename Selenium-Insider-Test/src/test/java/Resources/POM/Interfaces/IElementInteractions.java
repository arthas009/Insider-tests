package Resources.POM.Interfaces;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public interface IElementInteractions {

    void inputText(By element, String text);

    void clickElement(By element);

    void clickElement(WebElement element);

    void clickBodyAndElement(By element);

    boolean verifyElementExists(By element);

    void hoverElement(By element);

    void hoverElement(WebElement el);

    void bringElementIntoView(By element);

    void bringElementIntoView(WebElement element);

    String getElementText(By element);
}
