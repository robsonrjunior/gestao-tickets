package com.github.robsonrjunior.gestao.tickets.e2e;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.github.robsonrjunior.gestao.tickets.e2e.pages.KanbanPage;
import java.time.Duration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.primefaces.selenium.PrimeSelenium;

class KanbanIT extends AbstractE2eIT {

    @BeforeEach
    void loginAdmin() {
        clearSession();
        loginAsAdmin();
    }

    @Test
    @DisplayName("Dragging a card from OPEN to IN_PROGRESS moves and persists the ticket")
    void dragMovesTicketBetweenColumns() {
        KanbanPage kanban = goTo(KanbanPage.class);

        assertTrue(kanban.hasCards(KanbanPage.OPEN), "OPEN column should have cards");
        String ticketId = kanban.firstTicketId(KanbanPage.OPEN);
        assertFalse(
            kanban.containsTicketId(KanbanPage.IN_PROGRESS, ticketId),
            "ticket should not already be in IN_PROGRESS"
        );

        kanban.dragTicketTo(ticketId, KanbanPage.OPEN, KanbanPage.IN_PROGRESS);
        PrimeSelenium.waitGui()
            .withTimeout(Duration.ofSeconds(15))
            .until(d -> kanban.containsTicketId(KanbanPage.IN_PROGRESS, ticketId));

        assertFalse(
            kanban.containsTicketId(KanbanPage.OPEN, ticketId),
            "ticket should leave the OPEN column after drop"
        );
        assertTrue(
            kanban.containsTicketId(KanbanPage.IN_PROGRESS, ticketId),
            "ticket should move to IN_PROGRESS after drop"
        );

        kanban.dragTicketTo(ticketId, KanbanPage.IN_PROGRESS, KanbanPage.OPEN);
        PrimeSelenium.waitGui()
            .withTimeout(Duration.ofSeconds(15))
            .until(d -> kanban.containsTicketId(KanbanPage.OPEN, ticketId));

        assertTrue(kanban.containsTicketId(KanbanPage.OPEN, ticketId), "ticket should return to OPEN after restore");
    }
}
