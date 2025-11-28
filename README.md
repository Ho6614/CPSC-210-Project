# Shoe Inventory Manager Service

## *Shoe Inventory Manager* is a program designed for *shoe store staffs*.
- Often, customers ask staffs availability of the size and colour they want.
- User can register, delete, modify and check the current status of shoe inventory

- I am interested in data management and organization. So I chose this topic to create a practical inventory management tool that can 
actually be used in a store. In addition, I find it interesting that this service can be expanded to display list, low-stock alerts and category-based searching.

## User Stories
- Users can search shoes by name and enter size, color, and other details to check the quantity.
- Users can add stock by specifying the name, size, and color of a shoe
- Users can decrease the quantity when a sale is made and delete when it is sold out
- Users can search by category
- Users can check the location of a shoe through a search
- As a user, they can save the inventory state of shoes and the categoric classified based on the state to file
- As a user, they can load the saved inventory state and categories from file to resume their previous session

## Instruction for End User

- You can view the panel that displays the Xs that have already been added to the Y by
selecting “View All Shoes (by Aisle)” on the right side.
Shoes (X) are displayed grouped under their Aisle (Y), and selecting an aisle shows all shoes added to that aisle.

- You can generate the first required action related to the user story “adding multiple Xs to a Y” by
clicking “Add Shoe”.
This allows you to enter shoe information and assign the shoe (X) to a category/aisle (Y).

- You can generate the second required action related to the user story “adding multiple Xs to a Y” by
clicking “Filter by Category”.
This displays all categories (Y), and selecting one shows the subset of shoes (Xs) that belong to that category.

- You can locate my visual component by
opening “View All Shoes (by Aisle)”, where a bar graph on the right side shows total stock for each aisle.

- You can save the state of my application by
clicking “Yes” when the program asks
“Save data before exiting?”
This pop-up appears automatically when closing the application.

- You can reload the state of my application by
clicking “Yes” when the program starts and asks
“Do you want to load existing data from saved file?”

## "Phase 4: Task 2" 

Add new ShoesAir Force 1 '07
Fri Nov 28 04:47:05 PST 2025
Category created : Air Force
Fri Nov 28 04:47:05 PST 2025
Add new ShoesJordan 47
Fri Nov 28 04:47:05 PST 2025
Category created : AirMax
Fri Nov 28 04:47:49 PST 2025
Add new ShoesJordan 47

## "Phase 4: Task 3"

If I had more time to work on this project, I would refactor the Inventory class because it currently contains too many responsibilities — shoe management, category management, event handling, and JSON serialization. 
I would introduce a dedicated CategoryManager class and restructure the design so that category-related logic is no longer tightly coupled to Inventory. 
I would also explore using an inheritance relationship between CategoryManager and Category to create a cleaner, more extensible hierarchy.

In addition, several GUI components contain methods that are longer and more complex than necessary. 
With more time, I would refactor these methods into smaller, more focused units to improve readability and make the GUI code more intuitive and maintainable.