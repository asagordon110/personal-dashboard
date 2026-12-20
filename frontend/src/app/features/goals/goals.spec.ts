import { TestBed } from '@angular/core/testing';
import { Goals } from './goals';

describe('Goals', () => {
  it('renders its heading', async () => {
    await TestBed.configureTestingModule({ imports: [Goals] }).compileComponents();
    const fixture = TestBed.createComponent(Goals);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h2')?.textContent).toContain('Goals');
  });
});
