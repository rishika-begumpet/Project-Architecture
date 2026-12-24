import com.stschool.architecture.MainMenu;
import com.stschool.architecture.model.Customer;
import com.stschool.architecture.ui.CustomerUI;
import com.stschool.architecture.ui.OrderUI;
import com.stschool.architecture.ui.ProductUI;
import com.stschool.architecture.util.Csv;

public static void main(String[] args) throws IOException {
    /*
    CustomerUI customerUI = new CustomerUI();
    customerUI.registerform();

    System.out.println("===========================================================");
    ProductUI productUI = new ProductUI();

    productUI.addProduct();

    OrderUI orderUI = new OrderUI();
    orderUI.orderr(); */
   //  MainMenu.mainMenu();

    Csv.readcsvfile();
}
