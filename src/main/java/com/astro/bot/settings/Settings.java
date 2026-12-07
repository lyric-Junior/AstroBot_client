package com.astro.bot.settings;

import org.springframework.stereotype.Component;
import io.github.cdimascio.dotenv.*;

@Component
public class Settings {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    //Bootstrap information
    public static String META_VERIFY_TOKEN = dotenv.get("META_VERIFY_TOKEN");

}
