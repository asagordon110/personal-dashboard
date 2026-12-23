import { expect, test } from '@playwright/test';

test('shows the current week, the gym day strip, and allows adding note entries and wins', async ({
  page,
}) => {
  await page.goto('/weekly');

  await expect(page.getByText('Mon')).toBeVisible();
  await expect(page.getByText('Sun')).toBeVisible();

  const focusPanel = page.locator('.note-panel', { hasText: 'Main focus for the week' });
  const focusEntry = `Ship the weekly review ${Date.now()}`;
  await focusPanel.locator('.note-panel-form input').fill(focusEntry);
  await focusPanel.getByRole('button', { name: 'Add' }).click();
  await expect(focusPanel.getByText(focusEntry)).toBeVisible();

  const readingPanel = page.locator('.note-panel', { hasText: 'Reading' });
  const readingEntry = `Reading Atomic Habits ${Date.now()}`;
  await readingPanel.locator('.note-panel-form input').fill(readingEntry);
  await readingPanel.getByRole('button', { name: 'Add' }).click();
  await expect(readingPanel.getByText(readingEntry)).toBeVisible();

  const winsSection = page.locator('section', { hasText: 'Wins' });
  const win = `Hit every workout ${Date.now()}`;
  await winsSection.getByLabel('New win').fill(win);
  await winsSection.getByRole('button', { name: 'Add' }).click();
  await expect(page.getByText(win)).toBeVisible();

  await page.reload();
  await expect(page.getByText(win)).toBeVisible();
  await expect(focusPanel.getByText(focusEntry)).toBeVisible();
  await expect(readingPanel.getByText(readingEntry)).toBeVisible();
});

test('allows editing a note panel question', async ({ page }) => {
  await page.goto('/weekly');

  // Scope by the stable entry placeholder, not the title text — the title text
  // disappears from the DOM (becomes an input value) once editing starts.
  const focusPanel = page.locator('.note-panel').filter({
    has: page.getByPlaceholder("What's the main focus this week?"),
  });
  await focusPanel.getByLabel('Edit question').click();

  const newTitle = `What matters most this week? ${Date.now()}`;
  await focusPanel.locator('.note-panel-title-input').fill(newTitle);
  await focusPanel.getByRole('button', { name: 'Save' }).click();
  await expect(focusPanel.getByRole('heading', { name: newTitle })).toBeVisible();

  await page.reload();
  await expect(page.getByRole('heading', { name: newTitle })).toBeVisible();
});
