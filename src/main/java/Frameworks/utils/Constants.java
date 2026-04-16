package Frameworks.utils;

/*
 * Constants.java
 *
 * URLs stay hardcoded here — they rarely change.
 * Credentials and browser settings are read from config.properties
 * so you can change them without touching Java code.
 */
public class Constants {

    public static final String BASE_URL = ConfigReader.get("base.url");
    public static final String BROWSER = ConfigReader.get("browser");
    public static final boolean HEADLESS = Boolean.parseBoolean(ConfigReader.get("headless"));
    public static final int WAIT_SECONDS = Integer.parseInt(ConfigReader.get("explicit.wait"));
    public static final String VALID_SEARCH = ConfigReader.get("valid.search");
    public static final String BRAND_SEARCH = ConfigReader.get("brand.search");
    public static final String INSENSITIVE_SEARCH = ConfigReader.get("insensitive.search");
    public static final String INSENSITIVE_SEARCH2 = ConfigReader.get("insensitive.search2");
    public static final String EXTRA_SPACES = ConfigReader.get("extra-spaces");
    public static final String NO_SPACES = ConfigReader.get("no-spaces");
    public static final String MOBILE_RANGE = ConfigReader.get("price.range");
    public static final String DUPLICATE_INPUT = ConfigReader.get("duplicate-input");
    public static final String EMPTY_INPUT = ConfigReader.get("empty-search");
    public static final String ONLY_SPACES = ConfigReader.get("only-spaces");
    public static final String SPECIAL_CHARACTERS = ConfigReader.get("special-characters");
    public static final String URL_SEARCH = ConfigReader.get("url-search");
    public static final String CHARACTER_LIMIT = ConfigReader.get("character-limit");
    public static final String HTML_TAG = ConfigReader.get("html-tag");

}
