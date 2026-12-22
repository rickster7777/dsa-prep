@Service
@RequiredArgsConstructor
public class SimpleOrchestrator {

    private final OrderValidationService validationService;
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public void placeOrder(Order order) {

        validationService.validate(order);

        inventoryService.checkAvailability(order);

        paymentService.processPayment(order);

        notificationService.sendConfirmation(order);
    }
}

/*
Advantages
1. Very easy to understand
2. Easy to debug
3. Easy to test
4. Explicit workflow

Disadvantages
1. The orchestrator knows all processing components
If you introduce a new fraud detection service, you must modify OrderService.
This creates some coupling between the orchestrator and the processing components.

2. The service can become large
3. Less suitable for plugin-style architectures
4. Different workflows can create complex conditional logic

When should you ADOPT it?
The workflow is fixed and relatively small.
You have a limited number of processing steps.
The sequence should be explicitly visible.
The same workflow applies to most orders.
You want straightforward debugging and testing.

When should you AVOID it?
You have dozens of independently configurable processors.
Different modules should register new processing steps automatically.
The workflow changes frequently.
The main service is becoming a large collection of conditional statements.
*/