import { expect, test } from '@playwright/test';

test('shows the current year and allows saving panels, adding a win, and adding a focus bucket', async ({
  page,
}) => {
  await page.goto('/yearly');

  await expect(page.getByRole('heading', { name: /20\d\d/ })).toBeVisible();

  await page.getByRole('textbox').first().fill('See the world');
  await page.getByRole('button', { name: 'Save' }).first().click();
  await expect(page.getByRole('textbox').first()).toHaveValue('See the world');

  const win = `Shipped the dashboard ${Date.now()}`;
  await page.getByLabel('Add a win').fill(win);
  await page.getByRole('button', { name: 'Add win' }).click();
  await expect(page.getByText(win)).toBeVisible();

  const focusTitle = `Health ${Date.now()}`;
  await page.getByLabel('Title').fill(focusTitle);
  await page.getByLabel('Information').fill('Lift three times a week');
  await page.getByRole('button', { name: 'Add focus' }).click();
  await expect(page.getByText(focusTitle)).toBeVisible();
  await expect(page.getByText('Lift three times a week').first()).toBeVisible();

  await page.reload();
  await expect(page.getByRole('textbox').first()).toHaveValue('See the world');
  await expect(page.getByText(win)).toBeVisible();
  await expect(page.getByText(focusTitle)).toBeVisible();
});
