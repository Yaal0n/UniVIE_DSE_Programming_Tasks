
package soap;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the dse.univie.ac.at package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _TransferMoneyResponse_QNAME = new QName("dse.univie.ac.at", "transferMoneyResponse");
    private static final QName _AuditBankCapitalResponse_QNAME = new QName("dse.univie.ac.at", "auditBankCapitalResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: dse.univie.ac.at
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link TransferMoney }
     * 
     * @return
     *     the new instance of {@link TransferMoney }
     */
    public TransferMoney createTransferMoney() {
        return new TransferMoney();
    }

    /**
     * Create an instance of {@link DisplayOverviewRequest }
     * 
     * @return
     *     the new instance of {@link DisplayOverviewRequest }
     */
    public DisplayOverviewRequest createDisplayOverviewRequest() {
        return new DisplayOverviewRequest();
    }

    /**
     * Create an instance of {@link DisplayOverviewResponse }
     * 
     * @return
     *     the new instance of {@link DisplayOverviewResponse }
     */
    public DisplayOverviewResponse createDisplayOverviewResponse() {
        return new DisplayOverviewResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "dse.univie.ac.at", name = "transferMoneyResponse")
    public JAXBElement<Boolean> createTransferMoneyResponse(Boolean value) {
        return new JAXBElement<>(_TransferMoneyResponse_QNAME, Boolean.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "dse.univie.ac.at", name = "auditBankCapitalResponse")
    public JAXBElement<Boolean> createAuditBankCapitalResponse(Boolean value) {
        return new JAXBElement<>(_AuditBankCapitalResponse_QNAME, Boolean.class, null, value);
    }

}
