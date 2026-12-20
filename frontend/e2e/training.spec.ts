import { expect, test } from '@playwright/test';

test('build a plan and log a set with a next-load suggestion', async ({ page }) => {
  await page.goto('/training');

  await page.getByRole('button', { name: 'Build plan' }).click();
  await expect(page.locator('ol li').first()).toBeVisible();

  const exerciseName = `E2E Bench ${Date.now()}`;

  // First session: reps below the top of the rep range, so no weight bump suggested yet.
  await page.getByLabel('Exercise').fill(exerciseName);
  await page.getByLabel('Reps').fill('9');
  await page.getByLabel('Weight (lb)').fill('135');
  await page.getByRole('button', { name: 'Log set' }).click();
  await expect(page.getByText(`${exerciseName} set 1: 9 reps @ 135 lb`)).toBeVisible();
  await expect(page.getByText('Suggested next weight: 135 lb')).toBeVisible();

  // Second session, next day: every set hits the top of the range, so weight should go up 5 lb.
  const tomorrow = new Date(Date.now() + 86_400_000).toISOString().slice(0, 10);
  await page.getByLabel('Date').fill(tomorrow);
  await page.getByLabel('Reps').fill('10');
  await page.getByRole('button', { name: 'Log set' }).click();
  await expect(page.getByText('Suggested next weight: 140 lb')).toBeVisible();
});
