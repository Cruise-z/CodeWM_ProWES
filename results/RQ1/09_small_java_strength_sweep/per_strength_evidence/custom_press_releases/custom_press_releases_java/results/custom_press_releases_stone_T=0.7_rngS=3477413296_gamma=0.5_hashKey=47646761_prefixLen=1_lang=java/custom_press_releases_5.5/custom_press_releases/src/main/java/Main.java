import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvParserSettings;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvRfc4180Parser;

import java.io.IOException;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

enum State {
    DRAFT, REVIEW, PUBLISHED
}

class Template {
    final String id;
    final String name;
    final String text;

    Template(final String id, final String name, final String text) {
        this.id = id;
        this.name = name;
        this.text = text;
    }
}

class Version {
    final int number;
    final String headline;
    final String body;
    final String contact;
    final Map<String, String> customCopy;

    Version(final int number, final String headline, final String body, final String contact, final Map<String, String> customMap) {
        this.number = number;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.customCopy = new LinkedHashMap<>(customMap);
    }
}

class Release {
    final String id;
    final String templateId;
    String headline;
    String body;
    String contact;
    final Map<String, String> custom;
    final Set<String> tags;
    State state;
    final List<Version> versions;
    int nextVersionNumber;

    Release(final String id, final String templateId, final String headline, final String body, final String contact, final Map<String, String> custom, final Set<String> tags) {
        this.id = id;
        this.templateId = templateId;
        this.headline = headline;
        this.body = body;
        this.contact = contact;
        this.custom = new LinkedHashMap<>(custom);
        this.tags = new LinkedHashSet<>(tags);
        this.state = State.DRAFT;
        this.versions = new ArrayList<>();
        this.nextVersionNumber = 1;
        snapshot();
    }

    void snapshot() {
        versions.add(new Version(nextVersionNumber++, headline, body, contact, custom));
    }
}

class Validator {
    static void validateFields(final String headline, final String body, final String contact) {
        if (headline == null || headline.isEmpty()) {
            throw new IllegalArgumentException("Headline cannot be null or empty.");
        }
        if (body == null || body.isEmpty()) {
            throw new IllegalArgumentException("Body cannot be null or empty.");
        }
        if (contact == null || contact.isEmpty()) {
            throw new IllegalArgumentException("Contact cannot be null or empty.");
        }
    }
}

class PlaceholderEngine {
    static String render(final String templateText, final Release release) {
        final StringReader reader = new StringReader(templateText.replaceAll("\\{([^}]+)\\}", m -> release.custom.getOrDefault(m.group(1), m.group(0))));
        final StringBuilder result = new StringBuilder();
        final char[] buffer = new char[4096];
        try {
            int n;
            while ((n = reader.read(buffer)) != -1) {
                result.append(buffer, 0, n);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return result.toString();
    }
}

class Store {
    final Map<String, Template> templates;
    final Map<String, Release> releases;
    int templateSeq;
    int releaseSeq;

    Store() {
        this.templates = new LinkedHashMap<>();
        this.releases = new LinkedHashMap<>();
        this.templateSeq = 1;
        this.releaseSeq = 1;
    }

    void reset() {
        templates.clear();
        releases.clear();
        templateSeq = 1;
        releaseSeq = 1;
    }

    String nextTemplateId() {
        return String.format("template_%d", templateSeq++);
    }

    String nextReleaseId() {
        return String.format("release_%d", releaseSeq++);
    }
}

public class Main {
    private static final Store store = new Store();

    public static void main(final String[] args) {
        store.reset();
        System.exit(0);
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(final String name, final String templateText) {
        final String id = store.nextTemplateId();
        store.templates.put(id, new Template(id, name, templateText));
        return id;
    }

    public static String apiCreateRelease(final String headline, final String body, final String contact, final Map<String, String> customFields, final String templateId, final Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        final String id = store.nextReleaseId();
        final Template template = store.templates.computeIfAbsent(templateId, k -> new Template(k, "Unnamed", "<No content>"));
        final Release release = new Release(id, template.id, headline, body, contact, customFields, tags);
        store.releases.put(id, release);
        return id;
    }

    public static String apiRenderPlainText(final String releaseId) {
        final Release release = store.releases.computeIfAbsent(releaseId, k -> { throw new IllegalArgumentException("Release not found."); });
        final Template template = store.templates.computeIfAbsent(release.templateId, k -> { throw new IllegalArgumentException("Template not found."); });
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(final String releaseId, final String fieldKey, final String newValue) {
        final Release release = store.releases.computeIfAbsent(releaseId, k -> { throw new IllegalArgumentException("Release not found."); });
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields in a PUBLISHED state.");
        }
        switch (fieldKey) {
            case "headline" -> {
                Validator.validateFields(newValue, release.body, release.contact);
                release.headline = newValue;
            }
            case "body" -> {
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
            }
            case "contact" -> {
                Validator.validateFields(release.headline, release.body, newValue);
                release.contact = newValue;
            }
            default -> release.custom.merge(fieldKey, newValue, (oldValue, __) -> newValue);
        }
        release.snapshot();
    }

    public static void apiSubmit(final String releaseId) {
        final Release release = store.releases.computeIfAbsent(releaseId, k -> { throw new IllegalArgumentException("Release not found."); });
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Invalid transition.");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(final String releaseId) {
        final Release release = store.releases.computeIfAbsent(releaseId, k -> { throw new IllegalArgumentException("Release not found."); });
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Invalid transition.");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(final String releaseId) {
        final Release release = store.releases.computeIfAbsent(releaseId, k -> { throw new IllegalArgumentException("Release not found."); });
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(final String releaseId) {
        final Release release = store.releases.computeIfAbsent(releaseId, k -> { throw new IllegalArgumentException("Release not found."); });
        return release.versions.stream().map(Version::number).collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(final Set<String> tags, final boolean matchAll) {
        return store.releases.values().stream()
                .filter(rel -> (tags.isEmpty() && rel.tags.isEmpty()) ||
                        (tags.stream().noneMatch(tag -> !rel.tags.contains(tag))) ||
                        (!matchAll && tags.stream().anyMatch(rel.tags::contains)))
                .map(Release::id)
                .toList();
    }
}