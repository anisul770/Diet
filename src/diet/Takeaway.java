package diet;

import java.util.*;
import java.util.stream.Collectors;

import diet.Order.OrderStatus;


/**
 * Represents a takeaway restaurant chain.
 * It allows managing restaurants, customers, and orders.
 */
public class Takeaway {

	/**
	 * Constructor
	 * @param food the reference {@link Food} object with materials and products info.
	 */
	public Takeaway(Food food){
	}

	/**
	 * Creates a new restaurant with a given name
	 *
	 * @param restaurantName name of the restaurant
	 * @return the new restaurant
	 */
	private List<Restaurant> restaurants = new ArrayList<>();
	public Restaurant addRestaurant(String restaurantName) {
		Restaurant r = new Restaurant(restaurantName,this);
		restaurants.add(r);
		return r;
	}

	/**
	 * Retrieves the names of all restaurants
	 *
	 * @return collection of restaurant names
	 */
	public Collection<String> restaurants() {
		restaurants.sort(Comparator.comparing(Restaurant::getName));
		List<String> s = new ArrayList<>();
		for(Restaurant r : restaurants){
			s.add(r.getName());
		}
		return s;
	}

	/**
	 * Creates a new customer for the takeaway
	 * @param firstName first name of the customer
	 * @param lastName	last name of the customer
	 * @param email		email of the customer
	 * @param phoneNumber mobile phone number
	 *
	 * @return the object representing the newly created customer
	 */
	private List<Customer> customers = new ArrayList<>();
	public Customer registerCustomer(String firstName, String lastName, String email, String phoneNumber) {
		Customer c = new Customer(firstName, lastName, email, phoneNumber);
		customers.add(c);
		return c;
	}

	/**
	 * Retrieves all registered customers
	 *
	 * @return sorted collection of customers
	 */
	public Collection<Customer> customers(){
		customers.sort(Comparator.comparing(Customer::getLastName).thenComparing(Customer::getFirstName));
		return customers;
	}


	/**
	 * Creates a new order for the chain.
	 *
	 * @param customer		 customer issuing the order
	 * @param restaurantName name of the restaurant that will take the order
	 * @param time	time of desired delivery
	 * @return order object
	 */
	
	private List<Order> orders = new ArrayList<>();
	public Order createOrder(Customer customer, String restaurantName, String time) {
		Optional<Restaurant> r = restaurants.stream().filter(d->d.getName().equals(restaurantName)).findFirst();
		if(time.length()==4){
			time = '0'+time;
		}
		String new_time = r.get().getTime(time);
		Order o = new Order(customer, r.get(), new_time);
		o.setStatus(OrderStatus.ORDERED);
		o.setPaymentMethod(Order.PaymentMethod.CASH);
		orders.add(o);
		return o;
	}
	public List<Order> getOrders(){
		orders.sort(Comparator.comparing(o->((Order) o).getCustomer().getFirstName()).thenComparing(o->((Order) o).getCustomer().getLastName()).thenComparing(o->((Order)o).getTime()));
		return orders;
	}
	/**
	 * Find all restaurants that are open at a given time.
	 *
	 * @param time the time with format {@code "HH:MM"}
	 * @return the sorted collection of restaurants
	 */
	public Collection<Restaurant> openRestaurants(String time){
		List<Restaurant> r = restaurants.stream().filter(d -> d.isOpenAt(time)).sorted(Comparator.comparing(Restaurant::getName)).collect(Collectors.toList());
		// List<Restaurant> r = new ArrayList<>();
		// for(Restaurant p: restaurants){
		// 	if(p.isOpenAt(time)) r.add(p);
		// }
		// r.sort(Comparator.comparing(Restaurant::getName));
		return r;
	}
}
//s313931