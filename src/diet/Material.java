package diet;

public class Material implements NutritionalElement  {
	String name;
	double calories,proteins,carbs,fat;
    public Material(String name, double calories, double proteins, double carbs, double fat){
        this.name = name;
		this.calories = calories;
		this.proteins = proteins;
		this.carbs = carbs;
		this.fat = fat;
    }
	public String getName(){
		return name;
	}
	public double getCalories(){
		return calories;
	}
	public double getCarbs(){
		return carbs;
	}
	public double getFat(){
		return fat;
	}
	public double getProteins(){
		return proteins;
	}
	public boolean per100g(){
		return true;
	}
}
