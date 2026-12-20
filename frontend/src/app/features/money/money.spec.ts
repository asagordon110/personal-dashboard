import { TestBed } from '@angular/core/testing';
import { Money } from './money';

describe('Money', () => {
  it('renders its heading', async () => {
    await TestBed.configureTestingModule({ imports: [Money] }).compileComponents();
    const fixture = TestBed.createComponent(Money);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h2')?.textContent).toContain('Money');
  });
});
