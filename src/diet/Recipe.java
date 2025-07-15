package diet;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recipe of the diet.
 * 
 * A recipe consists of a a set of ingredients that are given amounts of raw materials.
 * The overall nutritional values of a recipe can be computed
 * on the basis of the ingredients' values and are expressed per 100g
 * 
 *
 */
public class Recipe implements NutritionalElement {
	
	/**
	 * Adds the given quantity of an ingredient to the recipe.
	 * The ingredient is a raw material.
	 * 
	 * @param material the name of the raw material to be used as ingredient
	 * @param quantity the amount in grams of the raw material to be used
	 * @return the same Recipe object, it allows method chaining.
	 */
	private String name;
	private double calories,proteins,carbs,fat;
	private Food f;
	private List<Ingredient> ingredients = new ArrayList<>();
	private double quantity;

	public Recipe(String name,Food f){
		this.name = name;
		this.f = f;
	}

	public void setQuantity(double quantity){
		this.quantity = quantity;
	}

	public double getQuantity(){
		return quantity;
	}

	public Recipe addIngredient(String material, double quantity) {

		Ingredient in = new Ingredient(material, quantity,f);
		ingredients.add(in);
		return this;
	}

	@Override
	public String getName() {
		return name;
	}

	
	@Override
	public double getCalories() {
		calories = 0;
		double quantity = 0;
		for(Ingredient in : ingredients){
			calories+=in.getName().getCalories()*(in.getQuantity()/100);
			quantity+=in.getQuantity();
		}
		return calories*(100/quantity);
	}
	

	@Override
	public double getProteins() {
		proteins = 0;
		double quantity = 0;
		for(Ingredient in : ingredients){
			proteins+=in.getName().getProteins()*(in.getQuantity()/100);
			quantity+=in.getQuantity();
		}
		return proteins*(100/quantity);
	}

	@Override
	public double getCarbs() {
		carbs = 0;
		double quantity = 0;
		for(Ingredient in : ingredients){
			carbs+=in.getName().getCarbs()*(in.getQuantity()/100);
			quantity+=in.getQuantity();
		}
		return carbs*(100/quantity);
	}

	@Override
	public double getFat() {
		fat = 0;
		double quantity = 0;
		for(Ingredient in : ingredients){
			fat+=in.getName().getFat()*(in.getQuantity()/100);
			quantity+=in.getQuantity();
		}
		return fat*(100/quantity);
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Recipe} class it must always return {@code true}:
	 * a recipe expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}

	@Override

	public String toString(){
		if(ingredients.size()==0) return "";
		StringBuilder s = new StringBuilder();
		for(Ingredient i : ingredients){
			s.append(i.getName().getName()).append(" : ").append(i.getQuantity()).append("\n");
		}
		return s.toString();
	}
	
}
