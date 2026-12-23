import { SeatClass, type FareBreakdown } from "../models/bookingTypes";

const classMultipliers: Record<SeatClass, number> = {
  [SeatClass.Economy]: 1,
  [SeatClass.Business]: 2,
  [SeatClass.FirstClass]: 3,
};

export class FareCalculator {
  private static readonly convenienceFeeRate = 0.05;

  public static calculate(baseFare: number, seatClass: SeatClass): FareBreakdown {
    const fareBeforeFee = baseFare * classMultipliers[seatClass];
    const convenienceFee = Math.round(fareBeforeFee * this.convenienceFeeRate * 100) / 100;

    return {
      baseFare,
      seatClass,
      fareBeforeFee,
      convenienceFee,
      totalFare: Math.round((fareBeforeFee + convenienceFee) * 100) / 100,
    };
  }
}
