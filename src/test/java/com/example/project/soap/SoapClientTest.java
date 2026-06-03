package com.example.project.soap;

.example.project.soap;

import com.example.project.soap.SoapClient;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @Mock
    private MessageFactory messageFactory;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        ReflectionTestUtils.setField(soapClient, "SOAP_URL", "http://192.168.0.100:90/iclock/WebAPIService.asmx");
        ReflectionTestUtils.setField(soapClient, "SOAP_ACTION", "http://tempuri.org/GetTransactionsLog");
        ReflectionTestUtils.setField(soapClient, "USERNAME", "dummy");
        ReflectionTestUtils.setField(soapClient, "PASSWORD", "Dummy@123");
        ReflectionTestUtils.setField(soapClient, "SERIAL_NUMBER", "JJA1251900136");
    }

    @Test
    public void testCallSoapValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.createMessage()).thenReturn(SOAPMessage.class);
        when(soapConnection.call(any(), anyString())).thenReturn(SOAPMessage.class);

        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        verify(soapConnection).call(any(), anyString());
        assertEquals(SOAPMessage.class, response.getClass());
    }

    @Test
    public void testCallSoapNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage message = soapClient.buildRequest(fromDate, toDate);

        SOAPBody body = message.getSOAPPart().getEnvelope().getBody();
        SOAPElement method = body.getChildElements().next();
        assertEquals("GetTransactionsLog", method.getLocalName());
        assertEquals("tem", method.getNamespaceURI());
        assertEquals(fromDate + " 00:00:00", method.getChildElements().next().getTextContent());
        assertEquals(toDate + " 23:59:59", method.getChildElements().next().getTextContent());
        assertEquals(soapClient.SERIAL_NUMBER, method.getChildElements().next().getTextContent());
        assertEquals(soapClient.USERNAME, method.getChildElements().next().getTextContent());
        assertEquals(soapClient.PASSWORD, method.getChildElements().next().getTextContent());
        assertEquals("", method.getChildElements().next().getTextContent());
    }

    @Test
    public void testBuildRequestNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequestNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }
}