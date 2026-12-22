import { expect, test } from '@playwright/test';

test('adds an item and toggling it done persists', async ({ page }) => {
  await page.goto('/bucket-list');

  const description = `Visit Japan ${Date.now()}`;
  await page.getByLabel('New item').fill(description);
  await page.getByRole('button', { name: 'Add' }).click();
  await expect(page.getByText(description)).toBeVisible();

  const item = page.getByRole('listitem').filter({ hasText: description });
  await item.getByRole('checkbox').check();
  // The checkbox flips in the DOM the instant it's clicked, before the toggle request round-trips;
  // wait for the strikethrough (which only applies once the server response updates component state)
  // before reloading, otherwise the reload can race ahead of the still-in-flight request.
  await expect(item.locator('span')).toHaveCSS('text-decoration-line', 'line-through');

  await page.reload();
  const itemAfterReload = page.getByRole('listitem').filter({ hasText: description });
  await expect(itemAfterReload.getByRole('checkbox')).toBeChecked();
});
