import { expect, test } from '@playwright/test';

test('shows the current week, the gym day strip, and allows saving focus, reading, and wins', async ({
  page,
}) => {
  await page.goto('/weekly');

  await expect(page.getByText('Mon')).toBeVisible();
  await expect(page.getByText('Sun')).toBeVisible();

  const textareas = page.getByRole('textbox');
  await textareas.nth(0).fill('Ship the weekly review');
  await page.getByRole('button', { name: 'Save' }).first().click();
  await expect(textareas.nth(0)).toHaveValue('Ship the weekly review');

  await textareas.nth(1).fill('Reading Atomic Habits');
  await page.getByRole('button', { name: 'Save' }).nth(1).click();
  await expect(textareas.nth(1)).toHaveValue('Reading Atomic Habits');

  const win = `Hit every workout ${Date.now()}`;
  await page.getByLabel('New win').fill(win);
  await page.getByRole('button', { name: 'Add' }).click();
  await expect(page.getByText(win)).toBeVisible();

  await page.reload();
  await expect(page.getByText(win)).toBeVisible();
  await expect(page.getByRole('textbox').nth(0)).toHaveValue('Ship the weekly review');
  await expect(page.getByRole('textbox').nth(1)).toHaveValue('Reading Atomic Habits');
});
