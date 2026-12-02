import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store STORE = new Store();
    private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{\\{(\\w+)\\}\\}");

    public static void main(String[] args) {
        resetInMemoryStore();
    }

    public static void resetInMemoryStore() {
        STORE.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return STORE.createTemplate(new Template(STORE.nextTemplateId(), name, templateText)).getId();
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = STORE.createRelease(new Release(
                STORE.nextReleaseId(),
                STORE.getTemplateById(templateId),
                headline,
                body,
                contact,
                custom,
                tags,
                State.DRAFT
        )).getId();
        STORE.createSnapshot(releaseId);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.release(releaseId);
        return PlaceholderEngine.render(STORE.getTemplateById(release.templateId).text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.release(releaseId);
        if (release.state != State.DRAFT && release.state != State.REVIEW) {
            throw new IllegalStateException("Cannot update fields for a PUBLISHED release.");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.getBody(), release.contact);
                release.headline = newValue;
                break;
            case "body":
                Validator.validateFields(release.headline, newValue, release.contact);
                release.body = newValue;
                break;
            case "contact":
                Validator.validateFields(release.headline, release.getBody(), newValue);
                release.contact = newValue;
                break;
            default:
                release.custom.put(fieldKey, newValue);
                break;
        }
        STORE.createSnapshot(releaseId);
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return STORE.release(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return STORE.release(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.searchReleases(tags, matchAll);
    }

    private static void transitionState(String releaseId, State target) {
        Release release = STORE.release(releaseId);
        switch (release.state) {
            case DRAFT:
                if (target == State.REVIEW) {
                    release.state = State.REVIEW;
                } else {
                    throw new IllegalStateException("Cannot transition directly from DRAFT to " + target);
                }
                break;
            case REVIEW:
                if (target == State.PUBLISHED) {
                    release.state = State.PUBLISHED;
                } else {
                    throw new IllegalStateException("Cannot transition directly from REVIEW to " + target);
                }
                break;
            case PUBLISHED:
                throw new IllegalStateException("Cannot transition out of PUBLISHED state");
        }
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
            return String.valueOf(++templateSeq);
        }

        public String nextReleaseId() {
            return String.valueOf(++releaseSeq);
        }

        public Template getTemplateById(String id) {
            Template template = templates.get(id);
            if (template == null) {
                throw new NoSuchElementException("No template found with id: " + id);
            }
            return template;
        }

        public Template createTemplate(Template template) {
            if (templates.putIfAbsent(template.id, template) != null) {
                throw new IllegalStateException("Template with id " + template.id + " already exists.");
            }
            return template;
        }

        public Release createRelease(Release release) {
            if (releases.putIfAbsent(release.getId(), release) != null) {
                throw new IllegalStateException("Release with id " + release.id + " already exists.");
            }
            return release;
        }

        public Release release(String id) {
            Release release = releases.get(id);
            if (release == null) {
                throw new NoSuchElementException("No release found with id: " + id);
            }
            return release;
        }

        public void createSnapshot(String id) {
            Release release = releases.get(id);
            if (release == null) {
                throw new NoSuchElementException("No release found with id: " + id);
            }
            release.createSnapshot();
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            List<String> matchedReleases = new ArrayList<>();
            for (Release release : releases.values()) {
                if (tags.isEmpty()) {
                    matchedReleases.add(release.getId());
                    continue;
                }
                boolean matches = matchAll ? release.tags.containsAll(tags) : !Collections.disjoint(release.tags, tags);
                if (matches) {
                    matchedReleases.add(release.getId());
                }
            }
            return matchedReleases;
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.text = Objects.requireNonNull(text);
        }

        public String getId() {
            return id;
        }
    }

    private static class Release {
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

        public Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = Objects.requireNonNull(id);
            this.templateId = Objects.requireNonNull(template).getId();
            this.headline = Objects.requireNonNull(headline);
            this.body = Objects.requireNonNull(body);
            this.contact = Objects.requireNonNull(contact);
            this.custom = new HashMap<>(Objects.requireNonNull(custom));
            this.tags = new HashSet<>(Objects.requireNonNull(tags));
            this.state = Objects.requireNonNull(state);
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
            createSnapshot(); // Initial snapshot
        }

        public String getId() {
            return id;
        }

        public String getHeadline() {
            return headline;
        }

        public String getBody() {
            return body;
        }

        public String contact() {
            return contact;
        }

        public State getState() {
            return state;
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> numbers = new ArrayList<>();
            for (Version v : versions) {
                numbers.add(v.number);
            }
            return numbers;
        }

        public void createSnapshot() {
            Map<String, String> snapshot = new HashMap<>(custom); // Copy current custom fields
            snapshot.put("headline", headline);
            snapshot.put("body", body);
            snapshot.put("contact", contact);
            snapshot.put("_template", String.valueOf(nextTemplateNumber()));
            this.versions.add(new Version(++nextVersionNumber, headline, body, contact, snapshot));
        }

        private int nextTemplateNumber() {
            return nextVersionNumber + 1;
        }
    }

    private static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        public Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = new HashMap<>(custom); // Immutable copy
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline must not be empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body must not be empty.");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact details must not be empty.");
            }
            // Additional validation rules can be added here
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Matcher m = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer rendered = new StringBuffer(templateText.length());

            while (m.find()) {
                String key = m.group(1); // key from {{...}}
                String replaceWith = resolvePlaceholder(key, release);
                if (replaceWith == null) {
                    m.appendReplacement(rendered, Matcher.quoteReplacement(m.group()));
                } else {
                    m.appendReplacement(rendered, Matcher.quoteReplacement(resolvePlaceholder(key, release)));
                }
            }
            m.appendTail(rendered);
            return rendered.toString();
        }

        private static String resolvePlaceholder(String key, Release release) {
            switch (key) {
                case "headline":
                    return release.headline;
                case "body":
                    return release.getBody();
                case "contact":
                    return release.contact;
                default:
                    return release.custom.getOrDefault(key, null);
            }
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}