package ci553.happyshop.catalogue;

import java.util.ArrayList;
import java.util.Collections;

public class Trolley {

    private ArrayList<Product> products = new ArrayList<>();

    /**
     * Adds a product to the trolley.
     * If the product is already within the list, it will increase the quantity.
     * Once a new product is added, the list of products is sorted in to numerical order of IDs
     *
     * TODO — Improve trolley organisation:
     * Approach 3 (more advanced):
     * Create a subclass such as OrganizedTrolley that overrides addProduct().
     * Then in CustomerModel:
     *     private Trolley trolley = new OrganizedTrolley();
     * This allows the trolley behaviour to be changed without modifying
     * the existing Trolley class.
     *
     * Approach 4 (advanced design using a design pattern – Factory Pattern)
     * (covered later in the "Design Patterns" topic).
     *
     * Instead of directly creating the trolley in CustomerModel:
     *   private Trolley trolley = new Trolley();
     * create a method such as:
     *   Trolley createTrolley(), which returns a Trolley.
     * Then create a subclass such as OrganizedCustomerModel that overrides
     * createTrolley() to return an OrganizedTrolley.
     *
     * The system can decide which model to use (CustomerModel or OrganizedCustomerModel)
     * in CustomerClient, Main, or other appropriate places in the application.
     * Either model can be used independently, or both can coexist,
     * allowing different trolley behaviours at the same time.
     *
     * code examples:
     * public CustomerModel(...) { trolley = createTrolley(); ...}
     *
     * protected Trolley createTrolley() { return new Trolley(); }
     *
     * class OrganizedCustomerModel extends CustomerModel {
     *     @Override
     *     protected Trolley createTrolley() {
     *         return new OrganizedTrolley();
     *     }
     * }
     *
     * public void addProduct(Product product) {
     *         products.add(product); // product is appended to the end of the trolley
     *     }
     */

    /*
    * Method to append new products to trolley
    * If the product is already in the list, the order quantity is increased
    * Trolley list is sorted after appending data
    * */

    public void addProductOrganised(Product product) {
        for(Product p: products) {
            if(p.getProductId().equals(product.getProductId())) {
                p.setOrderedQuantity(p.getOrderedQuantity() + product.getOrderedQuantity());
                return;
            }
        }
        Product copy = new Product(product.getProductId(),
                product.getProductDescription(),
                product.getUnitPrice());
        addProduct(copy); // product is appended to the end of the trolley

        //Call the sort function
        Collections.sort(products);
    }
    /*
    * Method to append product to the trolley, called from organised method*/
    public void addProduct(Product product) {
        products.add(product); // Product is appended to the end of the trolley
    }

    /*
    Method to remove product with matched product ID
    Utilised when:
    - No stock for the product that is within the trolley
     */
    public void removeProduct(Product product) {
        for(Product p: products) {
            if(p.getProductId().equals(product.getProductId())) {
                products.remove(p);
                return;
            }
        }
    }

    /*
    Method to reduce the ordered quantity of matched product ID
    Utilised when:
    - Insufficient stock for the requested product
     */
    public void removeInsufficientQuantity(Product product) {
        for(Product p: products) {
            if(p.getProductId().equals(product.getProductId())) {
                p.setOrderedQuantity(product.getStockQuantity());
                return;
            }
        }
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    //Wipes the trolley by wiping the ArrayList
    public void clear() {
        products.clear();
    }
}
