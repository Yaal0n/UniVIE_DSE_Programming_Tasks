package soap;



public class SOAPClient {

	public static void main(String[] args) {
		SOAPBankService_Service service = new SOAPBankService_Service();
		SOAPBankService implementation = service.getSOAPBankService();
		System.out.println(service.getServiceName());
		implementation.displayAuditOverview();
//		var loadedPTs = implementation.loadPTs(List.of(BigInteger.ZERO));
		
	}

}
