import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RecommendedUnit } from './recommended-unit';

describe('RecommendedUnit', () => {
  let component: RecommendedUnit;
  let fixture: ComponentFixture<RecommendedUnit>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RecommendedUnit]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RecommendedUnit);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
