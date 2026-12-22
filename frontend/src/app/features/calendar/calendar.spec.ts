import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { events } from '../../api/fn/calendar-controller/events';
import { Calendar } from './calendar';

describe('Calendar', () => {
  function apiStub(response: {
    events: { id: string; title: string; start: string; end: string; source: string }[];
    sourceStatuses: { provider: string; connected: boolean }[];
  }) {
    return {
      invoke: (fn: { PATH?: string }) => {
        if (fn === events) {
          return Promise.resolve(response);
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('shows a connect prompt when Google is not connected', async () => {
    await TestBed.configureTestingModule({
      imports: [Calendar],
      providers: [
        {
          provide: Api,
          useValue: apiStub({
            events: [],
            sourceStatuses: [{ provider: 'GOOGLE', connected: false }],
          }),
        },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Calendar);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Connect Google Calendar');
  });

  it('renders merged events when connected', async () => {
    await TestBed.configureTestingModule({
      imports: [Calendar],
      providers: [
        {
          provide: Api,
          useValue: apiStub({
            events: [
              {
                id: '1',
                title: 'Standup',
                start: '2026-12-21T15:00:00Z',
                end: '2026-12-21T15:30:00Z',
                source: 'GOOGLE',
              },
            ],
            sourceStatuses: [{ provider: 'GOOGLE', connected: true }],
          }),
        },
      ],
    }).compileComponents();

    const fixture = TestBed.createComponent(Calendar);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Standup');
    expect(text).not.toContain('Connect Google Calendar');
  });
});
