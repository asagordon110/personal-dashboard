import { expect, test } from '@playwright/test';

test('the dashboard nav reaches every section', async ({ page }) => {
  await page.goto('/');
  await expect(page.locator('h2')).toHaveText('Today');

  const sections: Array<[string, string]> = [
    ['Calendar', 'Calendar'],
    ['Training', 'Training'],
    ['Nutrition', 'Nutrition'],
    ['Goals', 'Goals'],
    ['Money', 'Money'],
    ['Today', 'Today'],
  ];

  for (const [linkText, heading] of sections) {
    await page.getByRole('link', { name: linkText, exact: true }).click();
    await expect(page.locator('h2')).toHaveText(heading);
  }
});
