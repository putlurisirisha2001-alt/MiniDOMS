package MiniDOMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import MiniDOMS.Model.Order;
import MiniDOMS.Service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {


    @Autowired
    private OrderService orderService;

    @GetMapping
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping("/add")
    public String addOrder(@RequestBody Order order) {
        orderService.addOrder(order);
        return "Order added successfully!";
    }

    @PutMapping("/update/{id}")
    public String updateOrder(@PathVariable int id, @RequestParam String status) {
        boolean updated = orderService.updateStatus(id, status);
        if (updated) return "Order status updated!";
        else return "Order not found!";
    }
}
