package org.example;

import java.util.Random;

public class FestivalAttendeeThread extends Thread {

  private final TicketType ticketType;
  private final FestivalGate festivalGate;
  private static final Random RANDOM = new Random();

  public FestivalAttendeeThread(TicketType ticketType, FestivalGate festivalGate) {
    this.ticketType = ticketType;
    this.festivalGate = festivalGate;
  }

  @Override
  public void run() {
    try {
      Thread.sleep(RANDOM.nextInt(3000));
      festivalGate.addTicket(ticketType);

    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
