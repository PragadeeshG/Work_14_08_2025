package com.test1;

public class RfmiCertValidationMechanisms {
	private long certValidationResponseCode;
	private String rootCertSerial;
	private String interCertSerial;
	private String sslCheck;
	private String cnName;
	private String validity;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RfmiCertValidationMechanisms() {

	}

	public RfmiCertValidationMechanisms(long certValidationResponseCode, String rootCertSerial, String interCertSerial,
			String sslCheck, String cnName, String validity, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.certValidationResponseCode = certValidationResponseCode;
		this.rootCertSerial = rootCertSerial;
		this.interCertSerial = interCertSerial;
		this.sslCheck = sslCheck;
		this.cnName = cnName;
		this.validity = validity;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getCertValidationResponseCode() {
		return certValidationResponseCode;
	}

	public void setCertValidationResponseCode(long certValidationResponseCode) {
		this.certValidationResponseCode = certValidationResponseCode;
	}

	public String getRootCertSerial() {
		return rootCertSerial;
	}

	public void setRootCertSerial(String rootCertSerial) {
		this.rootCertSerial = rootCertSerial;
	}

	public String getInterCertSerial() {
		return interCertSerial;
	}

	public void setInterCertSerial(String interCertSerial) {
		this.interCertSerial = interCertSerial;
	}

	public String getSslCheck() {
		return sslCheck;
	}

	public void setSslCheck(String sslCheck) {
		this.sslCheck = sslCheck;
	}

	public String getCnName() {
		return cnName;
	}

	public void setCnName(String cnName) {
		this.cnName = cnName;
	}

	public String getValidity() {
		return validity;
	}

	public void setValidity(String validity) {
		this.validity = validity;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
