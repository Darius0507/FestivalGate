package org.example;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class FestivalStatisticsThread extends Thread {

  public static boolean isCreated = false;
  private final FestivalGate festivalGate;
  private final Map<TicketType, Integer> ticketCounts = new EnumMap<>(TicketType.class);
  private int totalPeople = 0;
  private boolean running = true;

  public FestivalStatisticsThread(FestivalGate festivalGate) {
    synchronized (FestivalStatisticsThread.class) {
      if (isCreated) {
        throw new IllegalStateException("Already created");
      }
      isCreated = true;
    }
    this.festivalGate = festivalGate;
    Arrays.stream(TicketType.values()).forEach(type -> ticketCounts.put(type, 0));
    setDaemon(true);
  }

  @Override
  public void run() {
    try {
      while (running) {
        Thread.sleep(5000);
        processGateData();
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    } finally {
      isCreated = false;
    }
  }

  public void processGateData() {
    if (festivalGate.isEmpty()) {
      return;
    }
    List<TicketType> newTickets = festivalGate.getTickets();
    newTickets.forEach(
        ticket -> {
          ticketCounts.merge(ticket, 1, Integer::sum);
          totalPeople++;
        });
    printStatistics();
  }

  private void printStatistics() {
    System.out.println("\nFestivalStatistics");
    System.out.println("Total People: " + totalPeople);
    System.out.println(ticketCounts.getOrDefault(TicketType.Full, 0) + " people have full tickets");
    System.out.println(ticketCounts.getOrDefault(TicketType.FullVIP, 0) + " people have FullVIP");
    System.out.println(
        ticketCounts.getOrDefault(TicketType.FreePass, 0) + " people have free pass tickets");
    System.out.println(
        ticketCounts.getOrDefault(TicketType.OneDay, 0) + " people have one day ticket");
    System.out.println(
        ticketCounts.getOrDefault(TicketType.OneDayVIP, 0) + " people have one-day VIP tickets");
  }

  public int getTotalPeople() {
    return totalPeople;
  }

  public int getTypeCount(TicketType ticketType) {
    return ticketCounts.getOrDefault(ticketType, 0);
  }

  public void shutdown() {
    isCreated = false;
    this.interrupt();
  }
}
