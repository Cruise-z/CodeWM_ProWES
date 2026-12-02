
import java.util.*;
import java.util.regex.*;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        store.reset();
    }

    public static void resetInMemoryStore() {
        store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return store.registerTemplate(name, templateText);
    }

    public static String apiCreateRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
        return store.registerRelease(headline, body, contact, custom, templateId, tags);
    }

    public static String apiRenderPlainText(String releaseId) {
        return PlaceholderEngine.render(store.getTemplateById(store.getReleaseById(releaseId).templateId).text, store.getReleaseById(releaseId));
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        store.updateField(releaseId, fieldKey, newValue);
    }

    public static void apiSubmit(String releaseId) {
        store.transitionState(releaseId, State.REVIEW);
    }

    public static void apiPublish(String releaseId) {
        store.transitionState(releaseId, State.PUBLISHED);
    }

    public static String apiGetState(String releaseId) {
        return store.getReleaseById(releaseId).state.toString();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        return store.getReleaseById(releaseId).getVersionNumbers();
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        return store.searchReleasesByTags(tags, matchAll);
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
            return "T" + (++templateSeq);
        }

        public String nextReleaseId() {
            return "R" + (++releaseSeq);
        }

        public String registerTemplate(String name, String templateText) {
            String templateId = nextTemplateId();
            templates.put(templateId, new Template(templateId, name, templateText));
            return templateId;
        }

        public String registerRelease(String headline, String body, String contact, Map<String, String> custom, String templateId, Set<String> tags) {
            Validator.validateFields(headline, body, contact);
            String releaseId = nextReleaseId();
            Release release = new Release(releaseId, templateId, headline, body, contact, custom, tags);
            release.snapshot();
            releases.put(releaseId, release);
            return releaseId;
        }

        public Template getTemplateById(String templateId) {
            return templates.get(templateId);
        }

        public Release getReleaseById(String releaseId) {
            return releases.get(releaseId);
        }

        public void updateField(String releaseId, String fieldKey, String newValue) {
            Validator.validateFields(fieldKey.equals("headline") ? newValue : apiGetReleaseById(releaseId).headline,
                                    fieldKey.equals("body")     ? newValue : apiGetReleaseById(releaseId).body,
                                    fieldKey.equals("contact")  ? newValue : apiGetReleaseById(releaseId).contact);
            Release release = getReleaseById(releaseId);
            release.updateField(fieldKey, newValue);
            release.snapshot();
        }

        public void transitionState(String releaseId, State newState) {
            Release release = getReleaseById(releaseId);
            release.changeState(newState);
        }

        public List<String> searchReleasesByTags(Set<String> tags, boolean matchAll) {
            List<String> matchingReleases = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Set<String> releaseTags = entry.getValue().tags;
                if ((matchAll && releaseTags.containsAll(tags)) || (!matchAll && !Collections.disjoint(releaseTags, tags))) {
                    matchingReleases.add(entry.getKey());
                }
            }
            Collections.sort(matchingReleases); // Ensure deterministic ordering
            return matchingReleases;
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
        public final List<Version> versions = new ArrayList<>();
        public int nextVersionNumber = 1;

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
            customCopy.put("HEADLINE", headline);
            customCopy.put("BODY", body);
            customCopy.put("CONTACT", contact);
            versions.add(new Version(nextVersionNumber++, headline, body, contact, customCopy));
        }

        public void updateField(String field, String newValue) {
            switch (field.toLowerCase()) {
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
                    custom.put(field, newValue);
                    break;
            }
        }

        public void changeState(State newState) {
            if (newState == State.REVIEW && state != State.DRAFT) {
                throw new IllegalArgumentException("Cannot transition to REVIEW from " + state);
            }
            if (newState == State.PUBLISHED && state != State.REVIEW) {
                throw new IllegalArgumentException("Cannot transition to PUBLISHED from " + state);
            }
            if (newState == State.DRAFT) {
                throw new IllegalArgumentException("Cannot manually transition to DRAFT from " + state);
            }
            this.state = newState;
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new ArrayList<>();
            for (Version version : versions) {
                versionNumbers.add(version.number);
            }
            return versionNumbers;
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
            if (headline == null || headline.trim().isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty");
            }
            if (body == null || body.trim().isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty");
            }
            if (contact == null || contact.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty");
            }
        }
    }

    private static class PlaceholderEngine {
        public static String render(String templateText, Release release) {
            Map<String, String> fieldValueMap = new HashMap<>(release.custom);
            fieldValueMap.put("HEADLINE", release.headline);
            fieldValueMap.put("BODY", release.body);
            fieldValueMap.put("CONTACT", release.contact);

            Pattern pattern = Pattern.compile("\\{\\{(\\w+)\\}\\}");
            Matcher matcher = pattern.matcher(templateText);
            StringBuffer renderedText = new StringBuffer();

            while (matcher.find()) {
                String placeholder = matcher.group(1).toUpperCase();
                String replacement = fieldValueMap.get(placeholder);
                if (replacement != null) {
                    matcher.appendReplacement(renderedText, Matcher.quoteReplacement(replacement));
                } else {
                    matcher.appendReplacement(renderedText, matcher.group(0)); // Leave unknown placeholders unchanged
                }
            }
            matcher.appendTail(renderedText);

            return renderedText.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}