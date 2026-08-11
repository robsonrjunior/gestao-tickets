package com.github.robsonrjunior.gestao.tickets.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.primefaces.selenium.AbstractPrimePage;

public class KanbanPage extends AbstractPrimePage {

    public static final String OPEN = "kanbanForm:openDropZone";
    public static final String IN_PROGRESS = "kanbanForm:inProgressDropZone";
    public static final String CLOSED = "kanbanForm:closedDropZone";

    @Override
    public String getLocation() {
        return "kanban.xhtml";
    }

    private By dropZoneSelector(String columnId) {
        return By.cssSelector("#" + columnId.replace(":", "\\:"));
    }

    private By ticketInColumn(String columnId, String ticketId) {
        return By.cssSelector("#" + columnId.replace(":", "\\:") + " [data-ticket-id='" + ticketId + "']");
    }

    public boolean hasCards(String columnId) {
        return !getWebDriver()
            .findElement(dropZoneSelector(columnId))
            .findElements(By.cssSelector("[data-ticket-id]"))
            .isEmpty();
    }

    public String firstTicketId(String columnId) {
        return getWebDriver()
            .findElement(dropZoneSelector(columnId))
            .findElement(By.cssSelector("[data-ticket-id]"))
            .getDomAttribute("data-ticket-id");
    }

    public boolean containsTicketId(String columnId, String ticketId) {
        return !getWebDriver().findElements(ticketInColumn(columnId, ticketId)).isEmpty();
    }

    public void dragTicketTo(String ticketId, String sourceColumnId, String targetColumnId) {
        WebElement card = getWebDriver().findElement(ticketInColumn(sourceColumnId, ticketId));
        WebElement target = getWebDriver().findElement(dropZoneSelector(targetColumnId));
        new Actions(getWebDriver()).dragAndDrop(card, target).perform();
    }
}
