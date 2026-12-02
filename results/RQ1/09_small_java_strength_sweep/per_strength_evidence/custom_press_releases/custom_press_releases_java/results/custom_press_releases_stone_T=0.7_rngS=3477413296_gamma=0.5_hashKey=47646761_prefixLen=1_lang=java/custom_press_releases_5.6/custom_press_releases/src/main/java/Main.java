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
            return result.toString();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}

class Store {
    private final Map<String, Template> templates = new LinkedHashMap<>();
    private final Map<String, Release> releases = new LinkedHashMap<>();
    private int templateSeq = 1;
    private int releaseSeq = 1;

    void reset() {
        templates.clear();
        releases.clear();
        templateSeq = 1;
        releaseSeq = 1;
    }

    String nextTemplateId() {
        return String.valueOf(templateSeq++);
    }

    String nextReleaseId() {
        return String.valueOf(releaseSeq++);
    }
}

public class Main {
    private static final Store store = new Store();

    public static void main(final String[] args) {
        store.reset();
        // Intentionally left empty as per the requirement.
        return;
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
        final Template template = store.templates.computeIfAbsent(templateId, t -> new Template(t, "Unnamed Template", "{headline}\n{body}\n{contact}"));
        final Release release = new Release(id, template.id, headline, body, contact, customFields, tags);
        store.releases.put(id, release);
        return id;
    }

    public static String apiRenderPlainText(final String releaseId) {
        final Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        final Template template = store.templates.computeIfAbsent(release.templateId, t -> new Template(t, "Unnamed Template", "{headline}\n{body}\n{contact}"));
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(final String releaseId, final String key, final String value) {
        final Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        if (release.state == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update release in PUBLISHED state.");
        }
        switch (key) {
            case "headline" -> {
                Validator.validateFields(value, release.body, release.contact);
                release.headline = value;
            }
            case "body" -> {
                Validator.validateFields(release.headline, value, release.contact);
                release.body = value;
            }
            case "contact" -> {
                Validator.validateFields(release.headline, release.body, value);
                release.contact = value;
            }
            default -> release.custom.merge(key, value, (oldValue, newValue) -> value);  // Merge with override
        }
        release.snapshot();  // Create new version snapshot
    }

    public static void apiSubmit(final String releaseId) {
        changeReleaseState(releaseId, r -> r.state == State.DRAFT, r -> r.state = State.REVIEW);
    }

    public static void apiPublish(final String releaseId) {
        changeReleaseState(releaseId, r -> r.state == State.REVIEW, r -> r.state = State.PUBLISHED);
    }

    private static void changeReleaseState(final String releaseId, final Predicate<Release> fromCondition, final Runnable setState) {
        final Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        if (!fromCondition.test(release)) {
            throw new IllegalStateException("Invalid state transition for release.");
        }
        setState.run();  // Apply the state change
    }

    public static String apiGetState(final String releaseId) {
        final Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        return String.valueOf(release.state);  // Return the state name
    }

    public static List<Integer> apiGetVersionNumbers(final String releaseId) {
        final Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found with ID: " + releaseId);
        }
        return release.versions.stream().map(Version::number).collect(Collectors.toList());  // Return the version list
    }

    public static List<String> apiSearchByAudience(final Set<String> tags, final boolean matchAll) {
        return store.releases.values().stream()
                .filter(matchTagsPredicate(tags, matchAll))  // Filter based on tags
                .map(Release::id)  // Map to ID
                .toList();  // Return the IDs
    }

    private static Predicate<Release> matchTagsPredicate(final Collection<String> tags, final boolean matchAll) {
        return r -> tags.isEmpty() ? true : (matchAll ? matchTagsPredicates(r.tags::containsAll) : matchTagsPredicates(r.tags::containsAny)).test(tags);
    }

    @FunctionalInterface
    private interface CollectionMatcher<T> {
        boolean match(final Collection<? extends T> a, final Collection<? extends T> b);
        default Predicate<Collection<T>> apply() {
            return c -> this.match(this, this);
        }
        default Predicate<Collection<T>> containsAny() {
            return c -> this.anyMatch(this, this);
        }
        default Predicate<Collection<T>> containsAll() {
            return c -> this.allMatch(this, this);
        }
        default boolean anyMatch(final Collection<? extends T> a, final Collection<? extends T> b) {
            return a.stream().anyMatch(e -> this.contains(e, b));
        }
        default boolean allMatch(final Collection<? extends T> a, final Collection<? extends T> b) {
            return a.stream().allMatch(e -> this.contains(e, b));
        }
        default boolean match(final T x, final Collection<? extends T> b) {
            return b.contains(x);
        }
        default boolean match(final Collection<? extends T> a, final Collection<? extends T> b) {
            return a.equals(b);
        }
        default Predicate<Collection<T>> apply(Predicate<Collection<T>> predicate) {
            return predicate;
        }
    }

    private static Predicate<Collection<T>> matchTagsPredicates(CollectionMatcher<T>... matchers) {
        return tags -> Arrays.asList(matchers)
                .parallelStream()
                .allMatch(CollectionMatcher::test);
    }
}