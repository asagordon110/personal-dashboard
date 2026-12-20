import { TestBed } from '@angular/core/testing';
import { Nutrition } from './nutrition';

describe('Nutrition', () => {
  it('renders its heading', async () => {
    await TestBed.configureTestingModule({ imports: [Nutrition] }).compileComponents();
    const fixture = TestBed.createComponent(Nutrition);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h2')?.textContent).toContain('Nutrition');
  });
});
