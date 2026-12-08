# Collection usage table (D4)

Owner: Sultan. Khalid fills his 2 rows (the `TODO(Khalid)` cells) himself, on his branch.
Sultan writes the rest and checks the whole table.

| Collection | Class and field | What it stores | Why this collection | Main operations |
| --- | --- | --- | --- | --- |
| `Map<String, Product>` (`HashMap`) | `ProductCatalog.products` | Products by product id | <!-- TODO(Sultan) --> | put, get, containsKey, remove, values |
| `Set<String>` (`HashSet`) | `CategoryRegistry.categoryIds` | Registered category ids | <!-- TODO(Sultan) --> | add, contains |
| `List<OrderItem>` (`ArrayList`) | `Order.items` | The lines of one order, in order added | We chose ArrayList because the number of items in an order can change. It keeps items in the order they were added and makes it easy to add, remove, and go through them. | add, remove, loop |
| `Map<String, Order>` (`HashMap`) | `OrderRepository.orders` | Orders by order id | Since every order has a unique ID, we used a HashMap to store orders by their IDs. This makes finding an order and checking for duplicates easier without having to search through every order. | put, get, containsKey, values |

## Why not another collection?

The brief (the course's Project Description PDF) asks for 2 short answers explaining why we
picked one collection instead of another. Answer the 2 questions below in 2–3 sentences each.

1. **Why a `Map` and not a `List` for the product catalog?**
   <!-- TODO(Sultan): finding by id, duplicates, speed. -->

2. **Why a `Set` and not a `List` for category ids?**
   <!-- TODO(Sultan): no duplicates allowed, fast contains. -->
