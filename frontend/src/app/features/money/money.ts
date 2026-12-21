import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/api';
import { addFixedCost as addFixedCostFn } from '../../api/fn/money-controller/add-fixed-cost';
import { status as statusFn } from '../../api/fn/money-controller/status';
import { updateGroceryCost as updateGroceryCostFn } from '../../api/fn/money-controller/update-grocery-cost';
import { updateSavingsBalance as updateSavingsBalanceFn } from '../../api/fn/money-controller/update-savings-balance';
import { MoneyStatusResponse } from '../../api/models/money-status-response';

@Component({
  selector: 'app-money',
  templateUrl: './money.html',
})
export class Money {
  private readonly api = inject(Api);

  protected readonly status = signal<MoneyStatusResponse | null>(null);

  readonly savingsBalanceInput = signal('');
  readonly groceryCostInput = signal('');
  readonly newFixedCostName = signal('');
  readonly newFixedCostAmount = signal('');
  readonly newFixedCostEndDate = signal('');

  constructor() {
    this.api.invoke(statusFn, {}).then((response) => this.status.set(response));
  }

  updateSavingsBalance(): void {
    const currentSavingsBalance = Number(this.savingsBalanceInput());
    if (!Number.isFinite(currentSavingsBalance) || currentSavingsBalance < 0) {
      return;
    }
    this.api
      .invoke(updateSavingsBalanceFn, { body: { currentSavingsBalance } })
      .then((response) => this.status.set(response));
  }

  updateGroceryCost(): void {
    const monthlyGroceryCost = Number(this.groceryCostInput());
    if (!Number.isFinite(monthlyGroceryCost) || monthlyGroceryCost < 0) {
      return;
    }
    this.api
      .invoke(updateGroceryCostFn, { body: { monthlyGroceryCost } })
      .then((response) => this.status.set(response));
  }

  addFixedCost(): void {
    const name = this.newFixedCostName();
    const monthlyAmount = Number(this.newFixedCostAmount());
    if (!name || !Number.isFinite(monthlyAmount) || monthlyAmount <= 0) {
      return;
    }
    const endDate = this.newFixedCostEndDate() || undefined;
    this.api.invoke(addFixedCostFn, { body: { name, monthlyAmount, endDate } }).then((response) => {
      this.status.set(response);
      this.newFixedCostName.set('');
      this.newFixedCostAmount.set('');
      this.newFixedCostEndDate.set('');
    });
  }
}
