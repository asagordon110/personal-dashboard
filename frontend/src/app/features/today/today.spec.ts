import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { Today } from './today';

describe('Today', () => {
  it('renders the date returned by the API', async () => {
    const apiStub = { invoke: () => Promise.resolve({ date: '2026-12-20' }) };

    await TestBed.configureTestingModule({
      imports: [Today],
      providers: [{ provide: Api, useValue: apiStub }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Today);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.textContent).toContain('2026-12-20');
  });
});
