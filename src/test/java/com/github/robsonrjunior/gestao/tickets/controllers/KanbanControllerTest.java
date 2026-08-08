package com.github.robsonrjunior.gestao.tickets.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KanbanControllerTest {

    @Test
    void parsesTicketIdFromPrefixedDragId() {
        assertEquals(68L, KanbanController.parseTicketId("kanbanForm:j_idt40:0:ticketCard_68"));
    }

    @Test
    void parsesTicketIdFromSimpleDragId() {
        assertEquals(68L, KanbanController.parseTicketId("ticketCard_68"));
    }

    @Test
    void parsesTicketIdFromLargeIdWithDeepPrefix() {
        assertEquals(12345L, KanbanController.parseTicketId("kanbanForm:j_idt40:5:0:ticketCard_12345"));
    }
}
