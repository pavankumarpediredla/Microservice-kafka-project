Phase 1 – Kafka Foundation

Imagine you're building a restaurant ordering system.

We have three microservices:
            
             Customer
                │
                ▼
            Order Service
                │
                ▼
              Kafka
                │
             ┌──┴───────────────┐
             ▼                  ▼
         Inventory        Notification
          Service            Service

The customer places an order.

Order Service does not directly call Inventory Service or Notification Service.

Instead, it tells Kafka:
   "A new order had been created."

Kafka then delivers that information to any service interested in it.


Suppose there is no Kafka:

                Customer
                
                ↓
                
                Order Service
                
                │
                
                ├──► Inventory Service
                
                ├──► Notification Service
                
                ├──► Billing Service
                
                ├──► Delivery Service
                
                └──► Analytics Service

Order Service must know every other service.

Problems:

1.Tight coupling
2.If Inventory is down, Order may fail
3.Adding a new service requires modifying Order Service
4.Difficult to scale

                    
                Customer
                    
                    ↓
                    
                Order Service
                    
                    ↓
                    
                  Kafka
                    
                    ↓
                    
                Inventory
                    
                    ↓
                    
                Notification
                    
                    ↓
                    
                 Billing
                    
                    ↓
                    
                 Analytics

Order service knows only one thing:
 "send event to Kafka."
That's it.

1.Producer :A Producer publishes messages to Kafka.

Restaurant example:
 Waiter writes the customer's order and pins it to the kitchen board.
The waiter does not cook the food.
He only delivers the order.

Spring Boot :

        KafkaTemplate.send("order-topic",orderEvent);
Internally :

            Producer
               |
            Serialize Object
               |
            Choose Partition
               |
            Send to broker

Producer's job ends here.

2.Broker : A broker is simply a Kafka server.

Imagine a restaurant notice board.


            Waiter 
              |
            Order Board
              |
            Chef

The board stores ever order.

Kafka Broker stores every message.

Example:

          Broker
            
            │
            
            ├── order-topic
            
            ├── payment-topic
            
            ├── inventory-topic
            
            └── notification-topic  

A Broker is responsible for:

1.Receiving messages.
2.Storing messages
3.Serving consumers
4.Replicating data to other brokers

3.Topic: Think of a Topic as a category.

Computer example:

    Documents
    
    Movies
    
    Music
    
    Pictures

Each folder stores different files.

Kafka:

    order-topic
    
    payment-topic
    
    inventory-topic
    
    notification-topic

Restaurant:

    Orders Board
    
    Payments Board
    
    Delivery Board

Messages never mix.

Example :Suppose Order Service creates two orders.

    Order 101
    Pizza
    Cusomer A

    Order 102
    Burger
    Customer B

Kafka stores:

    order-topic
    ──────────────
    Order101
    Order102

4.Consumer: Consumers read messages.

Restaurant :

    Chef reads orders from the board.

Spring Boot :
    
    @KaffkaListener(topics="order-topic")

public void consume(OrderEvent event){
}

Internally:

    Broker
      |
    Read Message
      |
    Deserialize
      |
    Business Logic

Consumer never knows who produced the message.

   [Producer ->  Broker  -> Consumer]

            Order Service
                  │
                  ▼
                Producer
                  │
                  ▼
                Broker
                  │
                  ▼
                Topic
                  │
                  ▼
               Consumer
                  │
                  ▼
            Inventory Service


Real example :
Customer orders a pizza.
    
    {
    "orderId":101,
    "item":"Pizza"
    }

Order Service sends:
                   
                  kafkaTemplate.send("order-topic",event);

Broker stores:

    order-topic
    
    Order101

Inventory receives:

    @KafkaListener(topics="order-topic")

Inventory updates stock.


Why Kafka is Fast

Suppose we use a database.

Every insert usually involves:

            Insert
            
            ↓
            
            Indexes
            
            ↓
            
            Locks
            
            ↓
            
            Transaction
            
            ↓
            
            Commit

Many operations happen before the data is safely stored.



Kafka works differently.

        Append
          ↓
        Done

Imagine a notebook.
Instead of editing old pages:
        
        Page1
        
        Page2
        
        Page3
        
        Page4

You simply write on the next blank page.

    No searching.
    
    No updating.
    
    No deleting.
    
    Just append.

That's why Kafka can handle millions of messages per second




