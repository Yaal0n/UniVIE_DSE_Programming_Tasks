
package soap;

import java.math.BigInteger;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java-Klasse für anonymous complex type.</p>
 * 
 * <p>Das folgende Schemafragment gibt den erwarteten Content an, der in dieser Klasse enthalten ist.</p>
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="senderAccountID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="receiverAccountID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="amountMoney" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "senderAccountID",
    "receiverAccountID",
    "amountMoney"
})
@XmlRootElement(name = "transferMoney")
public class TransferMoney {

    @XmlElement(required = true)
    protected BigInteger senderAccountID;
    @XmlElement(required = true)
    protected BigInteger receiverAccountID;
    protected double amountMoney;

    /**
     * Ruft den Wert der senderAccountID-Eigenschaft ab.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSenderAccountID() {
        return senderAccountID;
    }

    /**
     * Legt den Wert der senderAccountID-Eigenschaft fest.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSenderAccountID(BigInteger value) {
        this.senderAccountID = value;
    }

    /**
     * Ruft den Wert der receiverAccountID-Eigenschaft ab.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getReceiverAccountID() {
        return receiverAccountID;
    }

    /**
     * Legt den Wert der receiverAccountID-Eigenschaft fest.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setReceiverAccountID(BigInteger value) {
        this.receiverAccountID = value;
    }

    /**
     * Ruft den Wert der amountMoney-Eigenschaft ab.
     * 
     */
    public double getAmountMoney() {
        return amountMoney;
    }

    /**
     * Legt den Wert der amountMoney-Eigenschaft fest.
     * 
     */
    public void setAmountMoney(double value) {
        this.amountMoney = value;
    }

}
