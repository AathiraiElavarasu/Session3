package basicsyntax;

public class VendorUtility {
	public Vendor extractDetails(String vendorDetails) {
		String [] sar = vendorDetails.split(",");
		String vendorId= sar[0];
		String vendorName = sar[1];
		 double ratePerProduct = Double.parseDouble(sar[2]);
		 int productsSupplied= Integer.parseInt(sar[3]);
		 double commissionRate = Double.parseDouble(sar[4]);
		 Vendor v = new Vendor(vendorId, vendorName, ratePerProduct, productsSupplied, commissionRate);
		 return v;
	}

}
