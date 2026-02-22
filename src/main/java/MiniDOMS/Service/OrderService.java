package MiniDOMS.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import MiniDOMS.Model.Order;
@Service
public class OrderService {
	private final List<Order> orders = new ArrayList<>();

	public List<Order> getAllOrders() {
		return orders;
	}

	public void addOrder(Order order) {
		orders.add(order);
	}
	
	public boolean updateStatus(int id, String status) {
		for (Order o : orders) {
			if (o.getId() == id) {
				o.setStatus(status);
				return true;
			}
		}
		return false;
	}
}



