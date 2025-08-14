package com.test1;

public class RfmiCertValidation {
	private long certValidationResponseCode;
	private String certValidationResponseName;
	private String certValidationResponseDesc;
	private String remarks;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RfmiCertValidation() {

	}

	public RfmiCertValidation(long certValidationResponseCode, String certValidationResponseName,
			String certValidationResponseDesc, String remarks, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.certValidationResponseCode = certValidationResponseCode;
		this.certValidationResponseName = certValidationResponseName;
		this.certValidationResponseDesc = certValidationResponseDesc;
		this.remarks = remarks;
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

	public String getCertValidationResponseName() {
		return certValidationResponseName;
	}

	public void setCertValidationResponseName(String certValidationResponseName) {
		this.certValidationResponseName = certValidationResponseName;
	}

	public String getCertValidationResponseDesc() {
		return certValidationResponseDesc;
	}

	public void setCertValidationResponseDesc(String certValidationResponseDesc) {
		this.certValidationResponseDesc = certValidationResponseDesc;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
