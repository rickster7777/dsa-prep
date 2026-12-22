public class Strategy {
    
}
/*
How it works
You define a common interface and provide multiple implementations.

The application selects one based on the business requirement.

For example:


text
                  OrderService
                       |
                Select strategy
                       |
          +------------+------------+
          |            |            |
       Standard      Express    International
        Strategy     Strategy     Strategy
Each strategy implements its own processing logic.

Advantages
1. Eliminates complex if-else logic
Instead of writing many conditional statements, you select the required implementation.

2. Supports runtime selection
You can select the strategy based on order type, payment method, customer category or another business condition.

3. Easy to add new strategies
A new strategy can be introduced without modifying existing strategies.

4. Independent testing
Each algorithm can be tested separately.

5. Better separation of business rules
Standard, express and international order rules don't need to be mixed together.

Disadvantages
1. More classes
Every strategy needs an implementation.

2. Strategy selection must be managed
You need to determine which strategy applies.

3. Potential duplication
If multiple strategies share almost identical workflows, you might duplicate code.

4. Unnecessary for a single workflow
If every order follows exactly the same process, Strategy adds little value.

When should you ADOPT it?
Multiple order types require different workflows.
Payment processing varies by payment method.
Shipping logic differs by delivery option.
Business rules vary by customer category.
You need to select algorithms at runtime.

When should you AVOID it?
You have one fixed workflow.
Differences between implementations are very small.
You would create many strategies with nearly identical code.
Simple service orchestration would solve the problem.
Real-world example: A checkout system that selects Cash on Delivery, Card Payment, UPI or Wallet processing based on the selected payment method.


*/
