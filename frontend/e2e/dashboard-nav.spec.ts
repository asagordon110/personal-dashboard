import { expect, test } from '@playwright/test';

test('the dashboard nav reaches every section', async ({ page }) => {
  await page.goto('/');
  await expect(page.locator('h2')).toHaveText('Today');
  // Guards against the date fetch silently failing and the page getting stuck on "Loading…".
  await expect(page.getByText('Loading…')).not.toBeVisible();
  await expect(page.getByText(/^\d{4}-\d{2}-\d{2}$/)).toBeVisible();

  const sections: Array<[string, string]> = [
    ['Calendar', 'Calendar'],
    ['Training', 'Training'],
    ['Nutrition', 'Nutrition'],
    ['Goals', 'Goals'],
    ['Money', 'Money'],
    ['Bucket List', 'Bucket List'],
    ['Habits', 'Habit Tracker'],
    ['Weekly', 'Weekly Review'],
    ['Quarterly', 'Quarterly review'],
    ['Yearly', 'Yearly vision board'],
    ['Today', 'Today'],
  ];

  for (const [linkText, heading] of sections) {
    await page.getByRole('link', { name: linkText, exact: true }).click();
    await expect(page.locator('h2')).toHaveText(heading);
  }
});

test('the Today page aggregates real data from the other four features', async ({ page }) => {
  await page.goto('/');

  // Nutrition targets always compute from a default weight, so this never stays a placeholder.
  await expect(page.getByText(/\d+ kcal/)).toBeVisible();
  await expect(page.getByText('Nothing yet.')).toHaveCount(0);
});
