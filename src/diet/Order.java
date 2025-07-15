package diet;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents and order issued by an {@link Customer} for a {@link Restaurant}.
 *
 * When an order is printed to a string is should look like:
 * <pre>
 *  RESTAURANT_NAME, USER_FIRST_NAME USER_LAST_NAME : DELIVERY(HH:MM):
 *  	MENU_NAME_1->MENU_QUANTITY_1
 *  	...
 *  	MENU_NAME_k->MENU_QUANTITY_k
 * </pre>
 */
public class Order {

	private Customer c;
	private Restaurant r;
	private String time;

	public Order(Customer customer, Restaurant r, String time){
		this.c = customer;
		this.r = r;
		this.time = time;
	}

	/**
	 * Possible order statuses
	 */
	private OrderStatus status;
	public enum OrderStatus {
		ORDERED, READY, DELIVERED
	}

	/**
	 * Accepted payment methods
	 */
	public enum PaymentMethod {
		PAID, CASH, CARD
	}

	/**
	 * Set payment method
	 * @param pm the payment method
	 */
	private PaymentMethod pay;
	public void setPaymentMethod(PaymentMethod pm) {
		pay = pm;
	}

	/**
	 * Retrieves current payment method
	 * @return the current method
	 */
	public PaymentMethod getPaymentMethod() {
		return pay;
	}

	/**
	 * Set the new status for the order
	 * @param os new status
	 */
	public void setStatus(OrderStatus os) {
		status = os;
	}

	/**
	 * Retrieves the current status of the order
	 *
	 * @return current status
	 */
	public OrderStatus getStatus() {
		return status;
	}

	/**
	 * Add a new menu to the order with a given quantity
	 *
	 * @param menu	menu to be added
	 * @param quantity quantity
	 * @return the order itself (allows method chaining)
	 */
	private Map<String,Integer> add_new = new HashMap<>();
	public Order addMenus(String menu, int quantity) {
		add_new.put(menu, quantity);
		return this;
	}
	
	public Map<String,Integer> getMenuMap(){
		return add_new;
	}

	@Override
	public String toString(){
		StringBuilder s = new StringBuilder();
		s.append(r.getName()).append(", ").append(c.getName()).append(" : (").append(time+"):");
		if(!add_new.isEmpty()){
			for(String a : add_new.keySet()){
				s.append("\n\t"+a+"->"+add_new.get(a));
			}
		}
		return s.toString();
	}

	public Restaurant getRestaurant(){
		return r;
	}

	public Customer getCustomer(){
		return c;
	}

	public String getTime(){
		return time;
	}
}
