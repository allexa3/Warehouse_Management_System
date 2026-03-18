package bll;

import dao.OrderDAO;
import model.Order;
import model.Product;

import java.util.List;

/**
 * Handles the business logic for placing and managing orders.
 */
public class OrderBLL {

    private final OrderDAO orderDAO;
    private final ProductBLL productBLL;

    /**
     * Initializes the data access layer components and dependencies required for order processing.
     */
    public OrderBLL() {
        this.orderDAO = new OrderDAO();
        this.productBLL = new ProductBLL();
    }

    /**
     * Retrieves all orders currently registered in the system.
     * Useful for administrative overviews and reporting.
     *
     * @return list of all existing orders
     */
    public List<Order> findAllOrders() {
        return orderDAO.findAll();
    }

    /**
     * Looks up an order by its unique identifier.
     *
     * @param id the order ID to search for
     * @return the matching order or null if not found
     */
    public Order findOrderById(int id) {
        return orderDAO.findById(id);
    }

    /**
     * Attempts to process a new order. This includes:
     * - Validating order fields
     * - Ensuring product stock availability
     * - Inserting the order
     * - Updating the product stock
     * <p>
     * If any step fails, previous steps are rolled back to maintain data consistency.
     *
     * @param order the order to process
     * @return true if the order was successfully processed and committed; false otherwise
     */
    public boolean createOrder(Order order) {
        if (!validateOrder(order)) return false;

        if (!productBLL.hasEnoughStock(order.getProductId(), order.getQuantity())) {
            return false;
        }

        try {
            boolean orderInserted = orderDAO.insert(order);
            if (!orderInserted) return false;

            boolean stockUpdated = productBLL.updateStock(order.getProductId(), -order.getQuantity());
            if (!stockUpdated) {
                orderDAO.delete(order.getId()); // rollback
                return false;
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace(); // Log for debugging
            return false;
        }
    }

    /**
     * Checks whether the provided order contains all necessary and logically valid fields.
     *
     * @param order the order to verify
     * @return true if all fields are valid and populated
     */
    private boolean validateOrder(Order order) {
        if (order == null) return false;
        if (order.getClientId() <= 0) return false;
        if (order.getProductId() <= 0) return false;
        if (order.getQuantity() <= 0) return false;
        return true;
    }
}
