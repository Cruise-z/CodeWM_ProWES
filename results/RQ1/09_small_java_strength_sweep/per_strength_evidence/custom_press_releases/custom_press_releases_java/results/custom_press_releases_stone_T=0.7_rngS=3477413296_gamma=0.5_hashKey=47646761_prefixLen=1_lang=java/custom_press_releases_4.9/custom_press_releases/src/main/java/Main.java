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
        final StringReader reader = new StringReader(templateText);
        final StringBuilder renderedText = new StringBuilder();
        final char[] buffer = new char[512];
        try {
            int len;
            while ((len = reader.read(buffer)) != -1) {
                renderedText.append(buffer, 0, len);
            }
            for (final Entry<String, String> entry : release.custom.entrySet()) {
                final String key = "${" + entry.getKey().trim() + "}";
                final String value = Optional.ofNullable(entry.getValue()).orElse("");
                while (true) {
                    final int idx = renderedText.indexOf(key);
                    if (idx == -1) break;
                    renderedText.replace(idx, idx + key.length(), value.trim());
                }
            }
            return renderedText.toString();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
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

    public static String apiCreateRelease(final String headline, final String body, final String contact, final Map<String, String> custom, final String templateId, final Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        final String id = store.nextReleaseId();
        final Template template = store.templates.getOrDefault(templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Template with ID " + templateId + " does not exist.");
        }
        store.releases.put(id, new Release(id, template.id, headline, body, contact, custom, tags));
        return id;
    }

    public static String apiRenderPlainText(final String releaseId) {
        final Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " does not exist.");
        }
        final Template template = store.templates.getOrDefault(release.templateId, null);
        if (template == null) {
            throw new IllegalStateException("Template associated with the release (ID " + release.templateId + ") is missing.");
        }
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(final String releaseId, final String fieldKey, final String newValue) {
        final Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " does not exist.");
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
            default -> release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Fields of published release cannot be modified.");
        }
    }

    public static void apiSubmit(final String releaseId) {
        final Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " does not exist.");
        }
        if (release.state != State.DRAFT) {
            throw new IllegalStateException("Release is in incorrect state for submission: " + release.state + ". Must be DRAFT");
        }
        release.state = State.REVIEW;
    }

    public static void apiPublish(final String releaseId) {
        final Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " does not exist.");
        }
        if (release.state != State.REVIEW) {
            throw new IllegalStateException("Release is in incorrect state for publishing: " + release.state + ". Must be REVIEW");
        }
        release.state = State.PUBLISHED;
    }

    public static String apiGetState(final String releaseId) {
        final Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " does not exist.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(final String releaseId) {
        final Release release = store.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release with ID " + releaseId + " does not exist.");
        }
        return release.versions.stream()
                .map(Version::number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(final Set<String> tags, final boolean matchAll) {
        return store.releases.values().stream()
                .filter(release -> matchTags(release.tags, tags, matchAll))
                .map(Release::id)
                .toList();
    }

    private static boolean matchTags(final Set<String> releaseTags, final Set<String> tags, final boolean matchAll) {
        if (tags.isEmpty()) return true;
        if (releaseTags.containsAll(tags)) return true;
        if (!matchAll && !Collections.disjoint(releaseTags, tags)) return true;
        return false;
    }
}