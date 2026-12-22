import java.util.List;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

interface OrderProcess {

    void execute();
}

public class SpringOrder {

    // VAlidate Order
    @Service
    @Order(1)
    public class ValidateOrder implements OrderProcess {

        @Override
        public void execute() {
            System.out.println("1. Validating Order");
        }
    }

    // Check Inventory
    @Service
    @Order(2)
    public class CheckInventory implements OrderProcess {

        @Override
        public void execute() {
            System.out.println("2. Checking Inventory");
        }
    }

    // Process Payment
    @Service
    @Order(3)
    public class ProcessPayment implements OrderProcess {

        @Override
        public void execute() {
            System.out.println("3. Processing Payment");
        }
    }

    // Send Confirmation
    @Service
    @Order(4)
    public class SendConfirmation implements OrderProcess {

        @Override
        public void execute() {
            System.out.println("4. Sending Confirmation");
        }
    }
}

@Component
class OrderExecutor implements org.springframework.boot.CommandLineRunner {

    private final List<OrderProcess> orderProcesses;

    public OrderExecutor(List<OrderProcess> orderProcesses) {
        this.orderProcesses = orderProcesses;
    }

    public void executeOrder() {

        for (OrderProcess process : orderProcesses) {
            process.execute();
        }
    }

    @Override
    public void run(String... args) {
        executeOrder();
    }
}

/*
When should you ADOPT it?
You have many independent processors.

You want developers to add new processors without modifying the orchestrator.

The sequence is relatively stable.

All processors implement a common contract.

You need a simple plugin-style architecture.

When should you AVOID it?
The workflow has complicated branching and conditional transitions.

Each processor must dynamically choose the next processor.

Processing steps must be configured by business users at runtime.

You have only two or three simple steps and don't need extensibility.

Ordering has complex dependencies that cannot be represented by a simple priority number.

Real-world example: An extensible request-processing pipeline containing validation, authorization, audit logging, enrichment and other ordered processors.

Important production consideration
Don't use @Order as a replacement for business workflow configuration.

For example, if an administrator must change the order of operations at runtime, @Order is not sufficient because it is normally defined in application code.

You would need a configurable workflow engine or database-driven orchestration.
*/