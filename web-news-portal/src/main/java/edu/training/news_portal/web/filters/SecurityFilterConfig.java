package edu.training.news_portal.web.filters;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class SecurityFilterConfig {
    
    public static final Set<String> PUBLIC_COMMANDS;
    
    private SecurityFilterConfig() {}
    
    static {
    	
        Set<String> cmds = new HashSet<>(Arrays.asList(
            "PAGE_MAIN",                    
            "PAGE_REGISTRATION",
            "DO_REGISTRATION",
            "PAGE_AUTH",
            "DO_AUTH",
            "PAGE_NEWS_LIST",
            "PAGE_VIEW_NEWS",
            "PAGE_FORGOT_PASSWORD",
            "DO_FORGOT_PASSWORD",
            "PAGE_RESET_PASSWORD",
            "DO_RESET_PASSWORD"
        ));
        
        PUBLIC_COMMANDS = Collections.unmodifiableSet(cmds);
    }  
}
