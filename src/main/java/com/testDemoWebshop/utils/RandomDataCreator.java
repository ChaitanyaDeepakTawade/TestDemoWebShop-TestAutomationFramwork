package com.testDemoWebshop.utils;
/**
 * This class acts as random data feeder for test scripts
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import com.testDemoWebshop.exceptions.FrameworkException;

public class RandomDataCreator {
	private static final String PASS_List = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
	private static final String NAME_List = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private static final String NUM_LIST = "123456789";
	private static final String CHAR_LIST = "abcdefghijklmnopqrstuvwxyz";

	public static String getString(int length) {
		StringBuffer randStr = new StringBuffer();
		Random randomGenerator = new Random();

		for (int i = 0; i < length; i++) {
			int number = randomGenerator.nextInt(NAME_List.length());
			char ch = NAME_List.charAt(number);
			randStr.append(ch);
		}
		return randStr.toString();
	}

	/**
	 * This method generates random numbers
	 *
	 * @return int
	 */
	public static String getPassword(int length) {
		StringBuffer randStr = new StringBuffer();
		Random randomGenerator = new Random();
		for (int i = 0; i < length; i++) {
			int number = randomGenerator.nextInt(PASS_List.length());
			char ch = PASS_List.charAt(number);
			randStr.append(ch);
		}
		String pass = randStr.toString();
		return "A@" + pass;
	}

	public static String getNumber(int length) {
		StringBuffer randStr = new StringBuffer();
		Random randomGenerator = new Random();
		for (int i = 0; i < length; i++) {
			int number = randomGenerator.nextInt(NUM_LIST.length());
			char ch = NUM_LIST.charAt(number);
			randStr.append(ch);
		}
		return randStr.toString();
	}

	// This method Incre/Decre days from today date and return date
	// depending on positive/negative value of noOfDaysFromToday with specified date
	// format
	public static String getDate(int noOfDaysFromToday, String dateFormat) {
		if (dateFormat.equals("")) {
			dateFormat = "MM/dd/yyyy";
		}
		Date today = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(today);
		cal.add(Calendar.DATE, noOfDaysFromToday);
		// DateFormat format method create a string
		// representation of a date with the defined format.

		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		String date = sdf.format(cal.getTime());
		return date;
	}

	public static String getDate(int noOfDaysFromToday) {
		String dateFormat = "MM/dd/yyyy";
		Date today = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(today);
		cal.add(Calendar.DAY_OF_MONTH, noOfDaysFromToday);
		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		String date = sdf.format(cal.getTime());
		return date;
	}

	public static String getTodaysDate() {
		String dateFormat = "MM/dd/yyyy";
		Date today = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(today);
		cal.add(Calendar.DATE, 0);
		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		String date = sdf.format(cal.getTime());
		return date;
	}

	public static String getDate(String baseDate, int noOfDays){

	    String dateFormat = "MM/dd/yyyy";
	    SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);

	    Date date = null;
		try {
			date = sdf.parse(baseDate);
		} catch (ParseException e) {
			throw new FrameworkException("Date must be in format " + dateFormat + ", but is: " + baseDate, e);
		}   // convert String to Date

	    Calendar cal = Calendar.getInstance();
	    cal.setTime(date);
	    cal.add(Calendar.DAY_OF_MONTH, noOfDays); // add or subtract days
	    String calculatedDate = sdf.format(cal.getTime());
	    return calculatedDate;
	}
	
	// This method returns random mail Id with default name length 6
	public static String getMailId(String domain) {
		String mailId = "";
		Random genrator = new Random();
		for (int i = 0; i < 6; i++) {
			int num = genrator.nextInt(CHAR_LIST.length());
			mailId = mailId + CHAR_LIST.charAt(num);
		}
		mailId = mailId + "@" + "demo.com";
		return mailId;
	}

	public static String getWebSiteURL(int length) {
		return "www." + getString(length) + ".com";
	}

	public static int getNumberBetween(int min, int max) {
		Random rand = new Random();
		int randomNum = rand.nextInt((max - min) + 1) + min;
		return randomNum;
	}

	public static String getDecimalNumber(int length, int decimalDigits) {
		String beforeDecimal = getNumber(length);
		String afterDecimal = getNumber(decimalDigits);
		return beforeDecimal + "." + afterDecimal;
	}

	public static String getDecimalNumber(int from, int to, int decimalDigits) {
		String beforeDecimal = String.valueOf(getNumberBetween(from, to));
		String afterDecimal = getNumber(decimalDigits);
		return beforeDecimal + "." + afterDecimal;
	}

	public static String getWords(int count) {
		int i = 0;
		String data = "";
		while (i < count) {
			int len = getNumberBetween(4, 8);
			data = data.concat(getString(len)).concat(" ");
			i++;
		}
		return data.trim();
	}

	public static String getRandomFirstName() {
		 String[] FIRST_NAMES = {"Eileen","Lawrence","Nataly","Amir","Lola","Gustavo","Veda","Gabriel","Hallie","Erik","Scarlett","Maximilian","Everly","Zechariah","Mckenzie","Bryan","Tessa","Kamdyn","Chelsea","Peter","Anna","Jadiel","Murphy","Royal","Braelynn","Bo","Bexley","Rohan","Haylee","Gary","Elise","Santino","Cara","Alonso","Theodora","Raphael","Elle","Henry","Morgan","Darius","Madilyn","Wesley","Alora","Porter","Karter","Kiaan","Davina","Willie","Julie","Wilson","Lexie","Yousef","Nayeli","Arlo","Kamila","Reuben","Nathalia","Damon","Parker","Eduardo","Emani","Brennan","Alaiya","Harris","Emerson","Uriel","Elisa","Ben","Wynter","Trent","Emersyn","Gunner","Sierra","Braylen","Kamryn","Desmond","Esme","Travis","Daniela","Collin","Malayah","Lorenzo","Celeste","Saint","Livia","Sam","Adelyn","Jesse","Berkley","Remington","Etta","Zayn","Malaya","Tucker","Jenna","Alexander","Jianna","Finnegan","Ari","Oakley","Judith","Theo","Aubriella","Vincenzo","Raelyn","Keegan","Layne","Canaan","Eloise","Harvey","Madeline","Adriel","Demi","Aries","Madison","Cohen","Lucia","Cooper","Legacy","Elliot","Harmoni","Cain","Marceline","Oakley","Cynthia","Drew","Bonnie","Ephraim","Gloria","Marvin","Elena","Zaiden","Ila","Kaiser","Aileen","Ares","Carolina","Finley","Bailee","Chandler","Malaysia","Zahir","Ariel","Brodie","Briana","Andrew","Angelica","Jonas","Esther","Zain","Aleena","Marshall","Lilyana","Felix","Brooklynn","Zayn","Lyric","Tanner","Aileen","Jonathan","Dalary","Quinton","Edith","Graham","Eden","Hector","Gwendolyn","Rio","Madelyn","Kevin","Fatima","Hakeem","Juliet","Colby","Annabelle","Nathanael","Kaylie","Justin","Emberly","Raul","Lennox","Issac","Peyton","Ray","Willa","Gael","Nellie","Crosby","April","Larry","Trinity","Adan","Aaliyah","Malakai","Paityn","Briar","Camila","Layton","Raven","Wilson"};
		 int index = getNumberBetween(0, 199);
		 return FIRST_NAMES[index];
	}

	public static String getRandomLastName() {
		 String[] LAST_NAMES = {"Hess","Booker","Patterson","Watkins","Mathis","Sheppard","Nguyen","Wolfe","Pacheco","Lee","Waters","Nelson","Lynn","McCoy","Jacobs","Garrett","Vu","Allison","Hudson","Ortiz","Mays","Leal","Chandler","Newton","Marsh","Conrad","Browning","David","Calhoun","Duncan","Newton","Clements","David","Buckley","Cobb","Graves","Rodriguez","Ryan","Summers","Bates","Ross","Carey","Moss","Moses","McCall","Richard","Travis","Cameron","Horn","Best","Peck","Cross","Ray","Hudson","Villalobos","Good","Rivas","Bryant","Beck","Lu","Barajas","Orr","Cantrell","Burns","Hines","Bowers","Bullock","Warner","Sheppard","Shaw","Pearson","Zamora","Frank","Montoya","Benson","Velasquez","Gregory","Contreras","Castaneda","Peralta","Webb","Moran","Rangel","Buck","Wyatt","George","Vazquez","Bradshaw","Willis","Dodson","Cortez","Hensley","Weaver","Charles","Martinez","Benjamin","Robbins","Gallegos","Calderon","Truong","Palmer","Michael","Preston","Pham","Strickland","Blanchard","Donaldson","Castro","Francis","Patel","Owens","Leonard","Dunlap","Thompson","Wang","Silva","Kelly","Harrington","Shaw","Tanner","Sampson","Sierra","Calderon","Hanna","Velazquez","Poole","Archer","Rangel","Conley","Diaz","Salas","Lucero","Rush","Ponce","Carson","Goodman","May","Giles","Nash","Singleton","Blackburn","Hawkins","Harding","Hood","Phillips","Shah","Gallegos","Tucker","Shah","Decker","Leon","Bender","Johnston","Bishop","Cortez","Ramsey","Ayala","Ponce","Cooper","Parra","Callahan","Guerra","Rice","Gibson","Hail","McKinney","Dejesus","Rogers","Crawford","Fleming","Estes","Juarez","Monroe","Berry","Beard","Lugo","Munoz","Burnett","Bautista","Weiss","Wall","Ross","Mata","Duran","Fisher","Enriquez","McLean","McGuire","Walls","Richards","Sherman","Cook","Marquez","Terrell","McCullough","Hernandez","Huynh","Cardenas","Horn","Sweeney"};
		 int index = getNumberBetween(0, 199);
		 return LAST_NAMES[index];
	}

	public static String getRandomFirstAndLastName() {
		String firstName = getRandomFirstName();
		String lastName = getRandomLastName();
		return firstName+" "+lastName;
	}

}
