import { expect, test } from '@playwright/test';

test('shows the current year and allows adding note entries, a win, and a focus bucket', async ({
  page,
}) => {
  await page.goto('/yearly');

  await expect(page.getByRole('heading', { name: /20\d\d/ })).toBeVisible();

  const visionPanel = page.locator('.note-panel', { hasText: 'What is my life vision' });
  const visionEntry = `See the world ${Date.now()}`;
  await visionPanel.locator('.note-panel-form input').fill(visionEntry);
  await visionPanel.getByRole('button', { name: 'Add' }).click();
  await expect(visionPanel.getByText(visionEntry)).toBeVisible();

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
  await expect(visionPanel.getByText(visionEntry)).toBeVisible();
  await expect(page.getByText(win)).toBeVisible();
  await expect(page.getByText(focusTitle)).toBeVisible();
});
