import org.junit.jupiter.api.Assertions;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

enum State {
    DRAFT, REVIEW, PUBLISHED
}

public class Main {

    static final class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq;
        private int releaseSeq;

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        String nextTemplateId() {
            return "template-" + ++templateSeq;
        }

        String nextReleaseId() {
            return "release-" + ++releaseSeq;
        }

        void addTemplate(Template template) {
            templates.put(template.getId(), template);
        }

        void addRelease(Release release) {
            releases.put(release.getId(), release);
        }

        Optional<Template> getTemplate(String templateId) {
            return Optional.ofNullable(templates.get(templateId));
        }

        Optional<Release> getRelease(String releaseId) {
            return Optional.ofNullable(releases.get(releaseId));
        }

        Collection<String> getMatchingReleases(Set<String> tags, boolean matchAll) {
            List<String> result = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                if (matchAll && entry.getValue().getTags().containsAll(tags)) {
                    result.add(entry.getKey());
                } else if (!matchAll && entry.getValue().getTags().stream().anyMatch(tags::contains)) {
                    result.add(entry.getKey());
                }
            }
            Collections.sort(result);
            return result;
        }
    }

    static final class Template {
        private final String id;
        private final String name;
        private final String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        String getId() {
            return id;
        }

        String getName() {
            return name;
        }

        String getText() {
            return text;
        }
    }

    static final class Release {
        private final String id;
        private final String templateId;
        private final List<Version> versions = new ArrayList<>();
        private int nextVersionNumber = 1;
        private State state = State.DRAFT;
        private String headline;
        private String body;
        private String contact;
        private Map<String, String> custom = new HashMap<>();
        private Set<String> tags = new HashSet<>();

        Release(String id, String templateId) {
            this.id = id;
            this.templateId = templateId;
        }

        void setState(State state) {
            this.state = state;
        }

        State getState() {
            return state;
        }

        void setHeadline(String headline) {
            this.headline = headline;
        }

        void setBody(String body) {
            this.body = body;
        }

        void setContact(String contact) {
            this.contact = contact;
        }

        void setCustomFields(Map<String, String> custom) {
            this.custom = custom;
        }

        void setTags(Set<String> tags) {
            this.tags = tags;
        }

        void updateField(String fieldKey, String newValue) {
            switch (fieldKey) {
                case "headline":
                    headline = newValue;
                    break;
                case "body":
                    body = newValue;
                    break;
                case "contact":
                    contact = newValue;
                    break;
                default:
                    custom.put(fieldKey, newValue);
            }
        }

        void snapshot() {
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(custom)));
        }

        List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.getNumber());
            }
            Collections.sort(versionNumbers);
            return versionNumbers;
        }

        static final class Version {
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
                this.customCopy = customCopy;
            }

            int getNumber() {
                return number;
            }

            String getHeadline() {
                return headline;
            }

            String getBody() {
                return body;
            }

            String getContact() {
                return contact;
            }

            Map<String, String> getCustomCopy() {
                return customCopy;
            }
        }
    }

    static final class PlaceholderEngine {
        static String render(String templateText, Release release) {
            for (Map.Entry<String, String> entry : release.getCustom().entrySet()) {
                templateText = templateText.replace("${" + entry.getKey() + "}", entry.getValue());
            }
            return templateText;
        }
    }

    static final class Validator {
        static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be null or empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be null or empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be null or empty");
            }
        }
    }

    static final class StoreInstance {
        private static final Store INSTANCE = new Store();

        private StoreInstance() {}

        static Store getStore() {
            return INSTANCE;
        }
    }

    public static void main(String[] args) {
        StoreInstance.getStore().reset();
    }

    public static void resetInMemoryStore() {
        StoreInstance.getStore().reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        Store store = StoreInstance.getStore();
        String templateId = store.nextTemplateId();
        Template template = new Template(templateId, name, templateText);
        store.addTemplate(template);
        return templateId;
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                          Map<String, String> customFields, String templateId,
                                          Set<String> tags) {
        Store store = StoreInstance.getStore();
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(releaseId, templateId);
        release.setHeadline(headline);
        release.setBody(body);
        release.setContact(contact);
        release.setCustomFields(customFields);
        release.setTags(tags);
        release.snapshot();
        store.addRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Store store = StoreInstance.getStore();
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        Template template = store.getTemplate(release.getTemplateId())
                              .orElseThrow(() -> new IllegalArgumentException("Template not found"));
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Store store = StoreInstance.getStore();
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update released press release");
        }
        Validator.validateFieldsIfApplicable(fieldKey, newValue);
        release.updateField(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Store store = StoreInstance.getStore();
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        if (release.getState() != State.DRAFT) {
            throw new IllegalStateException("Cannot submit non-draft press release");
        }
        release.setState(State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        Store store = StoreInstance.getStore();
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        if (release.getState() != State.REVIEW) {
            throw new IllegalStateException("Cannot publish non-review press release");
        }
        release.setState(State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        Store store = StoreInstance.getStore();
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        return release.getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Store store = StoreInstance.getStore();
        Release release = store.getRelease(releaseId)
                             .orElseThrow(() -> new IllegalArgumentException("Release not found"));
        return release.getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        Store store = StoreInstance.getStore();
        return new ArrayList<>(store.getMatchingReleases(tags, matchAll));
    }

    static void validateFieldsIfApplicable(String fieldKey, String newValue) {
        switch (fieldKey) {
            case "headline":
            case "body":
            case "contact":
                if (newValue == null || newValue.trim().isEmpty()) {
                    throw new IllegalArgumentException(fieldKey + " cannot be null or empty");
                }
                break;
            default:
                // custom fields don't need validation here
        }
    }
}