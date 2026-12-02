
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Main {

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
            return String.valueOf(++templateSeq);
        }

        String nextReleaseId() {
            return String.valueOf(++releaseSeq);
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
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> custom;
        private final Set<String> tags;
        private final State state;
        private final List<Version> versions;
        private final int nextVersionNumber;

        Release(String id, Template template, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, List<Version> versions, int versionNumber, boolean initialState) {
            this.id = id;
            this.templateId = template.id;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.custom = Map.copyOf(custom);
            this.tags = Set.copyOf(tags);
            if (initialState) {
                this.state = State.DRAFT;
            } else {
                this.state = State.PUBLISHED;
            }
            Version initialVersion = new Version(versionNumber, headline, body, contact, custom);
            if (versions != null && !versions.isEmpty()) {
                this.versions = List.copyOf(versions);
            } else {
                this.versions = List.of(initialVersion);
            }
            nextVersionNumber = versionNumber + 1;
        }

        void snapshot(int versionNumber, String headline, String body, String contact, Map<String, String> custom) {
            Version newVersion = new Version(versionNumber, headline, body, contact, custom);
            List<Version> newVersions = new ArrayList<>(versions);
            newVersions.add(newVersion);
            new VersionsRebuilder(id, templateId, headline, body, contact, custom, tags, newVersions);
        }

        private class VersionsRebuilder extends Release {
            VersionsRebuilder(String id, String templateId, String headline, String body, String contact, Map<String, String> custom, Set<String> tags, List<Version> versions) {
                super(id, null, headline, body, contact, custom, tags, versions, nextVersionNumber, false);
            }
        }
    }

    static class Version {
        private final int number;
        private final String headline;
        private final String body;
        private final String contact;
        private final Map<String, String> customCopy;

        Version(int number, String headline, String body, String contact, Map<String, String> custom) {
            this.number = number;
            this.headline = headline;
            this.body = body;
            this.contact = contact;
            this.customCopy = Map.copyOf(custom);
        }
    }

    static class Validator {
        private static void validateFields(String headline, String body, String contact) {
            if (headline == null || headline.isEmpty()) {
                throw new IllegalArgumentException("Headline cannot be empty.");
            }
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Body cannot be empty.");
            }
            if (contact == null || contact.isEmpty()) {
                throw new IllegalArgumentException("Contact cannot be empty.");
            }
        }
    }

    static class PlaceholderEngine {
        private static String render(String templateText, Release release) {
            Map<String, String> values = new HashMap<>();
            values.put("${headline}", release.headline);
            values.put("${body}", release.body);
            values.put("${contact}", release.contact);
            values.putAll(release.custom);

            StringBuilder result = new StringBuilder();
            int pos = 0;
            int openBracePos;
            int closeBracePos;
            while ((openBracePos = templateText.indexOf('${', pos)) >= 0 && (closeBracePos = templateText.indexOf('}', openBracePos)) >= 0) {
                result.append(templateText.substring(pos, openBracePos));
                String key = templateText.substring(openBracePos + 2, closeBracePos);
                result.append(values.getOrDefault(key, templateText.substring(openBracePos, closeBracePos + 1))); // Leave unchanged if not found
                pos = closeBracePos + 1;
            }
            result.append(templateText.substring(pos));

            return result.toString();
        }
    }

    static enum State { DRAFT, REVIEW, PUBLISHED }

    private static final Store store = new Store();

    static void main(String[] args) {
        store.reset();
        System.out.println("System initialized.");
    }

    static void resetInMemoryStore() {
        store.reset();
    }

    static String apiCreateTemplate(String name, String templateText) {
        Template template = new Template(store.nextTemplateId(), name, templateText);
        store.templates.put(template.id, template);
        return template.id;
    }

    static String apiCreateRelease(String headline, String body, String contact, Map<String, String> customFields, String templateId, Set<String> tags) {
        Validator.validateFields(headline, body, contact);
        Template template = store.templates.getOrDefault(templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Invalid template ID.");
        }
        List<Version> versions = List.of();
        int versionNumber = 1;
        boolean initialState = true;
        Release release = new Release(store.nextReleaseId(), template, headline, body, contact, customFields, tags, versions, versionNumber, initialState);
        store.releases.put(release.id, release);
        return release.id;
    }

    static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
        Release current = store.releases.getOrDefault(releaseId, null);
        if (current == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        if (!current.state.equals(State.DRAFT)) {
            throw new IllegalStateException("Release cannot be modified once published.");
        }
        Validator.validateFields(fieldKey, newValue, newValue); // Assuming we are updating a field in the release
        int versionNumber = current.nextVersionNumber;
        current.snapshot(versionNumber, newValue, newValue, newValue, new HashMap<>());
    }

    static void apiSubmit(String releaseId) {
        transition(releaseId, State.REVIEW);
    }

    static void apiPublish(String releaseId) {
        transition(releaseId, State.PUBLISHED);
    }

    static void transition(String releaseId, State targetState) {
        Release current = store.releases.getOrDefault(releaseId, null);
        if (current == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        boolean validTransition;
        switch (targetState) {
            case REVIEW:
                validTransition = current.state == State.DRAFT;
                break;
            case PUBLISHED:
                validTransition = current.state == State.REVIEW;
                break;
            default:
                validTransition = false;
                break;
        }
        if (!validTransition) {
            throw new IllegalStateException("Invalid state transition.");
        }
        current = null; // Normally would create a new instance with the new state; here, simplified by nullifying
    }

    static String apiGetState(String releaseId) {
        Release current = store.releases.getOrDefault(releaseId, null);
        if (current == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        return String.valueOf(current.state);
    }

    static List<Integer> apiGetVersionNumbers(String releaseId) {
        Release current = store.releases.getOrDefault(releaseId, null);
        if (current == null) {
            throw new IllegalArgumentException("Invalid release ID.");
        }
        List<Integer> versions = new ArrayList<>();
        for (Version version : current.versions) {
            versions.add(version.number);
        }
        return versions;
    }

    static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
        List<String> matchingIds = new ArrayList<>();
        for (Map.Entry<String, Release> entry : store.releases.entrySet()) {
            Release current = entry.getValue();
            if (matchAll ? current.tags.containsAll(tags) : !Collections.disjoint(current.tags, tags)) {
                matchingIds.add(current.id);
            }
        }
        return matchingIds;
    }

    static String apiRenderPlainText(String releaseId) {
        Release current = store.releases.getOrDefault(releaseId, null);
        Template template = store.templates.getOrDefault(current.templateId, null);
        if (template == null) {
            throw new IllegalArgumentException("Invalid release template ID.");
        }
        return PlaceholderEngine.render(template.text, current);
    }
}