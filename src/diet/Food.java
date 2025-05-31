package diet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;

/**
 * Facade class for the diet management.
 * It allows defining and retrieving raw materials and products.
 *
 */
public class Food{

	/**
	 * Define a new raw material.
	 * The nutritional values are specified for a conventional 100g quantity
	 * @param name unique name of the raw material
	 * @param calories calories per 100g
	 * @param proteins proteins per 100g
	 * @param carbs carbs per 100g
	 * @param fat fats per 100g
	 */
	private ArrayList<NutritionalElement> materials = new ArrayList<>();
	private ArrayList<NutritionalElement> listProducts = new ArrayList<>();
	private ArrayList<NutritionalElement> listRecipe = new ArrayList<>();
	
	public void defineRawMaterial(String name, double calories, double proteins, double carbs, double fat) {
		Material m1 = new Material(name, calories, proteins, carbs, fat);
		materials.add(m1);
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
		NutritionalElement nm;
		for(int i=0;i<materials.size();i++){
			if(materials.get(i).getName()==name){
				nm = materials.get(i);
				return nm;
			}
		}
		return null;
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

	public void defineProduct(String name, double calories, double proteins, double carbs, double fat) {
		Product pd = new Product(name, calories, proteins, carbs, fat);
		listProducts.add(pd);
	}

	/**
	 * Retrieves the collection of all defined products
	 * @return collection of products though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> products() {
		listProducts.sort(Comparator.comparing(NutritionalElement::getName));
		return listProducts;
	}

	/**
	 * Retrieves a specific product, given its name
	 * @param name  name of the product
	 * @return  a product though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getProduct(String name) {
		NutritionalElement nm;
		for(int i=0;i<listProducts.size();i++){
			if(listProducts.get(i).getName()==name){
				nm = listProducts.get(i);
				return nm;
			}
		}
		return null;
	}

	/**
	 * Creates a new recipe stored in this Food container.
	 *  
	 * @param name name of the recipe
	 * @return the newly created Recipe object
	 */
	public Recipe createRecipe(String name) {
		Recipe rp = new Recipe(name,this);
		listRecipe.add(rp);
		return rp;
	}
	
	
	/**
	 * Retrieves the collection of all defined recipes
	 * @return collection of recipes though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> recipes() {
		listRecipe.sort(Comparator.comparing(NutritionalElement::getName));
		return listRecipe;
	}

	/**
	 * Retrieves a specific recipe, given its name
	 * @param name  name of the recipe
	 * @return  a recipe though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRecipe(String name) {
		NutritionalElement nm;
		for(int i=0;i<listRecipe.size();i++){
			if(listRecipe.get(i).getName()==name){
				nm = listRecipe.get(i);
				return nm;
			}
		}
		return null;
	}

	/**
	 * Creates a new menu
	 * 
	 * @param name name of the menu
	 * @return the newly created menu
	 */
	public Menu createMenu(String name) {
		Menu mn = new Menu(name);
		return mn;
	}

}