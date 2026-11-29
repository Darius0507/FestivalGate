package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FestivalTest {

  @Test
  void generateRandomTickets() {
    // when
    TicketType ticketType = TicketType.getRandomTicketType();

    // then
    assertNotNull(ticketType);
  }

  @Test
  void addTicketsGate() {
    // given
    FestivalGate gate = new FestivalGate();
    gate.addTicket(TicketType.Full);
    gate.addTicket(TicketType.FreePass);

    // when
    List<TicketType> tickets = gate.getTickets();

    // then
    assertEquals(2, tickets.size());
    assertTrue(gate.isEmpty());
  }

  @Test
  void sameThread() {
    // given
    FestivalGate gate = new FestivalGate();
    FestivalStatisticsThread.isCreated = false;
    new FestivalStatisticsThread(gate);

    // when-then
    assertThrows(IllegalStateException.class, () -> new FestivalStatisticsThread(gate));
  }

  @Test
  void countTickets() {
    // given
    FestivalStatisticsThread.isCreated = false;
    FestivalGate gate = new FestivalGate();

    gate.addTicket(TicketType.Full);
    gate.addTicket(TicketType.FreePass);
    gate.addTicket(TicketType.FreePass);

    FestivalStatisticsThread festivalStatisticsThread = new FestivalStatisticsThread(gate);

    // when
    festivalStatisticsThread.processGateData();

    // then
    assertEquals(3, festivalStatisticsThread.getTotalPeople());
    assertEquals(2, festivalStatisticsThread.getTypeCount(TicketType.FreePass));
    assertEquals(1, festivalStatisticsThread.getTypeCount(TicketType.Full));
    assertTrue(gate.isEmpty());
  }
}
