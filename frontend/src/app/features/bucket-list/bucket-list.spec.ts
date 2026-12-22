import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { listItems } from '../../api/fn/bucket-list-controller/list-items';
import { addItem } from '../../api/fn/bucket-list-controller/add-item';
import { toggleItem } from '../../api/fn/bucket-list-controller/toggle-item';
import { BucketList } from './bucket-list';

describe('BucketList', () => {
  const seededItems = [
    { id: 1, description: 'Visit Japan', done: false, createdDate: '2026-12-22' },
    { id: 2, description: 'Learn to surf', done: false, createdDate: '2026-12-22' },
  ];

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }, params: { body?: { description: string }; id?: number }) => {
        if (fn === listItems) {
          return Promise.resolve(seededItems);
        }
        if (fn === addItem) {
          return Promise.resolve({
            id: 3,
            description: params.body?.description,
            done: false,
            createdDate: '2026-12-22',
          });
        }
        if (fn === toggleItem) {
          const item = seededItems.find((i) => i.id === params.id);
          return Promise.resolve({ ...item, done: !item?.done });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders each seeded item', async () => {
    await TestBed.configureTestingModule({
      imports: [BucketList],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(BucketList);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Visit Japan');
    expect(text).toContain('Learn to surf');
  });

  it('adds a new item and renders it', async () => {
    await TestBed.configureTestingModule({
      imports: [BucketList],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(BucketList);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.setNewDescription('Run a marathon');
    component.addItem();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('Run a marathon');
  });

  it('toggles an item done', async () => {
    await TestBed.configureTestingModule({
      imports: [BucketList],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(BucketList);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.toggleItem(1);
    await fixture.whenStable();
    fixture.detectChanges();

    const checkbox = (fixture.nativeElement as HTMLElement).querySelector(
      'input[type="checkbox"]',
    ) as HTMLInputElement;
    expect(checkbox.checked).toBe(true);
  });
});
