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
        String releaseId = STORE.nextReleaseId();
        Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags, State.DRAFT);
        STORE.createRelease(release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = STORE.getRelease(releaseId);
        Template template = STORE.getTemplate(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = STORE.getRelease(releaseId);
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update fields of a published release.");
        }
        switch (fieldKey) {
            case "headline":
                Validator.validateFields(newValue, release.getBody(), release.getContact());
                release.setHeadline(newValue);
                break;
            case "body":
                Validator.validateFields(release.getHeadline(), newValue, release.getContact());
                release.setBody(newValue);
                break;
            case "contact":
                Validator.validateFields(release.getHeadline(), release.getBody(), newValue);
                release.setContact(newValue);
                break;
            default:
                release.setCustomField(fieldKey, newValue);
                break;
        }
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        transitionState(releaseId, State.PUBLISHED);
    }

    private static void transitionState(String releaseId, State targetState) {
        Release release = STORE.getRelease(releaseId);
        if (!canTransition(release.getState(), targetState)) {
            throw new IllegalStateException("Invalid state transition");
        }
        release.setState(targetState);
    }

    private static boolean canTransition(State currentState, State targetState) {
        switch (currentState) {
            case DRAFT:
                return targetState == State.REVIEW;
            case REVIEW:
                return targetState == State.PUBLISHED;
            case PUBLISHED:
                return false;
            default:
                return false;
        }
    }

    public static String apiGetState(String releaseId) {
        return STORE.getRelease(releaseId).getState().toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return STORE.getRelease(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return STORE.searchReleases(tags, matchAll);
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

        public Template createTemplate(Template template) {
            templates.put(template.getId(), template);
            return template;
        }

        public Release createRelease(Release release) {
            releases.put(release.getId(), release);
            release.snapshot();
            return release;
        }

        public Template getTemplate(String templateId) {
            return templates.get(templateId);
        }

        public Release getRelease(String releaseId) {
            return releases.get(releaseId);
        }

        public List<String> searchReleases(Set<String> tags, boolean matchAll) {
            List<String> matchingIds = new ArrayList<>();
            for (Release release : releases.values()) {
                if (tags.isEmpty() || (matchAll ? release.getTags().containsAll(tags) : !Collections.disjoint(release.getTags(), tags))) {
                    matchingIds.add(release.getId());
                }
            }
            return matchingIds;
        }
    }

    private static class Template {
        private final String id;
        private final String name;
        private final String text;

        public Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getText() {
            return text;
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

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, State state) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = state;
            this.versions = new ArrayList<>();
            this.nextVersionNumber = 0;
        }

        public String getId() {
            return id;
        }

        public String getTemplateId() {
            return templateId;
        }

        public String getHeadline() {
            return headline;
        }

        public void setHeadline(String headline) {
            this.headline = headline;
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public String getCustomField(String key) {
            return custom.get(key);
        }

        public void setCustomField(String key, String value) {
            custom.put(key, value);
        }

        public Set<String> getTags() {
            return new HashSet<>(tags);
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> numbers = new ArrayList<>();
            for (Version version : versions) {
                numbers.add(version.getNumber());
            }
            return numbers;
        }

        public void snapshot() {
            Map<String, String> snapshotCustom = new HashMap<>(custom);
            Snapshot snapshot = new Snapshot(nextVersionNumber++, headline, body, contact, snapshotCustom);
            this.versions.add(snapshot);
        }

        private static class Version implements Snapshot {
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
                this.customCopy = new HashMap<>(custom);
            }

            @Override
            public int getNumber() {
                return number;
            }

            @Override
            public String getHeadline() {
                return headline;
            }

            @Override
            public String getBody() {
                return body;
            }

            @Override
            public String getContact() {
                return contact;
            }

            @Override
            public Map<String, String> getCustomCopy() {
                return new HashMap<>(customCopy);
            }
        }

        private interface Snapshot {
            int getNumber();
            String getHeadline();
            String getBody();
            String getContact();
            Map<String, String> getCustomCopy();
        }
    }

    private static class Validator {
        public static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
            // Add any further validation as necessary
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            StringBuffer buffer = new StringBuffer();
            while (matcher.find()) {
                String key = matcher.group(1);
                String replacement = getFieldOrCustomField(release, key);
                if (replacement != null) {
                    matcher.appendReplacement(buffer, Matcher.quoteReplacement(replacement));
                } else {
                    matcher.appendReplacement(buffer, Matcher.quoteReplacement(matcher.group()));
                }
            }
            matcher.appendTail(buffer);
            return buffer.toString();
        }

        private static String getFieldOrCustomField(Release release, String key) {
            switch (key) {
                case "headline":
                    return release.getHeadline();
                case "body":
                    return release.getBody();
                case "contact":
                    return release.getContact();
                default:
                    return release.getCustomField(key);
            }
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}