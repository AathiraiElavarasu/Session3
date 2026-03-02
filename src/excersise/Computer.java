package excersise;

public abstract class Computer {
	protected String processor;
	protected int randomAccessMemory;
	protected int hardDisk;
	protected int graphicCard;
	public Computer(String processor, int randomAccessMemory, int hardDisk,int graphicCard) {
		this.processor= processor;
		this.randomAccessMemory = randomAccessMemory;
		this.hardDisk = hardDisk;
		this.graphicCard = graphicCard;
	}
	public String getProcessor() {
		return processor;
	}
	public void setProcessor(String processor) {
		this.processor = processor;
	}
	public int getRandomAccessMemory() {
		return randomAccessMemory;
	}
	public void setRandomAccessMemory(int randomAccessMemory) {
		this.randomAccessMemory = randomAccessMemory;
	}
	public int getHardDisk() {
		return hardDisk;
	}
	public void setHardDisk(int hardDisk) {
		this.hardDisk = hardDisk;
	}
	public int getGraphicCard() {
		return hardDisk;
	}
	public void setGraphicCard(int graphicCard) {
		this.graphicCard = graphicCard;
	}
	public abstract double calculateComputerPrice();
	public abstract int calculateBenchMark();

}
