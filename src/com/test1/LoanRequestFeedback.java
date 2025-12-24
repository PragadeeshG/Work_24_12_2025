package com.test1;

public class LoanRequestFeedback {
	private long feedbackId;
	private String loanApplicationId;
	private String customerId;
	private String feedbackCategory;
	private long ratingScore;
	private String feedbackComments;
	private String channelUsed;
	private String responseTimeRating;
	private String supportAgentName;
	private String submittedString;
	private String acknowledgeBy;
	private String acknowledgeString;
	private String resolutionStatus;
	private String status;

	public LoanRequestFeedback() {

	}

	public LoanRequestFeedback(long feedbackId, String loanApplicationId, String customerId, String feedbackCategory,
			long ratingScore, String feedbackComments, String channelUsed, String responseTimeRating,
			String supportAgentName, String submittedString, String acknowledgeBy, String acknowledgeString,
			String resolutionStatus, String status) {
		super();
		this.feedbackId = feedbackId;
		this.loanApplicationId = loanApplicationId;
		this.customerId = customerId;
		this.feedbackCategory = feedbackCategory;
		this.ratingScore = ratingScore;
		this.feedbackComments = feedbackComments;
		this.channelUsed = channelUsed;
		this.responseTimeRating = responseTimeRating;
		this.supportAgentName = supportAgentName;
		this.submittedString = submittedString;
		this.acknowledgeBy = acknowledgeBy;
		this.acknowledgeString = acknowledgeString;
		this.resolutionStatus = resolutionStatus;
		this.status = status;
	}

	public long getFeedbackId() {
		return feedbackId;
	}

	public void setFeedbackId(long feedbackId) {
		this.feedbackId = feedbackId;
	}

	public String getLoanApplicationId() {
		return loanApplicationId;
	}

	public void setLoanApplicationId(String loanApplicationId) {
		this.loanApplicationId = loanApplicationId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getFeedbackCategory() {
		return feedbackCategory;
	}

	public void setFeedbackCategory(String feedbackCategory) {
		this.feedbackCategory = feedbackCategory;
	}

	public long getRatingScore() {
		return ratingScore;
	}

	public void setRatingScore(long ratingScore) {
		this.ratingScore = ratingScore;
	}

	public String getFeedbackComments() {
		return feedbackComments;
	}

	public void setFeedbackComments(String feedbackComments) {
		this.feedbackComments = feedbackComments;
	}

	public String getChannelUsed() {
		return channelUsed;
	}

	public void setChannelUsed(String channelUsed) {
		this.channelUsed = channelUsed;
	}

	public String getResponseTimeRating() {
		return responseTimeRating;
	}

	public void setResponseTimeRating(String responseTimeRating) {
		this.responseTimeRating = responseTimeRating;
	}

	public String getSupportAgentName() {
		return supportAgentName;
	}

	public void setSupportAgentName(String supportAgentName) {
		this.supportAgentName = supportAgentName;
	}

	public String getSubmittedString() {
		return submittedString;
	}

	public void setSubmittedString(String submittedString) {
		this.submittedString = submittedString;
	}

	public String getAcknowledgeBy() {
		return acknowledgeBy;
	}

	public void setAcknowledgeBy(String acknowledgeBy) {
		this.acknowledgeBy = acknowledgeBy;
	}

	public String getAcknowledgeString() {
		return acknowledgeString;
	}

	public void setAcknowledgeString(String acknowledgeString) {
		this.acknowledgeString = acknowledgeString;
	}

	public String getResolutionStatus() {
		return resolutionStatus;
	}

	public void setResolutionStatus(String resolutionStatus) {
		this.resolutionStatus = resolutionStatus;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
