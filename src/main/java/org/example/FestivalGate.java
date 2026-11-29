package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FestivalGate {

  private final List<TicketType> tickets = Collections.synchronizedList(new ArrayList<>());

  public void addTicket(TicketType ticketType) {
    if (ticketType != null) {
      tickets.add(ticketType);
    }
  }

  public boolean isEmpty() {
    return tickets.isEmpty();
  }

  public List<TicketType> getTickets() {
    List<TicketType> newTickets = new ArrayList<>(tickets);
    tickets.clear();
    return newTickets;
  }
}
