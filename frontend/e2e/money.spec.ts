import { expect, test } from '@playwright/test';

test('update savings, grocery cost, and add a fixed cost', async ({ page }) => {
  await page.goto('/money');

  await expect(page.getByText('Savings goal')).toBeVisible();

  await page.getByLabel('Update balance').fill('5000');
  await page.getByRole('button', { name: 'Update', exact: true }).first().click();
  await expect(page.getByText('50%')).toBeVisible();

  await page.getByLabel('Update grocery cost').fill('500');
  await page.getByRole('button', { name: 'Update', exact: true }).nth(1).click();
  await expect(page.getByText('Grocery cost of surplus (monthly): 500')).toBeVisible();

  // Fixed costs only ever accumulate (no uniqueness constraint, unlike the weight log), so this
  // reads the total before adding rather than asserting an absolute value after.
  const totalBeforeText = await page.getByText(/^Total active monthly: /).textContent();
  const totalBefore = Number(totalBeforeText?.replace('Total active monthly: ', ''));

  const costName = `E2E Electric ${Date.now()}`;
  await page.getByLabel('Name').fill(costName);
  await page.getByLabel('Monthly amount').fill('60');
  await page.getByRole('button', { name: 'Add fixed cost' }).click();

  await expect(page.getByText(`${costName}: 60`)).toBeVisible();
  await expect(page.getByText(`Total active monthly: ${totalBefore + 60}`)).toBeVisible();
});
