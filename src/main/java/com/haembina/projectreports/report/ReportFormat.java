package com.haembina.projectreports.report;

import com.haembina.projectreports.report.formats.CsvReportRenderer;
import com.haembina.projectreports.report.formats.EpubReportRenderer;
import com.haembina.projectreports.report.formats.HtmlReportRenderer;
import com.haembina.projectreports.report.formats.JsonReportRenderer;
import com.haembina.projectreports.report.formats.PdfReportRenderer;
import com.haembina.projectreports.report.formats.SarifReportRenderer;

import com.haembina.projectreports.l10n.Message;
import com.haembina.projectreports.report.markdown.CommentReportRenderer;
import com.haembina.projectreports.report.markdown.MarkdownReportRenderer;
import com.haembina.projectreports.report.markdown.StatusLineRenderer;
import java.time.Clock;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;

public enum ReportFormat {
    JSON("json", "json", "application/json"),
    MARKDOWN("markdown", "md", "text/markdown; charset=utf-8"),
    HTML("html", "html", "text/html; charset=utf-8"),
    CSV("csv", "zip", "application/zip"),
    SARIF("sarif", "sarif", "application/sarif+json"),
    PDF("pdf", "pdf", "application/pdf"),
    EPUB("epub", "epub", EpubReportRenderer.MIMETYPE);

    private final String key;
    private final String extension;
    private final String mediaType;

    ReportFormat(String key, String extension, String mediaType) {
        this.key = key;
        this.extension = extension;
        this.mediaType = mediaType;
    }

    public static ReportFormat fromKey(String key) {
        return Arrays.stream(values())
            .filter(format -> format.key.equals(key))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(Message.API_UNKNOWN_FORMAT.text(key)));
    }

    public static Set<ReportFormat> fromKeys(Collection<String> keys) {
        Set<ReportFormat> formats = EnumSet.noneOf(ReportFormat.class);
        keys.forEach(key -> formats.add(fromKey(key)));
        return formats;
    }

    public String key() {
        return key;
    }

    public String extension() {
        return extension;
    }

    public String mediaType() {
        return mediaType;
    }

    public ReportRenderer renderer() {
        return renderer(ReportLayout.DOCUMENT, Optional.empty());
    }

    public ReportRenderer renderer(ReportLayout layout, Optional<GitProvider> flavor) {
        if (this == MARKDOWN && layout != ReportLayout.DOCUMENT) {
            return layout == ReportLayout.COMMENT ? new CommentReportRenderer(flavor) : new StatusLineRenderer();
        }
        return switch (this) {
            case JSON -> new JsonReportRenderer();
            case MARKDOWN -> new MarkdownReportRenderer();
            case HTML -> new HtmlReportRenderer();
            case CSV -> new CsvReportRenderer();
            case SARIF -> new SarifReportRenderer();
            case PDF -> new PdfReportRenderer();
            case EPUB -> new EpubReportRenderer(Clock.systemUTC());
        };
    }
}
