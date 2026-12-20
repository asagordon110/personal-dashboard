import { expect, test } from '@playwright/test';

test('nutrition shows targets and logging a weight entry adds it to the list', async ({ page }) => {
  await page.goto('/nutrition');

  await expect(page.getByText('kcal')).toBeVisible();

  const today = new Date().toISOString().slice(0, 10);
  await page.getByLabel('Weight (lb)').fill('181.5');
  await page.getByRole('button', { name: 'Log weight' }).click();

  await expect(page.getByText(`${today}: 181.5 lb`)).toBeVisible();
});
