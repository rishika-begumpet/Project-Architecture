import com.stschool.architecture.model.Customer;
import com.stschool.architecture.ui.CustomerUI;
import com.stschool.architecture.ui.ProductUI;

public static void main(String[] args) {
    CustomerUI customerUI = new CustomerUI();
    customerUI.registerform();

   System.out.println("===========================================================");
    ProductUI productUI = new ProductUI();
    productUI.addProduct();

}