import { expect, test } from '@playwright/test';

test('shows the current quarter and allows saving reading notes and adding a win', async ({
  page,
}) => {
  await page.goto('/quarterly');

  await expect(page.getByText(/Q\d 20\d\d/)).toBeVisible();

  await page.getByRole('textbox').first().fill('Reading Atomic Habits');
  await page.getByRole('button', { name: 'Save' }).click();
  await expect(page.getByRole('textbox').first()).toHaveValue('Reading Atomic Habits');

  const win = `Shipped the dashboard ${Date.now()}`;
  await page.getByLabel('Add a win').fill(win);
  await page.getByRole('button', { name: 'Add' }).click();
  await expect(page.getByText(win)).toBeVisible();

  await page.reload();
  await expect(page.getByText(win)).toBeVisible();
  await expect(page.getByRole('textbox').first()).toHaveValue('Reading Atomic Habits');
});
