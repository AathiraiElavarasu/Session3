package excersise;

public class Desktop extends Computer {
	private double monitorSize;
	private int powerSupplyUnit;
	public Desktop(String processor, int randomAccessMemory, int hardDisk, int graphicCard, double monitorSize, int powerSupplyUnit) {
		super(processor, randomAccessMemory, hardDisk,graphicCard);
		this.monitorSize = monitorSize;
		this.powerSupplyUnit = powerSupplyUnit;
	}
	public double monitorSize() {
		return monitorSize;
		}
	public void monitorSize(double monitorSize) {
		this.monitorSize = monitorSize;
	}
	public int powerSupplyUnit() {
		return powerSupplyUnit;
	}
	public void powerSupplyUnit(int powerSupplyUnit) {
		this.powerSupplyUnit = powerSupplyUnit;
	}
	public double calculateComputerPrice() {
		
	}

}
