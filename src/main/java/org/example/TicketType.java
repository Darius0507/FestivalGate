package org.example;

import java.util.Random;

enum TicketType {
  Full("full tickets"),
  FullVIP("full VIP tickets"),
  FreePass("free pass tickets"),
  OneDay("one day tickets"),
  OneDayVIP("one-day VIP");
  private final String label;
  private static final Random RANDOM = new Random();

  TicketType(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }

  public static TicketType getRandomTicketType() {
    TicketType[] values = values();
    return values[RANDOM.nextInt(values.length)];
  }
}
