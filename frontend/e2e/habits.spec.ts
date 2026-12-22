import { expect, test } from '@playwright/test';

test('adding a habit and toggling a day persists across reload', async ({ page }) => {
  await page.goto('/habits');

  const habitName = `E2E habit ${Date.now()}`;
  await page.getByLabel('New habit').fill(habitName);
  await page.getByRole('button', { name: 'Add habit' }).click();

  const row = page.getByRole('row').filter({ hasText: habitName });
  await expect(row).toBeVisible();

  const checkbox = row.getByRole('checkbox').first();
  await checkbox.check();
  await expect(checkbox).toBeChecked();

  await page.reload();
  const reloadedRow = page.getByRole('row').filter({ hasText: habitName });
  await expect(reloadedRow.getByRole('checkbox').first()).toBeChecked();
});
