import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final Store STORE = new Store();

    public static void main(String[] args) {
        STORE.reset();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = STORE.nextTemplateId();
        STORE.templates.put(templateId, new Template(templateId, name, templateText));
        return templateId;
    }

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> customFields,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.nextReleaseId();
        Template template = STORE.templates.getOrDefault(templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Template not found for given templateId.");
        }
        Release release = new Release(templateId, headline, body, contact, customFields, tags);
        STORE.releases.put(releaseId, release);
        release.snapshot();
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        Template template = STORE.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        switch (fieldKey) {
            case "headline":
            case "body":
            case "contact":
                Validator.validateFields(
                        fieldKey.equals("headline") ? newValue : release.headline,
                        fieldKey.equals("body")     ? newValue : release.body,
                        fieldKey.equals("contact")  ? newValue : release.contact);
            default:
                break;
        }
        if (fieldKey.equals("headline")) {
            release.headline = newValue;
        } else if (fieldKey.equals("body")) {
            release.body = newValue;
        } else if (fieldKey.equals("contact")) {
            release.contact = newValue;
        } else {
            if (release.custom == null) {
                release.custom = new HashMap<>();
            }
            release.custom.put(fieldKey, newValue);
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        changeState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        changeState(releaseId, State.PUBLISHED);
    }

    private static void changeState(String releaseId, State newState) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        if (!newState.isValidTransition(release.state)) {
            throw new IllegalArgumentException("Invalid transition from " + release.state + " to " + newState);
        }
        release.state = newState;
    }

    public static String apiGetState(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = STORE.releases.getOrDefault(releaseId, null);
        if (release == null) {
            throw new IllegalArgumentException("Release not found for given releaseId.");
        }
        return release.versions.stream()
                .sorted(Comparator.comparingInt(version -> version.number))
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.releases.entrySet().stream()
                .filter(e -> matchAudience(e.getValue(), tags, matchAll))
                .sorted(Map.Entry.<String, Release>comparingByKey())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private static boolean matchAudience(Release release, Set<String> searchTags, boolean matchAll) {
        Set<String> releaseTags = release.tags;
        if (matchAll) {
            return releaseTags.containsAll(searchTags);
        } else {
            return !Collections.disjoint(releaseTags, searchTags);
        }
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return String.valueOf(templateSeq++);
        }

        String nextReleaseId() {
            return String.valueOf(releaseSeq++);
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
        final String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        final Set<String> tags;
        State state;
        final List<Version> versions;
        int nextVersionNumber = 1;

        Release(
                String templateId, String headline, String body, String contact,
                Map<String, String> custom, Set<String> tags) {
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = custom;
            this.tags = tags;
            this.versions = new LinkedList<>();
            this.state = State.DRAFT;
            snapshot();
        }

        void snapshot() {
            versions.add(new Version(
                    nextVersionNumber++,
                    headline,
                    body,
                    contact,
                    (custom == null) ? null : new HashMap<>(custom)
            ));
        }
    }

    private static class Version {
        final int number;
        final String headline;
        final String body;
        final String contact;
        final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = customCopy;
        }
    }

    private static class PlaceholderEngine {
        private static final String PLACEHOLDER_PATTERN = "\\$\\{([^}]+)\\}";

        static String render(String templateText, Release release) {
            return templateText.replaceAll(PLACEHOLDER_PATTERN, matcher -> {
                String key = matcher.group(1);
                String resolvedValue = getReplacementValue(release, key);
                return (resolvedValue != null) ? resolvedValue : matcher.group(0); // Leave unchanged if unresolved
            });
        }

        private static String getReplacementValue(Release release, String key) {
            switch (key) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.body;
                case "contact":
                    return release.contact;
                default:
                    return (release.custom == null) ? null : release.custom.get(key);
            }
        }
    }

    private static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.length() < 10 || headline.length() > 140) {
                throw new IllegalArgumentException("Headline length must between 10 to 140.");
            }
            if (body == null || body.length() < 50) {
                throw new IllegalArgumentException("Body length must at least 50.");
            }
            if (contact == null || contact.length() < 5) {
                throw new IllegalArgumentException("Contact length must at least 5.");
            }
        }
    }

    private enum State {
        DRAFT {
            @Override
            boolean isValidTransition(State newState) {
                return Arrays.asList(REVIEW, PUBLISHED, DRAFT).contains(newState);
            }
        },
        REVIEW {
            @Override
            boolean isValidTransition(State newState) {
                return Arrays.asList(PUBLISHED, REVIEW, DRAFT).contains(newState);
            }
        },
        PUBLISHED {
            @Override
            boolean isValidTransition(State newState) {
                return Arrays.asList(PUBLISHED, REVIEW, DRAFT).contains(newState);
            }
        };

        abstract boolean isValidTransition(State newState);
    }
}