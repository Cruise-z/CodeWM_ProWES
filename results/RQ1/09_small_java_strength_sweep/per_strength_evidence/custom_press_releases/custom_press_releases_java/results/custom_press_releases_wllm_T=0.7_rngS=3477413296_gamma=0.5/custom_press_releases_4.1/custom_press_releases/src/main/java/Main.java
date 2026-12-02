import java.util.*;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.util.logging.Logger;

class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    static class Store {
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
            return "T" + ++templateSeq;
        }

        String nextReleaseId() {
            return "R" + ++releaseSeq;
        }
    }

    static class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        private final String id;
        private final String templateId;
        private String headline;
        private String body;
        private String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private State state;
        private final List<Version> versions;
        private int nextVersionNumber;

        Release(String id, String templateId, String headline, String body, String contact,
                  Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 1;
            snapshot();
        }

        void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            customCopy.remove(null); // Ensure no null keys
            customCopy.remove("");   // Ensure no empty keys
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
            state = state.next(this); // Advance state after a snapshot
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            StringBuilder renderedText = new StringBuilder();
            Map<String, String> allPlaceholders = new HashMap<>(release.custom);
            allPlaceholders.put("headline", release.headline);
            allPlaceholders.put("body", release.body);
            allPlaceholders.put("contact", release.contact);
            allPlaceholders.putAll(allPlaceholders);

            for (Entry<String, String> placeholder : allPlaceholders.entrySet()) {
                if (placeholder.getValue() != null) {
                    String placeholderKey = "${" + placeholder.getKey() + "}";
                    String placeholderValue = placeholder.getValue().replaceAll("\\$", "\\\\\\$"); // Escape dollar sign
                    String templateValue = templateText.replaceAll("\\Q" + placeholderKey + "\\E", placeholderValue);
                    if (!Objects.equals(templateValue, templateText)) {
                        templateText = templateValue;
                    } else if (!placeholder.getKey().isEmpty() && !placeholder.getValue().isEmpty()) {
                        renderedText.append(templateValue.replaceFirst(placeholderKey, placeholderValue));
                    } else {
                        renderedText.append(templateValue);
                    }
                }
            }
            return renderedText.toString().replace("\\$", "$");
        }
    }

    enum State {
        DRAFT {
            @Override
            State next(Release release) {
                if (release.versions.get(release.versions.size() - 1).number == release.nextVersionNumber - 1) {
                    return REVIEW;
                }
                return DRAFT; // Stay in DRAFT if not a new version
            }
        },
        REVIEW {
            @Override
            State next(Release release) {
                return PUBLISHED;
            }
        },
        PUBLISHED {
            @Override
            State next(Release release) {
                return this; // PUBLISHED state is final
            }
        };

        abstract State next(Release release);

        static boolean isUpdatable(State state) {
            return state == DRAFT || state == REVIEW;
        }
    }

    private static final Store store = new Store();

    public static void main(String[] args) {
        resetInMemoryStore();
        // No IO or further action needed for bootstrapping.
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.templates.put(templateId, template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                          Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(
                releaseId, templateId, headline, body, contact,
                customFields, tags
        );
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        Template template = store.templates.get(release.templateId);
        if (template == null) {
            throw new IllegalArgumentException("Template not found");
        }
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        switch (fieldKey.toLowerCase(Locale.ROOT)) {
            case "headline":
                if (State.isUpdatable(release.state)) {
                    release.headline = newValue;
                } else {
                    throw new IllegalArgumentException("Release is not updatable");
                }
                break;
            case "body":
                if (State.isUpdatable(release.state)) {
                    release.body = newValue;
                } else {
                    throw new IllegalArgumentException("Release is not updatable");
                }
                break;
            case "contact":
                if (State.isUpdatable(release.state)) {
                    release.contact = newValue;
                } else {
                    throw new IllegalArgumentException("Release is not updatable");
                }
                break;
            default:
                if (newValue != null) {
                    release.custom.put(fieldKey, newValue);
                } else {
                    release.custom.remove(fieldKey);
                }
                break;
        }
        Validator.validateFields(release.headline, release.body, release.contact);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        Validator.validateFields(release.headline, release.body, release.contact);
        if (release.state != State.DRAFT) {
            throw new IllegalArgumentException("Release must be in DRAFT state to submit");
        }
        release.snapshot();
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        Validator.validateFields(release.headline, release.body, release.contact);
        if (release.state != State.REVIEW) {
            throw new IllegalArgumentException("Release must be in REVIEW state to publish");
        }
        release.snapshot();
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release == null) {
            throw new IllegalArgumentException("Release not found");
        }
        List<Integer> versionNumbers = new ArrayList<>(release.versions.size());
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new LinkedList<>();

        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Set<String> releaseTags = entry.getValue().tags;
            if (matchAll ? releaseTags.containsAll(tags) : !Collections.disjoint(releaseTags, tags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }
}