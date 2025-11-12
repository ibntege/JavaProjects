import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * This class will represent a type of food you can prepare.
 * 
 * @author ibrahimntege
 */
public class Recipe implements Comparable<Recipe> {

	private String name;
	private String category;
	private Set<Ingredient> ingredients;
	private List<String> instructions;

	/**
	 * Constructor for the recipe.
	 * 
	 * @param nameValue     Stores name of the recipe.
	 * @param categoryValue Stores the category of the recipe.
	 */
	public Recipe(String nameValue, String categoryValue) {
		name = nameValue;
		category = categoryValue;
		ingredients = new HashSet<>();
		instructions = new ArrayList<>();

	}

	/**
	 * Accessor for the name.
	 * 
	 * @return The name.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Accessor for the category.
	 * 
	 * @return The category.
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * Users sets name they want.
	 * 
	 * @param name The name they set.
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * A method named addIngredient that receives an Ingredient object and adds it
	 * to the ingredients collection.
	 * 
	 * @param nolwazi
	 */
	public void addIngredient(Ingredient nolwazi) {
		ingredients.add(nolwazi);
	}

	/**
	 * A method named addStep that receives a String and adds it to the end of the
	 * collection of instructions.
	 * 
	 * @param step
	 */
	public void addStep(String step) {
		instructions.add(step);
	}

	/**
	 * A method named insertStep that receives a String and an int.
	 * 
	 * @param step  It adds the String to the collection of instructions.
	 * @param index before the step whose index is the int.
	 */
	public void insertStep(String step, int index) {
		instructions.add(index, step);
	}

	/**
	 * A method named getTotalCalories that returns the total calories for the
	 * recipe.
	 * 
	 * @return Returns calories.
	 */
	public double getTotalCalories() {
		Iterator<Ingredient> iterator = ingredients.iterator();
		double calories = 0.0;

		while (iterator.hasNext()) {
			Ingredient nolwazi = iterator.next();
			calories += nolwazi.getCalories() * nolwazi.getQuantity();
		}
		return calories;
	}

	/**
	 * A method named getDoubled that returns a new Recipe with the same steps and
	 * ingredients.
	 * 
	 * @return A new Recipe object with double the quantity of each ingredient.
	 */
	public Recipe getDoubled() {

		Recipe copy = new Recipe(name, category);
		for (Ingredient nolwazi : ingredients) {
			Ingredient matako = new Ingredient(nolwazi.getQuantity() * 2, nolwazi.getUnit(), nolwazi.getType(),
					nolwazi.getCalories());
			copy.addIngredient(matako);
		}

		copy.instructions.addAll(this.instructions);
		return copy;
	}

	/**
	 * Checks if this recipe can be made with a given set of ingredients.
	 * 
	 * @param food The set of ingredients to check against.
	 * @return True if the recipe can be made, false otherwise.
	 */
	public boolean canMake(Set<Ingredient> food) {
		for (Ingredient nolwazi : ingredients) {
			boolean have = false;

			for (Ingredient setNolwazi : food) {
				if (setNolwazi.getType().equals(nolwazi.getType()) && setNolwazi.getUnit().equals(nolwazi.getUnit())) {
					if (nolwazi.getQuantity() <= setNolwazi.getQuantity()) {
						have = true;
						break;
					}

				}
			}
			if (!have) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Converts the recipe to a human-readable string format.
	 *
	 * @return A string representation of the recipe.
	 */
	@Override
	public String toString() {
		StringBuilder string = new StringBuilder("Name: " + name + "\nCategory: " + category + "\n\n\tIngredients:");

		for (Ingredient tote : ingredients) {
			string.append("\n").append(tote.toString());
		}

		string.append("\n\n\tInstructions:\n");
		for (int tote = 0; tote < instructions.size(); tote++) {
			string.append(tote).append(": ").append(instructions.get(tote)).append("\n");
		}
		return string.toString();
	}

	/**
	 * Checks if this recipe is equal to another object.
	 * 
	 * @param obj The object to compare.
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}
		if (this.getClass() != obj.getClass()) {
			return false;
		}
		Recipe other = (Recipe) obj;
		return name.equals(other.name) && category.equals(other.category);
	}

	/**
	 * This method generates a hash code for this recipe.
	 * 
	 * @return The hash code for the recipe.
	 */
	@Override
	public int hashCode() {
		return name.hashCode() * 3 + category.hashCode() * 7;
	}

	/**
	 * Compare this recipe to another recipe for sorting purposes.
	 * 
	 * @param other The recipe to compare to.
	 * @return A negative integer, zero, or a positive as this recipe is less than,
	 *         equal to, or greater than the other recipe.
	 */
	@Override
	public int compareTo(Recipe other) {
		int result = category.compareTo(other.category);
		if (result != 0) {
			return result;
			// result = name.compareTo(other.name);
		}
		return name.compareTo(other.name);
	}

}
