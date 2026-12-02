import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Main {

    public static void main(String[] args) {
        Store.reset();
    }

    public static void resetInMemoryStore() {
        Store.reset();
    }

    public static String apiCreateTemplate(String name, String templateText) {
        return Store.getInstance().nextTemplateId();
    }

    public static String apiCreateRelease(String headline, String body, String contact,
                                         Map<String, String> customFields, String templateId,
                                         Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        return Store.getInstance().nextReleaseId();
    }

    public static String apiRenderPlainText(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        Template template = Store.getInstance().getTemplates().get(release.getTemplateId());
        return PlaceholderEngine.render(template.getText(), release);
    }

    public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        if (release.getState() == State.PUBLISHED) {
            throw new IllegalStateException("Cannot update released version");
        }
        release.getCustom().put(fieldKey, newValue);
        release.snapshot();
    }

    public static void apiSubmit(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        if (release.getState() == State.DRAFT) {
            release.setState(State.REVIEW);
        } else {
            throw new IllegalStateException("Cannot submit non-draft release");
        }
    }

    public static void apiPublish(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        if (release.getState() == State.REVIEW) {
            release.setState(State.PUBLISHED);
        } else {
            throw new IllegalStateException("Cannot publish non-reviewed release");
        }
    }

    public static String apiGetState(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        return release.getState().name();
    }

    public static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release release = Store.getInstance().getReleases().get(releaseId);
        List<Integer> versionNumbers = new ArrayList<>();
        for (Version version : release.getVersions()) {
            versionNumbers.add(version.getNumber());
        }
        return versionNumbers;
    }

    public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingReleaseIds = new ArrayList<>();
        for (Map.Entry<String, Release> entry : Store.getInstance().getReleases().entrySet()) {
            Release release = entry.getValue();
            if (matchAll && release.getTags().containsAll(tags)) {
                matchingReleaseIds.add(entry.getKey());
            } else if (!matchAll && !Collections.disjoint(release.getTags(), tags)) {
                matchingReleaseIds.add(entry.getKey());
            }
        }
        return matchingReleaseIds;
    }

    static class Store {
        private static final Map<String, Template> templates = new HashMap<>();
        private static final Map<String, Release> releases = new HashMap<>();
        private static int templateSeq;
        private static int releaseSeq;

        private Store() {}

        static void reset() {
            templates.clear();
            releases.clear();
            templateSeq = 0;
            releaseSeq = 0;
        }

        static Map<String, Template> getTemplates() {
            return templates;
        }

        static Map<String, Release> getReleases() {
            return releases;
        }

        static String nextTemplateId() {
            int current = ++templateSeq;
            String templateId = "template-" + current;
            templates.put(templateId, new Template(templateId, "", ""));
            return templateId;
        }

        static String nextReleaseId() {
            int current = ++releaseSeq;
            String releaseId = "release-" + current;
            releases.put(releaseId, new Release(releaseId, "", "", "", "", "", new HashSet<>()));
            return releaseId;
        }

        static Store getInstance() {
            return new Store();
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
        private int nextVersionNumber = 1;

        Release(String id, String templateId, String headline, String body, String contact,
                String customStr, Set<String> tags) {
            this.id = id;
            this.templateId = templateId;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = new HashMap<>();
            this.tags = tags;
            this.state = State.DRAFT;
            this.versions = new ArrayList<>();
            snapshot();
        }

        String getId() {
            return id;
        }

        String getTemplateId() {
            return templateId;
        }

        String getHeadline() {
            return headline;
        }

        void setHeadline(String headline) {
            this.headline = headline;
        }

        String getBody() {
            return body;
        }

        void setBody(String body) {
            this.body = body;
        }

        String getContact() {
            return contact;
        }

        void setContact(String contact) {
            this.contact = contact;
        }

        Map<String, String> getCustom() {
            return custom;
        }

        Set<String> getTags() {
            return tags;
        }

        State getState() {
            return state;
        }

        void setState(State state) {
            this.state = state;
        }

        List<Version> getVersions() {
            return versions;
        }

        void snapshot() {
            Version version = new Version(nextVersionNumber++, headline, body, contact,
                    new HashMap<>(custom));
            versions.add(version);
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact,
                Map<String, String> customCopy) {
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

    static class Validator {
        static void validateFields(String headline, String body, String contact) {
            // Implement validation rules here
        }
    }

    static class PlaceholderEngine {
        static String render(String templateText, Release release) {
            // Implement placeholder rendering logic here
            return templateText;
        }
    }

    enum State {
        DRAFT, REVIEW, PUBLISHED
    }
}