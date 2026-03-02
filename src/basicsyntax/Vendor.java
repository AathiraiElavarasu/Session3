package basicsyntax;

public class Vendor {
	private String vendorId;
	private String vendorName;
	private double ratePerProduct;
	private int productsSupplied;
	private double commissionRate;
	
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public double getRatePerProduct() {
		return ratePerProduct;
	}
	public void setRatePerProduct(double ratePerProduct) {
		this.ratePerProduct = ratePerProduct;
	}
	public int getProductsSupplied() {
		return productsSupplied;
	}
	public void setProductsSupplied(int productsSupplied) {
		this.productsSupplied = productsSupplied;
	}
	public double getCommissionRate() {
		return commissionRate;
	}
	public void setCommissionRate(double commissionRate) {
		this.commissionRate = commissionRate;
	}
	
	public Vendor(String vendorId, String vendorName, double ratePerProduct, int productsSupplied,
			double commissionRate) {
		this.vendorId = vendorId;
		this.vendorName = vendorName;
		this.ratePerProduct = ratePerProduct;
		this.productsSupplied = productsSupplied;
		this.commissionRate = commissionRate;
	}
	
	public double calculatePayment() {
		double totalPayment = -1;
		if(ratePerProduct>0 && productsSupplied>0 && (commissionRate >=0 && commissionRate<=20)) {
			totalPayment = ratePerProduct * productsSupplied;
			totalPayment = totalPayment+(totalPayment*commissionRate/100);
		}
		return totalPayment;
		
	}

}
