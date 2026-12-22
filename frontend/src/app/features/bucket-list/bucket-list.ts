import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { listItems } from '../../api/fn/bucket-list-controller/list-items';
import { addItem as addItemFn } from '../../api/fn/bucket-list-controller/add-item';
import { toggleItem as toggleItemFn } from '../../api/fn/bucket-list-controller/toggle-item';
import { BucketListItemResponse } from '../../api/models/bucket-list-item-response';

@Component({
  selector: 'app-bucket-list',
  templateUrl: './bucket-list.html',
})
export class BucketList {
  private readonly api = inject(Api);

  protected readonly items = signal<BucketListItemResponse[]>([]);
  protected readonly newDescription = signal('');

  constructor() {
    this.loadItems();
  }

  setNewDescription(value: string): void {
    this.newDescription.set(value);
  }

  addItem(): void {
    const description = this.newDescription().trim();
    if (!description) {
      return;
    }
    this.api.invoke(addItemFn, { body: { description } }).then((item) => {
      this.items.update((items) => [...items, item]);
      this.newDescription.set('');
    });
  }

  toggleItem(id: number): void {
    this.api.invoke(toggleItemFn, { id }).then((updated) => {
      this.items.update((items) => items.map((item) => (item.id === id ? updated : item)));
    });
  }

  private loadItems(): void {
    this.api.invoke(listItems, {}).then((items) => this.items.set(items));
  }
}
