package diet;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a complete menu.
 * 
 * It can be made up of both packaged products and servings of given recipes.
 *
 */
public class Menu implements NutritionalElement {

	/**
	 * Adds a given serving size of a recipe.
	 * The recipe is a name of a recipe defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param recipe the name of the recipe to be used as ingredient
	 * @param quantity the amount in grams of the recipe to be used
	 * @return the same Menu to allow method chaining
	 */
	private String name;
	private double calories,proteins,carbs,fat;
	private List<NutritionalElement> recipes = new ArrayList<>();
	private List<NutritionalElement> prodList = new ArrayList<>();

	private Food f;

	public Menu(String name,Food f){
		this.f = f;
		this.name = name;
	}

    public Menu addRecipe(String recipe, double quantity) {
		Optional<NutritionalElement> r = f.recipes().stream().filter(d->d.getName().equals(recipe)).findFirst();
		if(r.isPresent()) {
			((Recipe) r.get()).setQuantity(quantity);
			recipes.add(r.get());
		}
		return this;
	}

	/**
	 * Adds a unit of a packaged product.
	 * The product is a name of a product defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param product the name of the product to be used as ingredient
	 * @return the same Menu to allow method chaining
	 */
    public Menu addProduct(String product) {
		Optional<NutritionalElement> p = f.products().stream().filter(d->d.getName().equals(product)).findFirst();
		if(p.isPresent()){
			prodList.add(p.get());
		}
		return this;
	}

	@Override
	public String getName() {
		return name;
	}

	/**
	 * Total KCal in the menu
	 */
	@Override
	public double getCalories() {
		calories = 0;
		for(NutritionalElement r : recipes){
			calories+=r.getCalories()*((Recipe)r).getQuantity()/100;
		}
		for(NutritionalElement p : prodList){
			calories+=p.getCalories();
		}
		return calories;
	}

	/**
	 * Total proteins in the menu
	 */
	@Override
	public double getProteins() {
		proteins = 0;
		for(NutritionalElement r : recipes){
			proteins+=r.getProteins()*((Recipe)r).getQuantity()/100;
		}
		for(NutritionalElement p : prodList){
			proteins+=p.getProteins();
		}
		return proteins;
	}

	/**
	 * Total carbs in the menu
	 */
	@Override
	public double getCarbs() {
		carbs = 0;
		for(NutritionalElement r : recipes){
			carbs+=r.getCarbs()*((Recipe)r).getQuantity()/100;
		}
		for(NutritionalElement p : prodList){
			carbs+=p.getCarbs();
		}
		return carbs;
	}

	/**
	 * Total fats in the menu
	 */
	@Override
	public double getFat() {
		fat = 0;
		for(NutritionalElement r : recipes){
			fat+=r.getFat()*((Recipe)r).getQuantity()/100;
		}
		for(NutritionalElement p : prodList){
			fat+=p.getFat();
		}
		return fat;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Menu} class it must always return {@code false}:
	 * nutritional values are provided for the whole menu.
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}
}