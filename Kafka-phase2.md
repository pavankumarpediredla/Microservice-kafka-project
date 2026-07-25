Phase 2: Partitions

First, what problem are partitions solving?

Imagine your restaurant has only one chef.

    100 Customers
      │
      ▼
    Chef 1

If 1,000 customers arrive:

    1000 Orders
      │
      ▼
    Chef 1

What happens?

1.Orders pile up.
2.Customers wait.
3.The chef becomes the bottleneck.

One chef cannot cook everything quickly.

Solution

Hire more chefs.

    1000 Orders
            │
    ────────────────────
    │        │        │
    Chef1   Chef2   Chef3

Now all chefs cook simultaneously.
The restaurant becomes much faster.
Kafka uses the exact same idea.

Without Partitions

Suppose a topic has no partitions.
    
    Producer
        │
        ▼
    order-topic
        │
        ▼
    One Storage
        │
        ▼
    One Consumer

Every Message goes to one place.
only one consumer can process them.

With Partitions
Kafka splits a topic into multiple pieces.

    order-topic
    ───────────────
    Partition 0
    Partition 1
    Partition 2

Each partition ia an independent,ordered log.

What is a Partition?
A partition is simply a sequence of messages stored in order.

Example:

    Partition 0
    
    Order101
    
    Order102
    
    Order103
    
    Order104

