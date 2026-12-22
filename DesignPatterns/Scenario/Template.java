

/*Suppose you have standard and international orders.

Both follow the same sequence, but each operation has different implementation details.

Advantages
1. Strong control over execution sequence

The parent class owns the workflow.

Subclasses cannot change it if the template method is final.

2. Avoids duplicated workflow logic

You don't need to repeat the four method calls in every implementation.

3. Consistency

Every order type follows the same high-level process.

4. Easy customization

Individual operations can be implemented differently.

5. Good for reusable frameworks

You can provide a base workflow and allow different implementations to extend it.

Disadvantages
1. Inheritance creates coupling

All implementations depend on the parent class.

Changing the base class can affect every subclass.

2. Not flexible for dynamic steps

Adding a completely new step requires modifying the template.

3. Subclass explosion

If you have many combinations of order types and payment methods, you may end up creating too many subclasses.

4. Harder to compose

If you want to combine different validation implementations with different payment implementations, inheritance is less convenient than composition.

When should you ADOPT it?
The execution sequence is fixed.

Multiple workflows share the same high-level structure.

Individual steps have different implementations.

You want to enforce a standard processing algorithm.

When should you AVOID it?
Each workflow has a different sequence.

Steps must be added or removed dynamically.

You need to combine many independent components.

The application has many combinations of business rules.

Composition would be simpler than inheritance.

Real-world example: Different payment settlement workflows that all follow the same high-level sequence but implement validation and settlement differently. */

public abstract class Template {

    public final void processOrder(Order order) {

        validateOrder(order);

        checkAvailability(order);

        processPayment(order);

        sendConfirmation(order);
    }

    protected abstract void validateOrder(Order order);

    protected abstract void checkAvailability(Order order);

    protected abstract void processPayment(Order order);

    protected abstract void sendConfirmation(Order order);

}