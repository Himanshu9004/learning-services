package com.learning.auth.model.constant;

import lombok.Getter;

@Getter
public enum ErrorCodes {
	/*
	 * Authorization custom error messages
	 */
	TOKEN_MISSING_IN_REQ("Authorization token missing in request's header or cookie."),
	UN_AUTHORIZED_ACCESS("Unauthorized Request."),
	INVALID_JWT_TOKEN("Authorization token is Invalid"),
	APP_USER_NOT_FOUND("Application request is not authorized."),
	/*
	 * Appointment's custom error messages
	 */
	APPOINTMENT_NOT_FOUND("No Appointments found for the user."),
	APPOINTMENT_USER_MISMATCH("Appointment doesn't belong to logged in user."),
	/*
	 * UMS panel custom error messages
	 */
	USER_NOT_FOUND("User not found."),
	/*
	 * OTP custom error messages
	 */
	OTP_WRONG_PHONE_NUMBER("Given phone number is invalid."),
	OTP_API_ERROR("SMS API is not working properly."),
	OTP_WRONG_OTP_NUMBER("Incorrect OTP, please try again."),
	OTP_EXPIRED_OR_NOT_SENT("OTP is either expired or not sent"),
	OTP_TOO_MANY_ATTEMPTS("No. of attempts exceeded. Please use resend OTP"),
	OTP_RETRYING_TOO_EARLY("Please wait till OTP is ready to  resend"),
	AC_CATEGORY_DATA_MISSING("AC Category data missing in inspection report."),
	STEERING_SUSPENSION_BRAKE_CATEGORY_MISSING("Steering Suspension Brakes Category data missing in inspection report"),
	ENGINE_TRANSMISSION_CATEGORY_DATA_MISSING("Engine Transmission Category data missing in inspection report"),
	EXTERIOR_TYRES_CATEGORY_DATA_MISSING("Exterior Tyres Category data missing in inspection report"),
	ELECTRICALS_INTERIOR_CATEGORY_DATA_MISSING("Electricals Interior Category data missing in inspection report"),
	INSPECTION_DATA_PARSING_EXCEPTION("Inspection Data Parsing error"),
	INSPECTION_DATA_NOT_FOUND("Inspection data not found"),
	CATEGORY_CLASS_NOT_FOUND("Category class not found"),
	
	JOURNEY_DATA_EXCEPTION("Journey is not available for this appointment."),
	JOURNEY_STREAM_INTERRUPTED("stream interrupted due to unexpected error."),
	JOURNEY_EXCEPTION("Error in creating customer journey."),
	NO_CHECKED_IN_APPOINTMENTS("No checked in appointments found."),

	/** error codes for gupshup */
	GUPSHUP_CONFIG_NOT_FOUND("Gupshup account configuration not found"),
	GUPSHUP_MESSAGE_TEMPLATE_NOT_FOUND("No template found for message"),

	EXTERNAL_API_ERROR("error calling external api"),

	AUTH_TOKEN_EXPIRED("Auth Token Expired"),
	INVALID_AUTH_TOKEN("Invalid Auth Token"),
	INVALID_SOURCE ("Invalid Source"),
	FEEDBACK_OPTION_REQUIRED ("Feedback Option is Required"),
	FEEDBACK_PAGE_REQUIRED ("Feedback Page is Required"),
	NO_KYC_DETAILS_FOUND ("No Kyc document found"),
	TRUECALLER_VERIFICATION_ERROR("Truecaller Verification error");


	private final String errorMessage;
	private final String errorCode;
	
	ErrorCodes(String errorMessage){
		this.errorMessage = errorMessage;
		this.errorCode = this.name();
	}
	
}