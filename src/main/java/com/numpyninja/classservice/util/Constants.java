package com.numpyninja.classservice.util;


public final class Constants {

	//Used for first names where names can contain alphabets only
	public static final String REGEX_MIN_2_ALPHABET = "^[a-zA-Z][a-zA-Z ]+$"  ;
	public static final String MSG_ALPHABET_ONLY_MIN_2 = "must contain two or more alphabets only";
    public static final String REGEX_ALPHABET_HYPHEN = "^[a-zA-Z-]+$" ;
    public static final String MSG_ALPHABET_HYPHEN = "Must contain only letters and sometimes hyphens" ;
	
	//Used for String like middle name initials, lastnames- which are alphabets and can be single character or more
	public static final String REGEX_MIN_1_ALPHABET = "^[a-zA-Z]+$";
	public static final String MSG_ALPHABET_ONLY_MIN_1 = "must contain one or more alphabets only";
	
	//Used for strings where String must begin with Alphabet and should have at-least 2 characters
	public static final String REGEX_MIN_2_ALPHA_NUMERIC = "^[a-zA-Z][a-zA-Z0-9 -_]+$";
	public static final String MSG_ALPHANUMERIC_ONLY_MIN_2 = "must begin with alphabet and can contain only alphanumeric characters";
	
	//Used to check if linked in url is in correct format
	public static final String REGEX_LINKEDIN_URL= ".*www.linkedin.com.*";
	public static final String MSG_INVALID_LINKEDIN_URL = "must contain www.linkedin.com";
	
	//Can be used for matching string values for Description  
	public static final String REGEX_DESC_ALPHA_NUMERIC_SPCL ="^[a-zA-Z0-9]+([a-zA-Z0-9 ]*[,_ .><?;:!#_\\-'\"%]?)+$";
	public static final String MSG_DESC_ALPHA_NUMERIC_SPCL = "must begin with alphabet and cannot contain characters like (,),@,&,$,* etc.";

	//Used to check if user email is in valid format
	public static final String REGEX_EMAIL_ID  = "^[a-zA-Z0-9][a-zA-Z0-9.]+@gmail\\.com$";
	public static final String MSG_INVALID_EMAIL_ID = "must contain only alphanumeric characters and period(.) followed by @gmail.com";
	
	//Used to check if user password is in valid format
	public static final String REGEX_PASSWORD  = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?!.* )(?=.*[$@$!%*?&]).{8,32}$";
	public static final String MSG_INVALID_PASSWORD = "must contain atleast 8 to max 32 characters, a capital letter, a small letter,"
			+ " a special character, a number and no space";

	public static final String REGEX_DESCRIPTION_ALPHA_NUMERIC_SPCL ="^([\\s]*$)|([a-zA-Z][a-zA-Z0-9 :.,_-]+$)";
	public static final String MSG_DESCRIPTION_ALPHA_NUMERIC_SPCL = "must begin with letter and can only have letters, numbers, comma, hyphen, colon, period, underscore and space";


	//To check if the phone number is in valid format
	public static final String REGEX_PHONE_NUMBER = "^\\+\\d{1,2} \\d{10}$";
	public static final String MSG_INVALID_PHONE_NUMBER = "must be in this format (CountryCode)(PhoneNo) +91 1234567890";

	public static final String REGEX_ALPHANUMERIC_HYPHEN = "^[a-zA-Z][a-zA-Z0-9-]+$" ;
	public static final String MSG_ALPHANUMERIC_HYPHEN = "Please provide a valid name and must begin with letter and can have letters,numbers and sometimes hyphens";

}

