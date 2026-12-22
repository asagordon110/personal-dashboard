import { expect, test } from '@playwright/test';

test('shows a connect prompt since Google is not connected yet', async ({ page }) => {
  await page.goto('/calendar');

  await expect(page.getByText("GOOGLE isn't connected yet.")).toBeVisible();
  await expect(page.getByRole('link', { name: 'Connect Google Calendar' })).toBeVisible();

  await page.getByRole('button', { name: 'This week' }).click();
  await expect(page.getByText("GOOGLE isn't connected yet.")).toBeVisible();
});
