package diet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
	String name;
	double calories,fat,proteins,carbs;
	double quantity = 0;
	private Food food;
	private ArrayList<Ingredient> ingredients = new ArrayList<>();
	
	public Recipe(String name, Food food){
		this.name =name;
		this.food =food;
	}
	public Recipe addIngredient(String material, double quantity) {
		Ingredient i = new Ingredient(material, quantity);
		ingredients.add(i);
		this.quantity += quantity;
		calculate();
		return this;
	}
	
	public void calculate(){
		double calories=0,fat=0,carbs=0,proteins=0;
		List<NutritionalElement> prod = new ArrayList<>(food.products());
		List<NutritionalElement> mat = new ArrayList<>(food.rawMaterials());
		if(prod.size()!=0){
			for(int i=0;i<ingredients.size();i++){
				for(int j=0;j<prod.size();j++){
					if(prod.get(j).getName()==ingredients.get(i).material){
						calories += prod.get(j).getCalories()*ingredients.get(i).quantity/100;
						fat += prod.get(j).getFat()*ingredients.get(i).quantity/100;
						proteins += prod.get(j).getProteins()*ingredients.get(i).quantity/100;
						carbs += prod.get(j).getCarbs()*ingredients.get(i).quantity/100;
					}
				}
			}
		}
		if(mat.size()!=0){
			for(int i=0;i<ingredients.size();i++){
				for(int j=0;j<mat.size();j++){
					if(mat.get(j).getName()==ingredients.get(i).material){
						calories += mat.get(j).getCalories()*ingredients.get(i).quantity;
						fat += mat.get(j).getFat()*ingredients.get(i).quantity;
						proteins += mat.get(j).getProteins()*ingredients.get(i).quantity;
						carbs += mat.get(j).getCarbs()*ingredients.get(i).quantity;
					}
				}
			}
		}
		this.calories = calories;
		this.carbs =carbs;
		this.fat = fat;
		this.proteins =proteins;
	}



	@Override
	public String getName() {
		return name;
	}

	
	@Override
	public double getCalories() {
		return calories/quantity;
	}
	

	@Override
	public double getProteins() {
		return proteins/quantity;
	}

	@Override
	public double getCarbs() {
		return carbs/quantity;
	}

	@Override
	public double getFat() {
		return fat/quantity;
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
		if(name==null) return "";
		String n = "";
		for(char a : name.toCharArray()){
			if(a==' ')	n += '\n';
			else n += a;
		}
		// StringBuilder n = new StringBuilder();
		// for(char a : name.toCharArray()){
		// 	n.append(a==' ' ? '\n' : a);
		// }
		// n = n.toString();
		return n;
	}
	
}
