CMP408 Project
A campus bookstore needs a Java application to manage products and track inventory. Employees must be able to add products, retrieve product information, list products, restock inventory, record purchases, and delete products.

You are provided with ProductDao and ProductService interfaces. Implement these contracts using the layered design practiced in class.




1. Demontrated features

Create new products.

Reject duplicate SKUs.

Retrieve products by SKU.

List all available products.

Restock existing products.

Purchase products and update inventory.

Reject purchases when inventory is insufficient.

Delete existing products.

Handle attempts to retrieve or delete nonexistent products.

Save and retrieve product data using CSV persistence.

3. Extra credit

Custom exception handling and translation 2%: Create datastore, DAO, and service exception types. Demonstrate a datastore failure that the DAO translates into a DAO exception, which the service translates into a service exception. Preserve the original exceptions as causes. Have the controller catch service exceptions and return understandable messages. You may use a bounded datastore to simulate a storage-capacity failure. 

Alternative DAO implementation 4%: Implement a file-backed DAO using the same ProductDao interface. Instead of using an in memory data source, you will need to read and write to a local txt file in your java project. Demonstrate that you can switch implementations through constructor injection without changing the service or controller logic.

Unit testing 2%: Write JUnit/Mockito tests for the service using an injected mock DAO. Test successful operations, rejected operations, and—if implemented—exception translation. Verify that rejected purchases do not call save().

Create a validator 2%: That checks the CreateProductRequest before the controller calls the service. If validation fails return a string explaining the incorrect request.