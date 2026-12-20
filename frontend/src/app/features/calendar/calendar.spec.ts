import { TestBed } from '@angular/core/testing';
import { Calendar } from './calendar';

describe('Calendar', () => {
  it('renders its heading', async () => {
    await TestBed.configureTestingModule({ imports: [Calendar] }).compileComponents();
    const fixture = TestBed.createComponent(Calendar);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h2')?.textContent).toContain('Calendar');
  });
});
