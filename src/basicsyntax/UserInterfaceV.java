package basicsyntax;

import java.util.*;

public class UserInterfaceV {
	int mark;
	String name;
	//UserInterfaceV(){
		//System.out.println("srm");
		
	//}
	UserInterfaceV(String n,int m){
		//System.out.println("srm");
		name = n;
		mark = m;
	}
	
	

	public static void main(String[] args) {
		
		//UserInterfaceV ui = new UserInterfaceV();
		//UserInterfaceV u1= new UserInterfaceV ();
		//ui.name="Aathi";
		//ui.mark=95;
		//u1.name="Hari";
		//u1.mark=100;
		UserInterfaceV u2= new UserInterfaceV ("AathiHari",95);
		System.out.println(u2.name+" "+u2.mark);
	

		//System.out.println(ui.name);
		//System.out.println(ui.mark);
		//System.out.println(u1.name);
		//System.out.println(u1.mark);
		//Scanner sc=new Scanner(System.in);
		//System.out.println("Enter vendor details:");
		//String s=sc.nextLine();
		//VendorUtility vu= new VendorUtility();
		//Vendor v= vu.extractDetails(s);
		//double res=v.calculatePayment();
		//if(res==-1) {
			//System.out.println("Invalid vendor details");
			//return;
		//}
		//System.out.println("--- Vendor Payment Details ---");
		//System.out.println("Vendor Id : "+v.getVendorId());
		//System.out.println("Vendor Name : "+v.getVendorName());
		//System.out.println("Rate per Product : "+v.getRatePerProduct());
		//System.out.println("Products Supplied : "+v.getProductsSupplied());
		//System.out.println("Commission Rate : "+v.getCommissionRate()+"%");
		//System.out.println("Total Payment Due : "+res);
    
}
	}
