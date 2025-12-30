export enum TimeSlot {
  DAY = 'DAY',
  EVENING = 'EVENING',
  NIGHT = 'NIGHT'
}

export interface TimeSlotDetails {
  start: string;
  end: string;
}

export const TIME_SLOT_CONFIG: Record<TimeSlot, TimeSlotDetails> = {
  [TimeSlot.DAY]: { start: '07:00', end: '15:00' },
  [TimeSlot.EVENING]: { start: '15:00', end: '23:00' },
  [TimeSlot.NIGHT]: { start: '23:00', end: '07:00' }
};

export class TimeSlotUtils {
  static isBetween(target: string, start: string, end: string): boolean {
    if (start < end) {
      return target >= start && target < end;
    }

    return target >= start || target < end;
  }

  static fromTime(date: Date): TimeSlot {
    const hours = date.getHours().toString().padStart(2, '0');
    const minutes = date.getMinutes().toString().padStart(2, '0');
    const currentTime = `${hours}:${minutes}`;

    for (const slot of Object.values(TimeSlot)) {
      const config = TIME_SLOT_CONFIG[slot as TimeSlot];
      if (this.isBetween(currentTime, config.start, config.end)) {
        return slot as TimeSlot;
      }
    }

    throw new Error(`No TimeSlot found for time: ${currentTime}`);
  }
}
