package com.haembina.projectreports.ws;

import com.google.gson.Gson;
import com.haembina.projectreports.report.GitProvider;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.sonar.api.server.ws.Request;
import org.sonar.api.server.ws.RequestHandler;
import org.sonar.api.server.ws.Response;

final class PlatformsAction implements RequestHandler {

    static final String PLATFORMS = "platforms";

    private static final Gson GSON = new Gson();

    @Override
    public void handle(Request request, Response response) throws IOException {
        Response.Stream stream = response.stream();
        stream.setMediaType("application/json");
        try (OutputStream output = stream.output()) {
            output.write(GSON.toJson(Map.of(PLATFORMS, GitProvider.flavors())).getBytes(StandardCharsets.UTF_8));
        }
    }
}
