import java.util.*;
import java.util.stream.Collectors;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.createTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        return store.createRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getTemplateTextForRelease(releaseId), store.getReleaseById(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateReleaseField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.transitionReleaseState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.transitionReleaseState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).versions.stream()
                .map(version -> version.number)
                .collect(Collectors.toList());
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll).stream()
                .map(release -> release.id)
                .collect(Collectors.toList());
    }

    private static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        public void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        public String nextTemplateId() {
            return "template-" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "release-" + (++releaseSeq);
        }

        public String createTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String createRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            Validator.validateFields(headline, body, contact);
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        public void updateReleaseField(String releaseId, String fieldKey, String newValue) {
            Release release = getReleaseById(releaseId);
            Validator.validateFieldUpdate(fieldKey, newValue);
            switch (fieldKey) {
                case "headline":
                    release.headline = newValue;
                    break;
                case "body":
                    release.body = newValue;
                    break;
                case "contact":
                    release.contact = newValue;
                    break;
                default:
                    release.custom.put(fieldKey, newValue);
                    break;
            }
            release.snapshot();
        }

        public void transitionReleaseState(String releaseId, State newState) {
            Release release = getReleaseById(releaseId);
            release.state = release.state.transition(newState);
        }

        public Release getReleaseById(String releaseId) {
            Release release = releases.get(releaseId);
            if (release == null) {
                throw new IllegalArgumentException("Release not found");
            }
            return release;
        }

        public String getTemplateTextForRelease(String releaseId) {
            Release release = getReleaseById(releaseId);
            Template template = templates.get(release.templateId);
            if (template == null) {
                throw new IllegalArgumentException("Template not found");
            }
            return template.text;
        }

        public List<Release> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            if (matchAll) {
                return releases.values().stream()
                        .filter(release -> release.tags.containsAll(tags))
                        .collect(Collectors.toList());
            } else {
                return releases.values().stream()
                        .filter(release -> !Collections.disjoint(release.tags, tags))
                        .collect(Collectors.toList());
            }
        }
    }

    private static class Template {
        public final String id;
        public final String name;
        public final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    private static class Release {
        public final String id;
        public final String templateId;
        public String headline;
        public String body;
        public String contact;
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions;
        public int nextVersionNumber;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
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
        }

        public void snapshot() {
            Map<String, String> customCopy = new HashMap<>(custom);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }
    }

    private static class Version {
        public final int number;
        public final String headline;
        public final String body;
        public final String contact;
        public final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(customCopy);
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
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

        public static void validateFieldUpdate(String fieldKey, String newValue) {
            if (newValue == null || newValue.isEmpty()) {
                throw new IllegalArgumentException("Field value cannot be null or empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> placeholders = new HashMap<>(release.custom);
            placeholders.put("headline", release.headline);
            placeholders.put("body", release.body);
            placeholders.put("contact", release.contact);

            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < templateText.length()) {
                char c = templateText.charAt(i);
                if (c == '{') {
                    int end = templateText.indexOf('}', i + 1);
                    if (end != -1) {
                        String key = templateText.substring(i + 1, end);
                        result.append(placeholders.getOrDefault(key, "{" + key + "}"));
                        i = end + 1;
                    } else {
                        result.append(c);
                        i++;
                    }
                } else {
                    result.append(c);
                    i++;
                }
            }
            return result.toString();
        }
    }

    private static enum State {
        DRAFT {
            @Override
            public State transition(State newState) {
                if (newState == REVIEW) {
                    return REVIEW;
                }
                throw new IllegalArgumentException("Invalid state transition");
            }
        },
        REVIEW {
            @Override
            public State transition(State newState) {
                if (newState == PUBLISHED) {
                    return PUBLISHED;
                }
                throw new IllegalArgumentException("Invalid state transition");
            }
        },
        PUBLISHED {
            @Override
            public State transition(State newState) {
                throw new IllegalArgumentException("Invalid state transition");
            }
        };

        public abstract State transition(State newState);
    }
}