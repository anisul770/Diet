package diet;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import diet.Order.OrderStatus;

/**
 * Represents a restaurant class with given opening times and a set of menus.
 */
public class Restaurant {
	

	private String name;
	private Takeaway T;

	public Restaurant(String name,Takeaway T){
		this.name = name;
		this.T = T;
	}
	/**
	 * retrieves the name of the restaurant.
	 *
	 * @return name of the restaurant
	 */
	public String getName() {
		return name;
	}

	/**
	 * Define opening times.
	 * Accepts an array of strings (even number of elements) in the format {@code "HH:MM"},
	 * so that the closing hours follow the opening hours
	 * (e.g., for a restaurant opened from 8:15 until 14:00 and from 19:00 until 00:00,
	 * arguments would be {@code "08:15", "14:00", "19:00", "00:00"}).
	 *
	 * @param hm sequence of opening and closing times
	 */
	private String open_time[] = {};
	public void setHours(String ... hm) {
		this.open_time = hm;
	}

	public String getTime(String time){
		if((open_time[0].compareTo(time)<=0 && open_time[1].compareTo(time)>=0)||(open_time[2].compareTo(time)<=0 && open_time[3].compareTo(time)>=0)){
			return time;
		}
		else if(open_time[1].compareTo(time)<=0 && open_time[2].compareTo(time)>=0){
			return open_time[2];
		}
		else return open_time[0];
	}
	/**
	 * Checks whether the restaurant is open at the given time.
	 *
	 * @param time time to check
	 * @return {@code true} is the restaurant is open at that time
	 */
	public boolean isOpenAt(String time){
		for(int i=0;i<open_time.length;i+=2){
			if(open_time[i].compareTo(time)<=0 && open_time[i+1].compareTo(time)>=0){
				return true;
			}
		}
		return false;
	}

	/**
	 * Adds a menu to the list of menus offered by the restaurant
	 *
	 * @param menu	the menu
	 */
	private List<Menu> menus = new ArrayList<>();
	public void addMenu(Menu menu) {
		menus.add(menu);
	}

	/**
	 * Gets the restaurant menu with the given name
	 *
	 * @param name	name of the required menu
	 * @return menu with the given name
	 */
	public Menu getMenu(String name) {
		Optional<Menu> m = menus.stream().filter(d->d.getName().equals(name)).findFirst();
		if(m.isPresent()) return m.get();
		return null;
	}

	/**
	 * Retrieve all order with a given status with all the relative details in text format.
	 *
	 * @param status the status to be matched
	 * @return textual representation of orders
	 */

	public String ordersWithStatus(OrderStatus status) {
		StringBuilder s = new StringBuilder();
		
		for(Order o : T.getOrders()){
			if(o.getStatus().equals(status)){
				s.append(o.getRestaurant().getName()).append(", ").append(o.getCustomer().getName()).append(" : (").append(o.getTime()+"):");
				if(!o.getMenuMap().isEmpty()){
					for(String a : o.getMenuMap().keySet()){
						s.append("\n\t"+a+"->"+o.getMenuMap().get(a));
					}
				}
				s.append('\n');
			}

		}
		return s.toString();
	}
}
