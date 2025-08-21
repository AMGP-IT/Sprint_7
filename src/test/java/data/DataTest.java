package data;

import com.github.javafaker.Faker;

public class DataTest {
    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru/";

    static Faker user = new Faker();
    public static final String LOGIN = user.name().lastName() + System.currentTimeMillis();
    public static final String PASSWORD = user.regexify("[0-9]{4}");
    public static final String FIRSTNAME = user.name().firstName();
    public static final String INVALID_ID = "00" + user.regexify("[0-9]{6}");

}
