# Online Order Management Using LinkedHashMap and LinkedList

## Files
- `Order.java`: Order class
- `DBConnection.java`: MySQL connection (edit password)
- `OrderDAO.java`: SELECT, INSERT and UPDATE operations
- `Main.java`: menu-driven app using LinkedHashMap and LinkedList
- `orders.sql`: database setup and sample records

## Database setup
Run `orders.sql` in MySQL Workbench. If rerunning the sample INSERTs, remove the existing sample rows or use a fresh database because order IDs are primary keys.

Edit `DBConnection.java` and replace `YOUR_PASSWORD` with your MySQL root password.

Place MySQL Connector/J JAR in this folder. Adjust the JAR name in commands if needed.

```powershell
javac -cp ".;mysql-connector-j-8.4.0.jar" *.java
java -cp ".;mysql-connector-j-8.4.0.jar" Main
```

The program loads orders into `LinkedHashMap<Integer, Order>` in database order and places Pending orders into a `LinkedList<Order>`. Processing the first pending order updates the database to `Processed` and removes it from the pending list using `removeFirst()`.
