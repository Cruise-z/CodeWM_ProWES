import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    private static final Store STORE = new Store();

    public static void main(String[] args) {
        // Initialize and reset the in-memory store
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        STORE.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom,
                                         String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);

        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.get(templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template does not exist.");
        }

        Release release = new Release(releaseId, template, headline, body, contact, custom, tags);
        release.snapshot();  // Take the initial snapshot
        STORE.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }

        switch (fieldKey) {
            case "headline" -> {
                release.headline = newValue;
            }
            case "body" -> {
                release.body = newValue;
            }
            case "contact" -> {
                release.contact = newValue;
            }
            default -> {
                release.custom.put(fieldKey, newValue);
            }
        }

        Validator.validateFields(release.headline, release.body, release.contact);

        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new UnsupportedOperationException("Can not update a published release");
        }

        release.snapshot();  // Take a snapshot of changes
    }

    public static void apiSubmit(String releaseId) {
        releaseTransition(releaseId, State.DRAFT, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        releaseTransition(releaseId, State.REVIEW, State.PUBLISHED);
    }

    private static void releaseTransition(String releaseId, State from, State to) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }
        if (release.state != from) {
            throw new UnsupportedOperationException(String.format("Can not transition release %s directly from %s to %s.",
                                                                releaseId, release.state, to));
        }
        release.state = to;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release does not exist.");
        }
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchedReleases = new ArrayList<>();

        for (Map.Entry<String, Release> entry : STORE.releases.entrySet()) {
            String releaseId = entry.getKey();
            Release release = entry.getValue();

            if (tags.isEmpty() || matchesCriteria(release.tags, tags, matchAll)) {
                matchedReleases.add(releaseId);
            }
        }

        return matchedReleases;
    }

    private static boolean matchesCriteria(Set<String> existingTags, Set<String> searchTags, boolean matchAll) {
        if (matchAll) {
            return existingTags.containsAll(searchTags);
        } else {
            for (String searchTag : searchTags) {
                if (existingTags.contains(searchTag)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static class Store {
        Map<String, Template> templates;
        Map<String, Release> releases;
        int templateSeq;
        int releaseSeq;

        void reset() {
            this.templateSeq = 0;
            this.releaseSeq = 0;
            this.templates.clear();  // Assuming HashMap, clear removes all elements
            this.releases.clear();   // Assuming HashMap, clear removes all elements
        }

        String nextTemplateId() {
            return Integer.toString(++templateSeq);
        }

        String nextReleaseId() {
            return Integer.toString(++releaseSeq);
        }
    }

    private static class Template {
        final String id;
        final String name;
        final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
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

        Release(String id, Template template, String headline, String body, String contact,
                        Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = Map.copyOf(custom);
            this.tags = new HashSet<>(tags);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            this.state = State.DRAFT;
        }

        void snapshot() {
            Version version = new Version(this.nextVersionNumber++, this.headline, this.body, this.contact,
                                         new HashMap<>(this.custom));
            this.versions.add(version);
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = Map.copyOf(custom);
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || body == null || contact == null) {
                throw new IllegalArgumentException("Headline, body, or contact cannot be null.");
            }
        }
    }

    private static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            String result = templateText.replace("${headline}", escapeHtml4(release.headline))
                                        .replace("${body}", escapeHtml4(release.body))
                                        .replace("${contact}", escapeHtml4(release.contact));

            for (Map.Entry<String, String> entry : release.custom.entrySet()) {
                result = result.replace("${" + escapeHtml4(entry.getKey()) + "}", escapeHtml4(entry.getValue()));
            }

            return result;
        }

        private static String escapeHtml4(String str) {
            if (str == null) {
                return null;
            }
            return str.replace("&", "&amp;")
                     .replace("<", "&lt;")
                     .replace(">", "&gt;")
                     .replace("\"", "&#034;")  // double quote
                     .replace("'", "&#039;");  // single quote
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}