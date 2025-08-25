package urls;

import java.util.HashMap;
import java.util.Map;

public class urls {
	private static final Map<String, String> urls = new HashMap<>();
    static {
        urls.put("prod", "https://www.facebook.com/");
        urls.put("uat", "https://uat.facebook.com/");
        urls.put("stage", "https://stage.facebook.com/");
    }

    public static String getUrl(String env) {
        return urls.getOrDefault(env.toLowerCase(), urls.get("prod"));
    }

}
