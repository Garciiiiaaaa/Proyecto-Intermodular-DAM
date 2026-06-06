package es.elpajaroverde.dtos.response;

public class ChekoutResponseDTO {
	String checkoutUrl;    
	String sessionId;
	

	public ChekoutResponseDTO() {
		super();
	}

	public ChekoutResponseDTO(String checkoutUrl, String sessionId) {
		super();
		this.checkoutUrl = checkoutUrl;
		this.sessionId = sessionId;
	}

	public String getCheckoutUrl() {
		return checkoutUrl;
	}

	public void setCheckoutUrl(String checkoutUrl) {
		this.checkoutUrl = checkoutUrl;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

}
