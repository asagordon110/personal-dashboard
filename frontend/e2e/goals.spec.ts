import { expect, test } from '@playwright/test';

test('shows the five seeded goals and updating progress persists', async ({ page }) => {
  await page.goto('/goals');

  await expect(page.getByRole('listitem')).toHaveCount(5);
  await expect(page.getByText('Earn AWS AI Practitioner certification')).toBeVisible();

  const savingsGoal = page.getByRole('listitem').filter({ hasText: 'Save toward $10k' });
  await savingsGoal.getByLabel('Update progress (%)').fill('40');
  await savingsGoal.getByRole('button', { name: 'Update' }).click();

  await expect(savingsGoal.getByText('40%')).toBeVisible();

  await page.reload();
  await expect(
    page.getByRole('listitem').filter({ hasText: 'Save toward $10k' }).getByText('40%'),
  ).toBeVisible();
});
