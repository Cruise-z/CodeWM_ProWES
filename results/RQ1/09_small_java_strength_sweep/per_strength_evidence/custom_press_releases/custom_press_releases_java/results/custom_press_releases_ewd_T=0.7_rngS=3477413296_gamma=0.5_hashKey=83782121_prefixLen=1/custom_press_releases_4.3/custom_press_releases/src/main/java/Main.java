import java.util.*;
import java.util.stream.Collectors;

class Main {

  public static final String DEFAULT_TEMPLATE_ID = "tmpl_";
  public static final String DEFAULT_RELEASE_ID = "rel_";
  public static final String DEFAULT_VERSION_PREFIX = "v";

  public static Store store = new Store();

  public static void main(String[] args) {
    resetInMemoryStore();
  }

  public static void resetInMemoryStore() {
    store = new Store();
  }

  public static String apiCreateTemplate(String name, String templateText) {
    String templateId = store.nextTemplateId();
    Template template = new Template(templateId, name, templateText);
    store.templates.put(templateId, template);
    return templateId;
  }

  public static String apiCreateRelease(
          String headline,
          String body,
          String contact,
          Map<String, String> customFields,
          String templateId,
          Set<String> tags) {
    Validator.validateFields(headline, body, contact);
    String releaseId = store.nextReleaseId();
    Release release = new Release(releaseId, templateId, headline, body, contact, customFields, tags);
    release.snapshot();
    store.releases.put(releaseId, release);
    return releaseId;
  }

  public static String apiRenderPlainText(String releaseId) {
    Release release = store.releases.get(releaseId);
    if (release == null) {
      throw new IllegalArgumentException("Release not found.");
    }
    Template template = store.templates.get(release.templateId);
    if (template == null) {
      throw new IllegalArgumentException("Template not found.");
    }
    return PlaceholderEngine.render(template.text, release);
  }

  public static void apiUpdateField(String releaseId, String fieldKey, String newValue) {
    Release release = store.releases.get(releaseId);
    if (release == null) {
      throw new IllegalArgumentException("Release not found.");
    }
    if (!State.DRAFT.equals(release.state) && !State.REVIEW.equals(release.state)) {
      throw new IllegalStateException("Cannot update in current state");
    }
    release.custom.put(fieldKey, newValue);
    Validator.validateFields(release.headline, release.body, release.contact);
    release.snapshot();
  }

  public static void apiSubmit(String releaseId) {
    Release release = store.releases.get(releaseId);
    if (release == null) {
      throw new IllegalArgumentException("Release not found.");
    }
    if (!State.DRAFT.equals(release.state)) {
      throw new IllegalStateException("Invalid transition from " + release.state + " to REVIEW");
    }
    release.state = State.REVIEW;
  }

  public static void apiPublish(String releaseId) {
    Release release = store.releases.get(releaseId);
    if (release == null) {
      throw new IllegalArgumentException("Release not found.");
    }
    if (!State.REVIEW.equals(release.state)) {
      throw new IllegalStateException("Invalid transition from " + release.state + " to PUBLISHED");
    }
    release.state = State.PUBLISHED;
  }

  public static String apiGetState(String releaseId) {
    Release release = store.releases.get(releaseId);
    if (release == null) {
      throw new IllegalArgumentException("Release not found.");
    }
    return release.state.name();
  }

  public static List<Integer> apiGetVersionNumbers(String releaseId) {
    Release release = store.releases.get(releaseId);
    if (release == null) {
      throw new IllegalArgumentException("Release not found.");
    }
    return release.versions.stream().map(version -> version.number).collect(Collectors.toList());
  }

  public static List<String> apiSearchByAudience(Set<String> tags, boolean matchAll) {
    if (matchAll) {
      return store.releases.entrySet().stream()
              .filter(e -> e.getValue().tags.containsAll(tags))
              .map(Map.Entry::getKey)
              .sorted()
              .collect(Collectors.toList());
    } else {
      return store.releases.entrySet().stream()
              .filter(e -> e.getValue().tags.stream().anyMatch(tags::contains))
              .map(Map.Entry::getKey)
              .sorted()
              .collect(Collectors.toList());
    }
  }


