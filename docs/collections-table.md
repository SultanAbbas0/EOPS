# Collection usage table (D4)

Owner: Sultan. Khalid fills his 2 rows (the `TODO(Khalid)` cells) himself, on his branch.
Sultan writes the rest and checks the whole table.

| Collection | Class and field | What it stores | Why this collection | Main operations |
| --- | --- | --- | --- | --- |
| `Map<String, Product>` (`HashMap`) | `ProductCatalog.products` | Products by product id | Every product has a unique id and is always looked up by it, so we used a HashMap with the product id as the key. This finds a product directly instead of searching through all of them, and containsKey lets us reject a duplicate id before put would overwrite the old product. | put, get, containsKey, remove, values |
| `Set<String>` (`HashSet`) | `CategoryRegistry.categoryIds` | Registered category ids | We only need to know which category ids exist, and the same id must never be registered twice, so we used a HashSet. A set refuses duplicates by itself (add returns false when the id is already there), and contains checks quickly whether a category exists. | add, contains |
| `List<OrderItem>` (`ArrayList`) | `Order.items` | The lines of one order, in order added | We chose ArrayList because the number of items in an order can change. It keeps items in the order they were added and makes it easy to add, remove, and go through them. | add, remove, loop |
| `Map<String, Order>` (`HashMap`) | `OrderRepository.orders` | Orders by order id | Since every order has a unique ID, we used a HashMap to store orders by their IDs. This makes finding an order and checking for duplicates easier without having to search through every order. | put, get, containsKey, values |

## Why not another collection?

The brief (the course's Project Description PDF) asks for 2 short answers explaining why we
picked one collection instead of another. Answer the 2 questions below in 2–3 sentences each.

1. **Why a `Map` and not a `List` for the product catalog?**
   With a `List`, finding a product by its id would mean looping through every product until
   the ids match, which gets slower as the catalog grows, and nothing would stop two products
   with the same id from being added. A `Map` uses the id as the key, so `get` finds the product
   directly and `containsKey` tells us at once whether the id is already taken. Since the
   catalog is almost always used to look up products by id, a `Map` fits that job better.

2. **Why a `Set` and not a `List` for category ids?**
   A `List` allows the same value more than once, so we would have to call `contains` before
   every `add` ourselves, and `contains` on a list checks every element one by one. A `HashSet`
   rejects duplicates by itself and its `contains` check is fast no matter how many categories
   there are. We never need the category ids in a particular order or by position, so a `Set`
   gives up nothing a `List` would offer.
