import { TestBed } from '@angular/core/testing';
import { Api } from '../../api/api';
import { status } from '../../api/fn/money-controller/status';
import { updateSavingsBalance } from '../../api/fn/money-controller/update-savings-balance';
import { updateGroceryCost } from '../../api/fn/money-controller/update-grocery-cost';
import { addFixedCost } from '../../api/fn/money-controller/add-fixed-cost';
import { Money } from './money';

describe('Money', () => {
  function baseStatus() {
    return {
      currentSavingsBalance: 2500,
      savingsTargetBalance: 10000,
      savingsProgressPercent: 25,
      monthlyGroceryCost: 450,
      fixedCosts: [{ id: 1, name: 'Rent', monthlyAmount: 1301, endDate: undefined }],
      totalActiveMonthlyFixedCosts: 1301,
    };
  }

  function apiStub() {
    return {
      invoke: (fn: { PATH?: string }) => {
        if (fn === status) {
          return Promise.resolve(baseStatus());
        }
        if (fn === updateSavingsBalance) {
          return Promise.resolve({
            ...baseStatus(),
            currentSavingsBalance: 5000,
            savingsProgressPercent: 50,
          });
        }
        if (fn === updateGroceryCost) {
          return Promise.resolve({ ...baseStatus(), monthlyGroceryCost: 500 });
        }
        if (fn === addFixedCost) {
          return Promise.resolve({
            ...baseStatus(),
            fixedCosts: [
              ...baseStatus().fixedCosts,
              { id: 2, name: 'Electric', monthlyAmount: 60, endDate: undefined },
            ],
            totalActiveMonthlyFixedCosts: 1361,
          });
        }
        throw new Error('Unexpected API call in test stub');
      },
    };
  }

  it('renders savings progress, grocery cost, and fixed costs', async () => {
    await TestBed.configureTestingModule({
      imports: [Money],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Money);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const text = (fixture.nativeElement as HTMLElement).textContent ?? '';
    expect(text).toContain('25%');
    expect(text).toContain('450');
    expect(text).toContain('Rent');
    expect(text).toContain('1301');
  });

  it('updates the savings balance and reflects the new progress', async () => {
    await TestBed.configureTestingModule({
      imports: [Money],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Money);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.savingsBalanceInput.set('5000');
    component.updateSavingsBalance();
    await fixture.whenStable();
    fixture.detectChanges();

    expect((fixture.nativeElement as HTMLElement).textContent ?? '').toContain('50%');
  });

  it('adds a fixed cost and shows it in the list', async () => {
    await TestBed.configureTestingModule({
      imports: [Money],
      providers: [{ provide: Api, useValue: apiStub() }],
    }).compileComponents();

    const fixture = TestBed.createComponent(Money);
    fixture.detectChanges();
    await fixture.whenStable();
    fixture.detectChanges();

    const component = fixture.componentInstance;
    component.newFixedCostName.set('Electric');
    component.newFixedCostAmount.set('60');
    component.addFixedCost();
    await fixture.whenStable();
    fixture.detectChanges();

    expect((fixture.nativeElement as HTMLElement).textContent ?? '').toContain('Electric');
  });
});
