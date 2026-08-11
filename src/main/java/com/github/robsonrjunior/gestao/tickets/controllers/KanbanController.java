package com.github.robsonrjunior.gestao.tickets.controllers;

import com.github.robsonrjunior.gestao.tickets.model.Ticket;
import com.github.robsonrjunior.gestao.tickets.model.TicketStatus;
import com.github.robsonrjunior.gestao.tickets.service.TicketService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.primefaces.event.DragDropEvent;

@Named
@ViewScoped
public class KanbanController implements Serializable {

    @Inject
    private TicketService ticketService;

    private List<Ticket> openTickets = new ArrayList<>();
    private List<Ticket> inProgressTickets = new ArrayList<>();
    private List<Ticket> closedTickets = new ArrayList<>();
    private LocalDate startDate;
    private LocalDate endDate;

    @PostConstruct
    public void init() {
        endDate = LocalDate.now();
        startDate = endDate.minusDays(30);
        loadTickets();
    }

    public void filter() {
        loadTickets();
    }

    public void onDrop(DragDropEvent<Ticket> event) {
        String submitted = FacesContext.getCurrentInstance()
            .getExternalContext()
            .getRequestParameterMap()
            .get("kanbanForm:draggedTicketId");
        Long ticketId =
            submitted != null && !submitted.isBlank() ? Long.valueOf(submitted) : parseTicketId(event.getDragId());

        String targetStatusKey = event.getComponent().getId();

        Ticket ticket = ticketService.get(ticketId);
        TicketStatus newStatus = TicketStatus.valueOf(targetStatusKey);
        ticket.setStatus(newStatus);
        ticketService.update(ticketId, ticket);

        loadTickets();

        FacesContext.getCurrentInstance().addMessage(
            null,
            new FacesMessage(
                FacesMessage.SEVERITY_INFO,
                "Ticket atualizado",
                "Ticket \"" + ticket.getTitle() + "\" movido para " + newStatus
            )
        );
    }

    private void loadTickets() {
        List<Ticket> all = ticketService.findByDateRange(startDate.atStartOfDay(), endDate.plusDays(1).atStartOfDay());
        openTickets = all
            .stream()
            .filter(t -> t.getStatus() == TicketStatus.OPEN)
            .toList();
        inProgressTickets = all
            .stream()
            .filter(t -> t.getStatus() == TicketStatus.IN_PROGRESS)
            .toList();
        closedTickets = all
            .stream()
            .filter(t -> t.getStatus() == TicketStatus.CLOSED)
            .toList();
    }

    static Long parseTicketId(String dragId) {
        return Long.valueOf(dragId.substring(dragId.lastIndexOf('_') + 1));
    }

    public List<Ticket> getOpenTickets() {
        return openTickets;
    }

    public List<Ticket> getInProgressTickets() {
        return inProgressTickets;
    }

    public List<Ticket> getClosedTickets() {
        return closedTickets;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
