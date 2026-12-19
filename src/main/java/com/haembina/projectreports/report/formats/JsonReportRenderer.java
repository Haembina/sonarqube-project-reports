package com.haembina.projectreports.report.formats;

import com.haembina.projectreports.report.Report;
import com.haembina.projectreports.report.ReportRenderer;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.nio.charset.StandardCharsets;
import java.util.Set;

public final class JsonReportRenderer implements ReportRenderer {

    private static final Set<String> RENDERING_HINTS = Set.of("provider", "linePattern");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().serializeNulls()
        .addSerializationExclusionStrategy(new ExclusionStrategy() {
            @Override
            public boolean shouldSkipField(FieldAttributes field) {
                return field.getDeclaringClass() == Report.Links.class && RENDERING_HINTS.contains(field.getName());
            }

            @Override
            public boolean shouldSkipClass(Class<?> type) {
                return false;
            }
        }).create();

    @Override
    public byte[] render(Report report) {
        return gson.toJson(report).getBytes(StandardCharsets.UTF_8);
    }
}
