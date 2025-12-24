package com.test1;

public class LoanRequestFAQs {
	private long faqId;
	private String loanProductType;
	private String questionText;
	private String answerText;
	private String applicableCustomerSegment;
	private String interestRateInfo;
	private String processingTimeInfo;
	private String eligibilityCriteria;
	private String requiredDocuments;
	private String lastReviewedBy;
	private String lastReviewedString;
	private String createdBy;
	private String createdString;

	public LoanRequestFAQs() {

	}

	public LoanRequestFAQs(long faqId, String loanProductType, String questionText, String answerText,
			String applicableCustomerSegment, String interestRateInfo, String processingTimeInfo,
			String eligibilityCriteria, String requiredDocuments, String lastReviewedBy, String lastReviewedString,
			String createdBy, String createdString) {
		super();
		this.faqId = faqId;
		this.loanProductType = loanProductType;
		this.questionText = questionText;
		this.answerText = answerText;
		this.applicableCustomerSegment = applicableCustomerSegment;
		this.interestRateInfo = interestRateInfo;
		this.processingTimeInfo = processingTimeInfo;
		this.eligibilityCriteria = eligibilityCriteria;
		this.requiredDocuments = requiredDocuments;
		this.lastReviewedBy = lastReviewedBy;
		this.lastReviewedString = lastReviewedString;
		this.createdBy = createdBy;
		this.createdString = createdString;
	}

	public long getFaqId() {
		return faqId;
	}

	public void setFaqId(long faqId) {
		this.faqId = faqId;
	}

	public String getLoanProductType() {
		return loanProductType;
	}

	public void setLoanProductType(String loanProductType) {
		this.loanProductType = loanProductType;
	}

	public String getQuestionText() {
		return questionText;
	}

	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}

	public String getAnswerText() {
		return answerText;
	}

	public void setAnswerText(String answerText) {
		this.answerText = answerText;
	}

	public String getApplicableCustomerSegment() {
		return applicableCustomerSegment;
	}

	public void setApplicableCustomerSegment(String applicableCustomerSegment) {
		this.applicableCustomerSegment = applicableCustomerSegment;
	}

	public String getInterestRateInfo() {
		return interestRateInfo;
	}

	public void setInterestRateInfo(String interestRateInfo) {
		this.interestRateInfo = interestRateInfo;
	}

	public String getProcessingTimeInfo() {
		return processingTimeInfo;
	}

	public void setProcessingTimeInfo(String processingTimeInfo) {
		this.processingTimeInfo = processingTimeInfo;
	}

	public String getEligibilityCriteria() {
		return eligibilityCriteria;
	}

	public void setEligibilityCriteria(String eligibilityCriteria) {
		this.eligibilityCriteria = eligibilityCriteria;
	}

	public String getRequiredDocuments() {
		return requiredDocuments;
	}

	public void setRequiredDocuments(String requiredDocuments) {
		this.requiredDocuments = requiredDocuments;
	}

	public String getLastReviewedBy() {
		return lastReviewedBy;
	}

	public void setLastReviewedBy(String lastReviewedBy) {
		this.lastReviewedBy = lastReviewedBy;
	}

	public String getLastReviewedString() {
		return lastReviewedString;
	}

	public void setLastReviewedString(String lastReviewedString) {
		this.lastReviewedString = lastReviewedString;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedString() {
		return createdString;
	}

	public void setCreatedString(String createdString) {
		this.createdString = createdString;
	}

}
