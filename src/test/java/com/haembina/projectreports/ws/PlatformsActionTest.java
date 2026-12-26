package com.haembina.projectreports.ws;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.sonar.api.server.ws.Request;
import org.sonar.api.server.ws.Response;

class PlatformsActionTest {

    @Test
    void answersEachPlatformInTheOrderThePageOffersThem() throws IOException {
        ByteArrayOutputStream written = new ByteArrayOutputStream();
        Response.Stream stream = mock(Response.Stream.class);
        when(stream.output()).thenReturn(written);
        Response response = mock(Response.class);
        when(response.stream()).thenReturn(stream);

        new PlatformsAction().handle(mock(Request.class), response);

        verify(stream).setMediaType("application/json");
        assertThat(written.toString(StandardCharsets.UTF_8))
            .isEqualTo("{\"platforms\":[\"auto\",\"github\",\"gitlab\",\"bitbucket\",\"gitea\",\"azure\"]}");
    }
}
