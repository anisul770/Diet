package diet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Facade class for the diet management.
 * It allows defining and retrieving raw materials and products.
 *
 */
public class Food {

	/**
	 * Define a new raw material.
	 * The nutritional values are specified for a conventional 100g quantity
	 * @param name unique name of the raw material
	 * @param calories calories per 100g
	 * @param proteins proteins per 100g
	 * @param carbs carbs per 100g
	 * @param fat fats per 100g
	 */
	private List<NutritionalElement> materials = new ArrayList<>();

	public void defineRawMaterial(String name, double calories, double proteins, double carbs, double fat) {
		RawMaterials m = new RawMaterials(name, calories, proteins, carbs, fat);
		materials.add(m);
	}

	/**
	 * Retrieves the collection of all defined raw materials
	 * @return collection of raw materials though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> rawMaterials() {
		materials.sort(Comparator.comparing(NutritionalElement::getName));
		return materials;
	}

	/**
	 * Retrieves a specific raw material, given its name
	 * @param name  name of the raw material
	 * @return  a raw material though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRawMaterial(String name) {
		Optional<NutritionalElement> m = materials.stream().filter(d->d.getName().equals(name)).findFirst();
		return m.get();
	}

	/**
	 * Define a new packaged product.
	 * The nutritional values are specified for a unit of the product
	 * @param name unique name of the product
	 * @param calories calories for a product unit
	 * @param proteins proteins for a product unit
	 * @param carbs carbs for a product unit
	 * @param fat fats for a product unit
	 */

	private List<NutritionalElement> list_products = new ArrayList<>();
	public void defineProduct(String name, double calories, double proteins, double carbs, double fat) {
		Product p = new Product(name, calories, proteins, carbs, fat);
		list_products.add(p);
	}

	/**
	 * Retrieves the collection of all defined products
	 * @return collection of products though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> products() {
		list_products.sort(Comparator.comparing(NutritionalElement::getName));
		return list_products;
	}

	/**
	 * Retrieves a specific product, given its name
	 * @param name  name of the product
	 * @return  a product though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getProduct(String name) {
		Optional<NutritionalElement> p = list_products.stream().filter(d->d.getName().equals(name)).findFirst();
		return p.get();
	}

	/**
	 * Creates a new recipe stored in this Food container.
	 *  
	 * @param name name of the recipe
	 * @return the newly created Recipe object
	 */

	private List<NutritionalElement> recipes = new ArrayList<>();

	public Recipe createRecipe(String name) {
		Recipe r = new Recipe(name,this);
		recipes.add(r);
		return r;
	}
	
	/**
	 * Retrieves the collection of all defined recipes
	 * @return collection of recipes though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> recipes() {
		recipes.sort(Comparator.comparing(NutritionalElement::getName));
		return recipes;
	}

	/**
	 * Retrieves a specific recipe, given its name
	 * @param name  name of the recipe
	 * @return  a recipe though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRecipe(String name) {
		Optional<NutritionalElement> r = recipes.stream().filter(d->d.getName().equals(name)).findFirst();
		return r.get();
	}

	/**
	 * Creates a new menu
	 * 
	 * @param name name of the menu
	 * @return the newly created menu
	 */
	private List<Menu> menuList = new ArrayList<>();

	public Menu createMenu(String name) {
		Menu m = new Menu(name, this);
		menuList.add(m);
		return m;
	}
}