Kafka Message Lifecycle
      
      Customer
        ↓
      Order Service
        ↓
      Producer
        ↓
      Serialization
        ↓
      Broker
        ↓
      Topic
        ↓
      Consumer
        ↓
      Deserialization
        ↓
      Inventory Updated

Every message follows exactly this journey.


| Component | Purpose              | Restaurant Example |
| --------- | -------------------- | ------------------ |
| Producer  | Sends messages       | Waiter             |
| Broker    | Stores messages      | Order board        |
| Topic     | Category of messages | Orders board       |
| Consumer  | Reads messages       | Chef               |
| Message   | Data being exchanged | Customer order     |

1. Why do we use Kafka instead of Order Service calling Inventory Service directly?
   Answer

Because Kafka decouples services.

Without Kafka:

    Order Service
    │
    ├──► Inventory Service
    ├──► Notification Service
    ├──► Payment Service
    └──► Analytics Service

Problems:

Order Service must know every service.
If Inventory Service is down, Order Service may fail.
Adding a new service requires changing Order Service.
Tight coupling between services.

With Kafka:

    Order Service
    │
    ▼
    Kafka
    │
    ┌────┼────┐
    ▼    ▼    ▼
    Inventory
    Notification
    Analytics

Now Order Service only sends an event:

"Order Created"

It doesn't care who consumes it.

Key takeaway: Kafka provides loose coupling, better scalability, and resilience.

2. What is the difference between a Broker and a Topic?

Many beginners confuse these two.

Broker

A Broker is the Kafka server.

Think of it as an entire library building.
    
    Broker
    
    ├── order-topic
    ├── payment-topic
    ├── inventory-topic
    └── notification-topic

A broker stores many topics.

Topic

A Topic is a logical category inside a broker.

Think of a bookshelf inside the library.

Library (Broker)

    │
    ├── Fiction Shelf (Topic)
    ├── Science Shelf (Topic)
    └── History Shelf (Topic)

Restaurant analogy:

Restaurant

Notice Board (Broker)

    │
    ├── Orders Board (Topic)
    ├── Payments Board (Topic)
    └── Delivery Board (Topic)

Difference:

Broker	Topic
Kafka server	Category inside the broker
Stores multiple topics	Stores messages of one type

3. Who decides to send a message—the Producer or the Broker?

✅ Producer

Example:

    kafkaTemplate.send("order-topic", orderEvent);

The Producer decides:

Which topic to send to
What message to send
Which key (if any) to use

The Broker simply receives and stores the message.

Flow:

    Producer
    
    ↓
    
    Broker
    
    ↓
    
    Store Message       

The Broker never decides to create or send messages on its own.

4. Can a Consumer read from multiple Topics?

✅ Yes.

A consumer can subscribe to one or many topics.

Example:

    @KafkaListener(
    topics = {
    "order-topic",
    "payment-topic"
    }
    )
    public void consume(String message) {
    
    }

Or using a topic pattern:

    @KafkaListener(topicPattern = ".*-topic")

This listens to every topic ending with -topic.

Example:

    Broker
    
    ├── order-topic
    ├── payment-topic
    ├── inventory-topic
    
              │
              ▼
           Consumer

The same consumer can process messages from all three topics.

5. Why is Kafka generally faster than inserting every event into a traditional database?

Traditional databases do a lot of work for each write:

    Insert
    ↓
    Index Update
    ↓
    Transaction
    ↓
    Locking
    ↓
    Commit

Kafka follows an append-only log model.

        Message1
        ↓
        Message2
        ↓
        Message3
        ↓
        Message4

It simply appends each new message to the end of the log.

Notebook analogy:

Traditional database:

    Find page
    ↓
    Edit existing data
    ↓ 
    Save                                                                                    

Kafka:

    Open next blank page
    ↓
    Write
    ↓
    Done

No searching for existing rows. No updating old records. Just append.

That's why Kafka can handle millions of messages per second.

Overall Flow (Revision)

        Customer
        ↓
        Order Service
        ↓
        Producer
        ↓
        Broker
        ↓
        Topic
        ↓
        Consumer
        ↓
        Inventory Service
One Important Correction

Earlier we used this simplified flow:

    Producer
    ↓
    Broker
    ↓
    Topic
    ↓
    Consumer                                

Internally, Kafka actually works like this:

    Producer
    ↓
    Broker
    ↓
    Topic
    ↓
    Partition
    ↓
    Consumer

The Partition is where messages are physically stored, and it's one of the most important concepts in Kafka. It enables parallel processing, scalability, and ordering guarantees.


