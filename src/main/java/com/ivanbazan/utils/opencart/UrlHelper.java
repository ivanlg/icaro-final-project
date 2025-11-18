package com.ivanbazan.utils.opencart;

import java.net.URISyntaxException;

import org.apache.http.client.utils.URIBuilder;

public class UrlHelper {
    public static String getURL(String baseURL, String route) throws URISyntaxException {
        URIBuilder url = new URIBuilder(baseURL)
                .setPath("index.php")
                .addParameter("route", route);
        return url.toString();
    }
}
