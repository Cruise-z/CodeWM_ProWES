import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Main {
    private static final Store store = new Store();

    public static void main(String[] args) {
        // Initialize store
        store.reset();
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

    public static String apiCreateRelease(
            String headline, String body, String contact, Map<String, String> custom,
            String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        String releaseId = store.nextReleaseId();
        Release release = new Release(
                releaseId, templateId, headline, body, contact, custom, tags);
        store.releases.put(releaseId, release);
        return releaseId;
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = store.releases.get(releaseId);
        Template template = store.templates.get(release.templateId);
        return PlaceholderEngine.render(template.text, release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = store.releases.get(releaseId);
        State state = release.state;
        if (state != State.DRAFT && state != State.REVIEW) {
            throw new IllegalStateException("Cannot update a released or published press release");
        }
        String originalValue = switch (fieldKey) {
            case "headline" -> release.headline;
            case "body" -> release.body;
            case "contact" -> release.contact;
            default -> release.custom.get(fieldKey);
        };

        if (!Objects.equals(originalValue, newValue)) {
            Validator.validatePartial(fieldKey, newValue);
            switch (fieldKey) {
                case "headline" -> release.headline = newValue;
                case "body" -> release.body = newValue;
                case "contact" -> release.contact = newValue;
                default -> release.custom.put(fieldKey, newValue);
            }
            release.snapshot();
        }
    }

    public static void apiSubmit(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.DRAFT) {
            release.state = State.REVIEW;
        } else {
            throw new IllegalStateException("Can only submit a draft press release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = store.releases.get(releaseId);
        if (release.state == State.REVIEW) {
            release.state = State.PUBLISHED;
        } else {
            throw new IllegalStateException("Can only publish a reviewed press release");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = store.releases.get(releaseId);
        return release.state.name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = store.releases.get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.versions) {
            versionNumbers.add(version.number);
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleases = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release release = entry.getValue();
            Set<String> releaseTags = release.tags;
            if (matchAll ? releaseTags.containsAll(tags) : !Collections.disjoint(releaseTags, tags)) {
                matchingReleases.add(entry.getKey());
            }
        }
        return matchingReleases;
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }

    static class Store {
        private final Map<String, Template> templates = new HashMap<>();
        private final Map<String, Release> releases = new HashMap<>();
        private int templateSeq = 0;
        private int releaseSeq = 0;

        String nextTemplateId() {
            templateSeq++;
            return Integer.toString(templateSeq);
        }

        String nextReleaseId() {
            releaseSeq++;
            return Integer.toString(releaseSeq);
        }

        void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }
    }

    static class Template {
        String id;
        String name;
        String text;

        Template(String id, String name, String text) {
            this.id = id;
            this.name = name;
            this.text = text;
        }
    }

    static class Release {
        String id;
        String templateId;
        String headline;
        String body;
        String contact;
        Map<String, String> custom;
        Set<String> tags;
        State state;
        List<Version> versions;
        int nextVersionNumber;

        Release(
                String id, String templateId, String headline, String body, String contact,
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
            Version version = new Version(nextVersionNumber++, headline, body, contact, customCopy);
            versions.add(version);
        }
    }

    static class Version {
        int number;
        String headline;
        String body;
        String contact;
        Map<String, String> customCopy;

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
            Objects.requireNonNull(headline, "Headline cannot be null");
            Objects.requireNonNull(body, "Body cannot be null");
            Objects.requireNonNull(contact, "Contact cannot be null");

            Objects.requireNonNull(Validator.trimSpaces(headline), "Headline cannot be blank");
            Objects.requireNonNull(Validator.trimSpaces(body), "Body cannot be blank");
            Objects.requireNonNull(Validator.trimSpaces(contact), "Contact cannot be blank");
        }

        static void validatePartial(String fieldKey, String newValue) {
            Objects.requireNonNull(newValue, fieldKey + " cannot be null");
            Objects.requireNonNull(Validator.trimSpaces(newValue), fieldKey + " cannot be blank");
        }

        private static String trimSpaces(String input) {
            if (input != null) {
                return input.trim();
            }
            return null;
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            Map<String, String> context = new HashMap<>();

            context.put("headline", release.headline);
            context.put("body", release.body);
            context.put("contact", release.contact);
            context.putAll(release.custom);

            StringBuilder stringBuilder = new StringBuilder();
            StringBuilder varSb = new StringBuilder();
            char[] chars = templateText.toCharArray();
            for (char c : chars) {
                if (c == '{') {
                    varSb.setLength(0);
                } else if (c == '}') {
                    String placeHolderValue = context.getOrDefault(varSb.toString(), "");
                    stringBuilder.append(placeHolderValue);
                } else if (varSb.length() > 0 || c == '$') {
                    varSb.append(c);
                } else {
                    stringBuilder.append(c);
                }
            }
            return stringBuilder.toString();
        }
    }
}