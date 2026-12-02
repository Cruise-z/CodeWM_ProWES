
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
            List<String> matchingIds = new ArrayList<>();
            for (Map.Entry<String, Release> entry : releases.entrySet()) {
                Release release = entry.getValue();
                if (matchAll && release.tags.containsAll(tags)) {
                    matchingIds.add(entry.getKey());
                } else if (!matchAll && !Collections.disjoint(release.tags, tags)) {
                    matchingIds.add(entry.getKey());
                }
            }
            Collections.sort(matchingIds);
            return matchingIds;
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
        public final Map<String, String> custom;
        public final Set<String> tags;
        public State state;
        public final List<Version> versions = new LinkedList<>();
        public int nextVersionNumber = 1;

        public Release(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.custom = new HashMap<>(custom);
            this.tags = new HashSet<>(tags);
            this.state = State.DRAFT;
            Map<String, String> initialVersionFields = new HashMap<>();
            initialVersionFields.put("headline", headline);
            initialVersionFields.put("body", body);
            initialVersionFields.put("contact", contact);
            custom.forEach((k, v) -> initialVersionFields.putIfAbsent(k, v));
            versions.add(new Version(nextVersionNumber++, headline, body, contact, new HashMap<>(initialVersionFields)));
        }

        public void snapshot() {
            Map<String, String> currentVersionFields = new HashMap<>();
            custom.forEach(currentVersionFields::put);
            custom.forEach((k, v) -> currentVersionFields.putIfAbsent(k, versions.get(versions.size() - 1).fields.get(k)));
            custom.forEach((k, v) -> currentVersionFields.putIfAbsent(k, versions.get(versions.size() - 1).fields.get(k)));
            custom.forEach(currentVersionFields::put);
            for (Map.Entry<String, String> e : custom.entrySet()) {
                currentVersionFields.computeIfPresent(e.getKey(), (k, v) -> v != null ? v : custom.get(k));
            }
            custom.forEach(currentVersionFields::putIfAbsent);
            versions.add(new Version(nextVersionNumber++, getCurrentFieldValue("headline"), getCurrentFieldValue("body"), getCurrentFieldValue("contact"), currentVersionFields));
        }

        private String getCurrentFieldValue(String fieldKey) {
            Map<String, String> latestVersionFields = versions.get(versions.size() - 1).fields;
            return latestVersionFields.getOrDefault(fieldKey, "");
        }

        public void updateField(String fieldKey, String newValue) {
            custom.put(fieldKey, newValue);
        }

        public void changeState(State newState) {
            switch (state) {
                case DRAFT:
                    if (newState == State.REVIEW) {
                        state = newState;
                    } else {
                        throw new IllegalArgumentException("Invalid transition from DRAFT to " + newState);
                    }
                    break;
                case REVIEW:
                    if (newState == State.PUBLISHED) {
                        state = newState;
                    } else {
                        throw new IllegalArgumentException("Invalid transition from REVIEW to " + newState);
                    }
                    break;
                case PUBLISHED:
                    throw new IllegalArgumentException("Cannot transition PUBLISHED state");
                default:
                    throw new IllegalStateException("Unknown state: " + state);
            }
        }

        public List<Integer> getVersionNumbers() {
            List<Integer> versionNumbers = new LinkedList<>();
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
        public final Map<String, String> fields;

        public Version(int number, String headline, String body, String contact, Map<String, String> fields) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.fields = new HashMap<>(fields);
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
        private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\{([^}]+)\\}");

        public static String render(String templateText, Release release) {
            Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateText);
            Map<String, String> fields = new HashMap<>(release.custom);
            fields.put("headline", release.getCurrentFieldValue("headline"));
            fields.put("body", release.getCurrentFieldValue("body"));
            fields.put("contact", release.getCurrentFieldValue("contact"));

            StringBuffer result = new StringBuffer();
            while (matcher.find()) {
                String fieldName = matcher.group(1).trim();
                String fieldValue = fields.get(fieldName);
                matcher.appendReplacement(result, fieldValue != null ? Matcher.quoteReplacement(fieldValue) : matcher.group(0));
            }
            matcher.appendTail(result);

            return result.toString();
        }
    }

    private enum State {
        DRAFT,
        REVIEW,
        PUBLISHED
    }
}