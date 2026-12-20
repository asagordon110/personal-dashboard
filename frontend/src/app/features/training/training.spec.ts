import { TestBed } from '@angular/core/testing';
import { Training } from './training';

describe('Training', () => {
  it('renders its heading', async () => {
    await TestBed.configureTestingModule({ imports: [Training] }).compileComponents();
    const fixture = TestBed.createComponent(Training);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h2')?.textContent).toContain('Training');
  });
});
