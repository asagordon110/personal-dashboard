"""Starting daily targets for a lean bulk (high protein, enough carbs for energy).

These are starting numbers, not a prescription. Adjust them from your
weekly weight average, aiming for about 0.25-0.5 lb gained per week.
"""


def daily_targets(weight_lb: float, surplus_kcal: int = 300, maintenance_per_lb: float = 15.0) -> dict:
    maintenance = weight_lb * maintenance_per_lb  # rough placeholder estimate
    kcal = round(maintenance + surplus_kcal)
    protein_g = round(weight_lb * 1.0)
    fat_g = round(weight_lb * 0.35)
    carbs_g = max(0, round((kcal - protein_g * 4 - fat_g * 9) / 4))
    return {"kcal": kcal, "protein_g": protein_g, "carbs_g": carbs_g, "fat_g": fat_g}


if __name__ == "__main__":
    print(daily_targets(180))
