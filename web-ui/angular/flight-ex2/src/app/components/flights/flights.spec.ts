import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { Flights } from './flights';

describe('Flights', () => {
  it('shows flights from every class when All is selected', async () => {
    await TestBed.configureTestingModule({
      imports: [Flights],
      providers: [provideRouter([])],
    }).compileComponents();

    const fixture = TestBed.createComponent(Flights);
    fixture.componentInstance.travelClass = 'All';
    fixture.componentInstance.filterFlights();

    expect(fixture.componentInstance.filteredFlights.map((flight) => flight.id)).toEqual([
      201, 202, 203,
    ]);
  });
});
