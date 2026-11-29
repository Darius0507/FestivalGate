package org.example;

import java.util.ArrayList;
import java.util.stream.IntStream;

public class Main {
  static void main(String[] args) throws InterruptedException {

    FestivalGate gate = new FestivalGate();

    FestivalStatisticsThread festivalStatisticsThread = new FestivalStatisticsThread(gate);
    festivalStatisticsThread.start();

    IntStream.range(0, 120)
        .forEach(
            i -> {
              FestivalAttendeeThread atendee =
                  new FestivalAttendeeThread(TicketType.getRandomTicketType(), gate);
              atendee.start();
            });
    Thread.sleep(6000);
    festivalStatisticsThread.shutdown();
  }
}
