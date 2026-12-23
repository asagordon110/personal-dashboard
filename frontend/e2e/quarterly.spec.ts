import { expect, test } from '@playwright/test';

test('shows the current quarter and allows adding note entries and a win', async ({ page }) => {
  await page.goto('/quarterly');

  await expect(page.getByText(/Q\d 20\d\d/)).toBeVisible();

  const readingPanel = page.locator('.note-panel', { hasText: 'Reading' });
  const readingEntry = `Reading Atomic Habits ${Date.now()}`;
  await readingPanel.locator('.note-panel-form input').fill(readingEntry);
  await readingPanel.getByRole('button', { name: 'Add' }).click();
  await expect(readingPanel.getByText(readingEntry)).toBeVisible();

  const improvementPanel = page.locator('.note-panel', { hasText: 'What to improve' });
  const improvementEntry = `Sleep earlier ${Date.now()}`;
  await improvementPanel.locator('.note-panel-form input').fill(improvementEntry);
  await improvementPanel.getByRole('button', { name: 'Add' }).click();
  await expect(improvementPanel.getByText(improvementEntry)).toBeVisible();

  const winsSection = page.locator('section', { hasText: 'Wins' });
  const win = `Shipped the dashboard ${Date.now()}`;
  await winsSection.getByLabel('Add a win').fill(win);
  await winsSection.getByRole('button', { name: 'Add' }).click();
  await expect(page.getByText(win)).toBeVisible();

  await page.reload();
  await expect(page.getByText(win)).toBeVisible();
  await expect(readingPanel.getByText(readingEntry)).toBeVisible();
  await expect(improvementPanel.getByText(improvementEntry)).toBeVisible();
});
