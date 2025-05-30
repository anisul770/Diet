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
    @Override
	public String getName(){
		return name;
	}
    @Override
	public double getCalories(){
		return calories;
	}
    @Override
	public double getCarbs(){
		return carbs;
	}
    @Override
	public double getFat(){
		return fat;
	}
    @Override
	public double getProteins(){
		return proteins;
	}
    @Override
	public boolean per100g(){
		return true;
	}
}
