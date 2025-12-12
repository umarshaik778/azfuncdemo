package com.example;

import com.microsoft.azure.functions.*;
import com.microsoft.azure.functions.annotation.*;
import java.util.Optional;

public class HttpTriggerJava {

    // existing function using custom route
    @FunctionName("HelloRoute")
    public HttpResponseMessage helloRoute(
            @HttpTrigger(name = "req",
                    methods = {HttpMethod.GET, HttpMethod.POST},
                    authLevel = AuthorizationLevel.ANONYMOUS,
                    route = "hello/{name?}") HttpRequestMessage<Optional<String>> request,
            @BindingName("name") String name,
            final ExecutionContext context) {
        return handleRequest(request, name, context);
    }

    // new function that uses default route /api/HttpTriggerJava
    @FunctionName("HttpTriggerJava")
    public HttpResponseMessage defaultRoute(
            @HttpTrigger(name = "req",
                    methods = {HttpMethod.GET, HttpMethod.POST},
                    authLevel = AuthorizationLevel.ANONYMOUS) HttpRequestMessage<Optional<String>> request,
            final ExecutionContext context) {
        return handleRequest(request, null, context);
    }

    // shared handler
    private HttpResponseMessage handleRequest(HttpRequestMessage<Optional<String>> request, String routeName, ExecutionContext context) {
        context.getLogger().info("Processing request");
        String queryName = request.getQueryParameters().get("name");
        String body = request.getBody().orElse(null);
        String finalName = routeName != null ? routeName :
                (queryName != null ? queryName :
                        (body != null ? body : "world"));

        return request.createResponseBuilder(HttpStatus.OK)
                .header("Content-Type", "text/plain")
                .body("Hello, " + finalName)
                .build();
    }

}
