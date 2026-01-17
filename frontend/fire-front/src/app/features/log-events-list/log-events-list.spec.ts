import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LogEventsList } from './log-events-list';

describe('LogEventsList', () => {
  let component: LogEventsList;
  let fixture: ComponentFixture<LogEventsList>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LogEventsList]
    })
    .compileComponents();

    fixture = TestBed.createComponent(LogEventsList);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
