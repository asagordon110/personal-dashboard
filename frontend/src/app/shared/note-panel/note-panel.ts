import { Component, computed, effect, input, output, signal } from '@angular/core';

@Component({
  selector: 'app-note-panel',
  styleUrl: './note-panel.scss',
  templateUrl: './note-panel.html',
})
export class NotePanel {
  readonly title = input.required<string>();
  readonly entries = input<string[]>([]);
  readonly storageKey = input.required<string>();
  readonly placeholder = input('Add an entry…');

  readonly submitEntry = output<string>();

  protected readonly editingTitle = signal(false);
  protected readonly customTitle = signal<string | null>(null);
  protected readonly draftTitle = signal('');
  protected readonly draftEntry = signal('');

  protected readonly displayTitle = computed(() => this.customTitle() ?? this.title());

  constructor() {
    effect(() => {
      const stored = localStorage.getItem(this.titleStorageKey(this.storageKey()));
      this.customTitle.set(stored);
    });
  }

  private titleStorageKey(key: string): string {
    return `note-panel-title:${key}`;
  }

  protected startEditingTitle(): void {
    this.draftTitle.set(this.displayTitle());
    this.editingTitle.set(true);
  }

  protected setDraftTitle(value: string): void {
    this.draftTitle.set(value);
  }

  protected saveTitle(): void {
    const value = this.draftTitle().trim();
    const key = this.storageKey();
    if (value) {
      localStorage.setItem(this.titleStorageKey(key), value);
      this.customTitle.set(value);
    } else {
      localStorage.removeItem(this.titleStorageKey(key));
      this.customTitle.set(null);
    }
    this.editingTitle.set(false);
  }

  protected cancelEditingTitle(): void {
    this.editingTitle.set(false);
  }

  protected setDraftEntry(value: string): void {
    this.draftEntry.set(value);
  }

  protected submit(): void {
    const value = this.draftEntry().trim();
    if (!value) {
      return;
    }
    this.submitEntry.emit(value);
    this.draftEntry.set('');
  }
}
