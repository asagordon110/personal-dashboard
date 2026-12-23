import { TestBed } from '@angular/core/testing';
import { NotePanel } from './note-panel';

describe('NotePanel', () => {
  afterEach(() => {
    localStorage.clear();
  });

  it('renders the entries as bullets', async () => {
    const fixture = TestBed.createComponent(NotePanel);
    fixture.componentRef.setInput('title', 'Main focus');
    fixture.componentRef.setInput('entries', ['First entry', 'Second entry']);
    fixture.componentRef.setInput('storageKey', 'test-panel-1');
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('First entry');
    expect(text).toContain('Second entry');
  });

  it('emits submitEntry with the typed text and clears the input', () => {
    const fixture = TestBed.createComponent(NotePanel);
    fixture.componentRef.setInput('title', 'Main focus');
    fixture.componentRef.setInput('entries', []);
    fixture.componentRef.setInput('storageKey', 'test-panel-2');
    fixture.detectChanges();

    const submitted: string[] = [];
    fixture.componentInstance.submitEntry.subscribe((text: string) => submitted.push(text));

    const input: HTMLInputElement = (fixture.nativeElement as HTMLElement).querySelector(
      '.note-panel-form input',
    )!;
    input.value = 'Ship the feature';
    input.dispatchEvent(new Event('input'));
    fixture.detectChanges();

    const form: HTMLFormElement = (fixture.nativeElement as HTMLElement).querySelector(
      '.note-panel-form',
    )!;
    form.dispatchEvent(new Event('submit'));
    fixture.detectChanges();

    expect(submitted).toEqual(['Ship the feature']);
    expect(input.value).toBe('');
  });

  it('persists an edited title to localStorage and shows it on the next render', () => {
    const fixture = TestBed.createComponent(NotePanel);
    fixture.componentRef.setInput('title', 'Main focus');
    fixture.componentRef.setInput('entries', []);
    fixture.componentRef.setInput('storageKey', 'test-panel-3');
    fixture.detectChanges();

    const editButton: HTMLButtonElement = (fixture.nativeElement as HTMLElement).querySelector(
      '.note-panel-edit-title',
    )!;
    editButton.click();
    fixture.detectChanges();

    const titleInput: HTMLInputElement = (fixture.nativeElement as HTMLElement).querySelector(
      '.note-panel-title-input',
    )!;
    titleInput.value = 'What matters this week?';
    titleInput.dispatchEvent(new Event('input'));
    fixture.detectChanges();

    const saveButton: HTMLButtonElement = (fixture.nativeElement as HTMLElement).querySelector(
      '.note-panel-title-save',
    )!;
    saveButton.click();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('What matters this week?');
    expect(localStorage.getItem('note-panel-title:test-panel-3')).toBe('What matters this week?');
  });
});
