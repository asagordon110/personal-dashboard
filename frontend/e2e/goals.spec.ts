import { expect, test } from '@playwright/test';

// Serial: the first test asserts an exact count of seeded goals, which would race
// against the second test's goal creation under this project's fullyParallel config.
test.describe.serial('Goals', () => {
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

  test('adding a goal shows it, and completing it removes it from the page', async ({ page }) => {
    await page.goto('/goals');

    const title = `E2E goal ${Date.now()}`;
    await page.getByLabel('Title').fill(title);
    await page.getByLabel('Target date').fill('2027-06-01');
    await page.getByRole('button', { name: 'Add goal' }).click();

    const newGoal = page.getByRole('listitem').filter({ hasText: title });
    await expect(newGoal).toBeVisible();

    await newGoal.getByRole('button', { name: 'Mark complete' }).click();
    await expect(newGoal).not.toBeVisible();

    await page.reload();
    await expect(page.getByRole('listitem').filter({ hasText: title })).toHaveCount(0);
  });
});
