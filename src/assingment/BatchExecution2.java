package assingment;

public class BatchExecution2 extends BatchExecutionMultipleCases {
public static void main(String[] args) throws InterruptedException {
	System.out.println("Execute");
	BatchExecutionMultipleCases.addVirtualGiftCard();
	BatchExecutionMultipleCases.footerLinks();
	BatchExecutionMultipleCases.removeHighestPricedProduct();
}
}