  // Inner classes
  enum State {
    DRAFT,
    REVIEW,
    PUBLISHED
  }

  // Store holds all data in memory
  public static class Store {
    int templateSeq = 0;
    int releaseSeq = 0;
    Map<String, Template> templates = new HashMap<>();
    Map<String, Release> releases = new HashMap<>();

    public void reset() {
      templates.clear();
      releases.clear();
      templateSeq = 0;
      releaseSeq = 0;
    }

    public String nextTemplateId() {
      ++templateSeq;
      return String.format("%s%05d", DEFAULT_TEMPLATE_ID, templateSeq);
    }

    public String nextReleaseId() {
      ++releaseSeq;
      return String.format("%s%05d", DEFAULT_RELEASE_ID, releaseSeq);
    }
  }

  // Represents a press release template
  public static class Template {
    String id;
    String name;
    String text;

    public Template(String id, String name, String text) {
      this.id = Objects.requireNonNullElse(id, "");
      this.name = Objects.requireNonNullElse(name, "");
      this.text = Objects.requireNonNullElse(text, "");
    }
  }

  // Represents a press release instance linked with Template and holds multiple Versions
  public static class Release {
    String id;
    String templateId;
    String headline;
    String body;
    String contact;
    Map<String, String> custom;
    Set<String> tags;
    State state = State.DRAFT;
    int nextVersionNumber = 1;
    List<Version> versions;

    public Release(
            String id, String templateId, String headline, String body, String contact,
            Map<String, String> customFields, Set<String> tags) {
      this.id = Objects.requireNonNullElse(id, "");
      this.templateId = Objects.requireNonNullElse(templateId, "");
      this.headline = Objects.requireNonNullElse(headline, "");
      this.body = Objects.requireNonNullElse(body, "");
      this.contact = Objects.requireNonNullElse(contact, "");
      this.custom = customFields != null ? customFields : Collections.emptyMap();
      this.tags = tags != null ? tags : Collections.emptySet();
      this.versions = new ArrayList<>();
    }

    public void snapshot() {
      Map<String, String> customCopy = new HashMap<>(this.custom);
      versions.add(
              new Version(nextVersionNumber++, this.headline, this.body, this.contact, customCopy));
    }
  }

  // Represents a snapshot of press release details at a point
  public static class Version {
    int number;
    String headline;
    String body;
    String contact;
    Map<String, String> customCopy;

    public Version(int number, String headline, String body, String contact, Map<String, String> customCopy) {
      this.number = number;
      this.headline = Objects.requireNonNullElse(headline, "");
      this.body = Objects.requireNonNullElse(body, "");
      this.contact = Objects.requireNonNullElse(contact, "");
      this.customCopy = customCopy != null ? customCopy : Collections.emptyMap();
    }
  }


  // Validates the headline, body, and contact information
  public static class Validator {
    public static void validateFields(String headline, String body, String contact) {
      if (headline == null || headline.length() < 5) {
        throw new IllegalArgumentException("Headline too short");
      }
      if (body == null || body.length() < 100) {
        throw new IllegalArgumentException("Body too short");
      }
      if (contact == null) {
        throw new IllegalArgumentException("Contact information missing");
      }
    }
  }


  // Handles placeholder substitution
  public static class PlaceholderEngine {
    public static String render(String templateText, Release release) {
      Map<String, String> fields = new HashMap<>();
      fields.put("HEADLINE", release.headline);
      fields.put("BODY", release.body);
      fields.put("CONTACT", release.contact);
      fields.putAll(release.custom);

      for (Map.Entry<String, String> entry : fields.entrySet()) {
        String key = "${" + entry.getKey() + "}";
        String value = entry.getValue();
        if (templateText != null) {
          templateText = templateText.replace(key, value);
        }
      }
      return templateText;
    }
  }
}