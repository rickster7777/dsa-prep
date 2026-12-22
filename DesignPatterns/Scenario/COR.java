public class COR {

    public static void main(String[] args) {
        OrderHandler orderChain = createOrderChain(
                new BasicOrderValidator(),
                new DemoInventoryService(),
                new DemoPaymentService(),
                new ConsoleConfirmationService());

        OrderService orderService = new OrderService(orderChain);
        orderService.placeOrder(new Order("order-101", "product-42", 2, 49.99, "customer@example.com"));
    }

    public static OrderHandler createOrderChain(
            OrderValidator validator,
            InventoryService inventoryService,
            PaymentService paymentService,
            ConfirmationService confirmationService) {
        return new ValidateOrderHandler(
                validator,
                new CheckAvailabilityHandler(
                        inventoryService,
                        new ProcessPaymentHandler(
                                paymentService,
                                new SendOrderConfirmationHandler(confirmationService))));
    }

    public static class Order {
        private final String orderId;
        private final String productId;
        private final int quantity;
        private final double amount;
        private final String email;

        public Order(String orderId, String productId, int quantity, double amount, String email) {
            this.orderId = orderId;
            this.productId = productId;
            this.quantity = quantity;
            this.amount = amount;
            this.email = email;
        }

        public String getOrderId() {
            return orderId;
        }

        public String getProductId() {
            return productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getAmount() {
            return amount;
        }

        public String getEmail() {
            return email;
        }
    }

    public interface OrderHandler {
        void handle(Order order);
    }

    public interface OrderValidator {
        void validate(Order order);
    }

    public interface InventoryService {
        void checkAvailability(Order order);
    }

    public interface PaymentService {
        void processPayment(Order order);
    }

    public interface ConfirmationService {
        void sendConfirmation(Order order);
    }

    private abstract static class BaseOrderHandler implements OrderHandler {
        private final OrderHandler next;

        private BaseOrderHandler(OrderHandler next) {
            this.next = next;
        }

        @Override
        public final void handle(Order order) {
            process(order);
            if (next != null) {
                next.handle(order);
            }
        }

        protected abstract void process(Order order);
    }

    private static class ValidateOrderHandler extends BaseOrderHandler {
        private final OrderValidator validator;

        private ValidateOrderHandler(OrderValidator validator, OrderHandler next) {
            super(next);
            this.validator = validator;
        }

        @Override
        protected void process(Order order) {
            validator.validate(order);
            System.out.println("Order validated");
        }
    }

    private static class CheckAvailabilityHandler extends BaseOrderHandler {
        private final InventoryService inventoryService;

        private CheckAvailabilityHandler(InventoryService inventoryService, OrderHandler next) {
            super(next);
            this.inventoryService = inventoryService;
        }

        @Override
        protected void process(Order order) {
            inventoryService.checkAvailability(order);
        }
    }

    private static class ProcessPaymentHandler extends BaseOrderHandler {
        private final PaymentService paymentService;

        private ProcessPaymentHandler(PaymentService paymentService, OrderHandler next) {
            super(next);
            this.paymentService = paymentService;
        }

        @Override
        protected void process(Order order) {
            paymentService.processPayment(order);
        }
    }

    private static class SendOrderConfirmationHandler extends BaseOrderHandler {
        private final ConfirmationService confirmationService;

        private SendOrderConfirmationHandler(ConfirmationService confirmationService) {
            super(null);
            this.confirmationService = confirmationService;
        }

        @Override
        protected void process(Order order) {
            confirmationService.sendConfirmation(order);
        }
    }

    public static class OrderService {
        private final OrderHandler firstHandler;

        public OrderService(OrderHandler firstHandler) {
            this.firstHandler = firstHandler;
        }

        public void placeOrder(Order order) {
            firstHandler.handle(order);
        }
    }

    private static class BasicOrderValidator implements OrderValidator {
        @Override
        public void validate(Order order) {
            if (order == null
                    || isBlank(order.getOrderId())
                    || isBlank(order.getProductId())
                    || order.getQuantity() <= 0
                    || !(order.getAmount() > 0)
                    || Double.isInfinite(order.getAmount())
                    || isBlank(order.getEmail())) {
                throw new IllegalArgumentException("Invalid order");
            }
        }

        private boolean isBlank(String value) {
            return value == null || value.trim().isEmpty();
        }
    }

    private static class DemoInventoryService implements InventoryService {
        @Override
        public void checkAvailability(Order order) {
            System.out.println("Availability checked for " + order.getProductId());
        }
    }

    private static class DemoPaymentService implements PaymentService {
        @Override
        public void processPayment(Order order) {
            System.out.println("Payment processed: $" + order.getAmount());
        }
    }

    private static class ConsoleConfirmationService implements ConfirmationService {
        @Override
        public void sendConfirmation(Order order) {
            System.out.println("Confirmation sent to " + order.getEmail());
        }
    }
}


/*

Advantages
1. Low coupling between handlers

Validation doesn't need to know how payment works.

It only knows that it should pass execution to the next handler.

2. Flexible execution

A handler can decide whether to continue.

3. Easy to extend

You can introduce a new handler without modifying the internal business logic of existing handlers.

4. Good separation of responsibilities

Every handler performs one specific task.

5. Reusable handlers

A validation handler can potentially be reused in another processing chain.

Disadvantages
1. More code and configuration

You need an interface, handler implementations, chain initialization, and potentially an abstract base class.

For a four-step workflow, this can be unnecessary complexity.

2. Execution order is not immediately visible

A developer must inspect the chain configuration to understand the complete sequence.

3. Difficult debugging

Execution passes from one handler to another.

Tracing failures may be more difficult than in a simple service method.

4. Chain configuration errors
Incorrect linking can cause handlers to execute in the wrong order or create circular references.

5. Singleton concurrency problems
If Spring singleton handlers share mutable next references and the chain is modified per request, concurrent requests can interfere with one another.

When should you ADOPT it?
Each handler should decide whether to continue.
You need flexible delegation.
Some processing steps are conditional.
You want to reuse handlers across different chains.
You have a workflow where the next handler depends on the current handler's result.

When should you AVOID it?
The workflow is fixed and simple.
All steps always execute in the same sequence.
The orchestrator needs centralized control.
You don't need dynamic delegation.
Your team would struggle to maintain the additional abstraction.
*/