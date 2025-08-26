package data;

import com.github.javafaker.Faker;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class DataTest {
    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru/";

    private static final Date endDate = java.sql.Date.valueOf(LocalDate.now().plusDays(6));
    private static final Date startDate = java.sql.Date.valueOf(LocalDate.now().plusDays(1));
    private static final SimpleDateFormat formatter = new SimpleDateFormat("yyyy.MM.dd");

    static Faker user = new Faker();
    public static final String LOGIN1 = user.name().lastName() + System.currentTimeMillis();
    public static final String LOGIN2 = user.name().lastName() + System.currentTimeMillis();
    public static final String PASSWORD = user.regexify("[0-9]{4}");
    public static final String FIRST_NAME = user.name().firstName();
    public static final String INVALID_ID = "00" + user.regexify("[0-9]{5}") + "0";
    public static final String LAST_NAME = user.name().lastName();
    public static final String ADDRESS = user.address().fullAddress();
    public static final String METRO_STATION = user.regexify("[1-9]{1}");
    public static final String PHONE = "89" + user.regexify("[0-9]{9}");
    public static final int RENT_TIME = Integer.parseInt(user.regexify("[0-6]{1}"));
    public static final String DELIVERY_TIME = formatter.format(user.date().between(startDate, endDate));
    public static final String COMMENT = user.animal().name();
    public static final String COLOR_BLACK = "BLACK";
    public static final String COLOR_GREY = "GREY";


}
