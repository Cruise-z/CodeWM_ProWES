import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

## src/main/java/Main.java
public class Main {

  private Main() {}

  public static void main(String[] args) {}

  public static class API {
    private final Repository repository = new InMemoryRepository();
    private final IdGenerator idGenerator = new IdGenerator();
    private final Validator validator = new Validator();
    private final Filters filters = new Filters();
    private final Sorters sorters = new Sorters();

    public void reset() {
      repository.reset();
      idGenerator.reset();
    }

    public int create(String title, int priority, String dueIso, String... tags) {
      validator.validatePriority(priority);
      LocalDate dueDate = validator.parseDateOrNull(dueIso);
      Set<String> normalizedTags = validator.normalizeTags(tags);
      Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
      return repository.create(task);
    }

    public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
      validator.validatePriority(Objects.requireNonNullElse(newPriority, -1));
      LocalDate dueDate = newDueIso == null ? null : validator.parseDateOrNull(newDueIso);
      Set<String> normalizedTags = newTags == null ? Set.of() : validator.normalizeTags(newTags);
      repository.findById(id).ifPresentOrElse(
          task -> {
            Task updatedTask = new Task(id,
                Objects.requireNonNullElse(newTitle, task.title),
                task.completed,
                Objects.requireNonNullElse(newPriority, task.priority),
                dueDate,
                normalizedTags.isEmpty() ? task.tags : normalizedTags);
            repository.update(updatedTask);
          }, () -> {
            throw new IllegalArgumentException("Task with id " + id + " not found");
          }
      );
    }

    public void delete(int id) {
      repository.delete(id);
    }

    public void setCompleted(int id, boolean completed) {
      repository.findById(id).ifPresentOrElse(
          task -> {
            Task updatedTask = new Task(id, task.title, completed, task.priority, task.dueDate, task.tags);
            repository.update(updatedTask);
          }, () -> {
            throw new IllegalArgumentException("Task with id " + id + " not found");
          }
      );
    }

    public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso,
                                 String dueAfterIso, String sortSpec) {
      Predicate<Task> completedPredicate = completed == null ? t -> true : filters.byCompleted(completed);
      Predicate<Task> priorityPredicate = minPriority == null && maxPriority == null ?
          t -> true : filters.byPriorityRange(minPriority, maxPriority);
      Predicate<Task> tagPredicate = tag == null ? t -> true : filters.byTag(tag);
      Predicate<Task> duePredicate = dueBeforeIso == null && dueAfterIso == null ?
          t -> true : filters.byDueBounds(
          dueBeforeIso == null ? null : validator.parseDateOrNull(dueBeforeIso),
          dueAfterIso == null ? null : validator.parseDateOrNull(dueAfterIso)
      );

      Predicate<Task> combinedPredicate = completedPredicate.and(priorityPredicate).and(tagPredicate).and(duePredicate);

      Comparator<Task> comparator = sortSpec == null ? sorters.defaultComparator() :
          Comparator.comparing((Task t) -> t.id);

      return repository.all().stream()
          .filter(combinedPredicate)
          .sorted(comparator)
          .map(task -> new TaskView(task.id, task.title, task.completed, task.priority,
                  task.dueDate, task.tags))
          .collect(Collectors.toList());
    }

    public String summarize(List<TaskView> tasks) {
      return tasks.stream()
          .map(task -> String.format("%d|%s|%d|%s|%b|%s",
              task.id, task.title, task.priority,
              task.dueIso == null ? "" : task.dueIso,
              task.completed, task.tagsCsv == null ? "" : task.tagsCsv))
          .collect(Collectors.joining("\n"));
    }
  }

  private interface Repository {
    void reset();
    int create(Task t);
    Optional<Task> findById(int id);
    void update(Task t);
    void delete(int id);
    List<Task> all();
  }

  private static class InMemoryRepository implements Repository {
    private final Map<Integer, Task> store = new HashMap<>();

    @Override
    public void reset() {
      store.clear();
    }

    @Override
    public int create(Task t) {
      store.put(t.id, t);
      return t.id;
    }

    @Override
    public Optional<Task> findById(int id) {
      return Optional.ofNullable(store.get(id));
    }

    @Override
    public void update(Task t) {
      store.put(t.id, t);
    }

    @Override
    public void delete(int id) {
      store.remove(id);
    }

    @Override
    public List<Task> all() {
      return new ArrayList<>(store.values());
    }
  }

  private static class IdGenerator {
    private int next = 0;

    void reset() {
      next = 0;
    }

    int nextId() {
      return ++next;
    }
  }

  private static class Validator {
    DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_DATE;

    String normalizeTitle(String title) {
      return title.trim();
    }

    void validatePriority(int priority) {
      if (priority < 1 || priority > 5) {
        throw new IllegalArgumentException("Priority must be between 1 and 5");
      }
    }

    LocalDate parseDateOrNull(String iso) {
      return iso == null ? null : LocalDate.parse(iso, dateFormatter);
    }

    Set<String> normalizeTags(String... tags) {
      TreeSet<String> normalizedTags = new TreeSet<>();
      for (String tag : tags) {
        String trimmedTag = tag.trim().toLowerCase();
        if (!trimmedTag.isBlank()) {
          normalizedTags.add(trimmedTag);
        }
      }
      return normalizedTags;
    }
  }

  private static class Filters {
    Predicate<Task> byCompleted(Boolean flag) {
      return t -> t.completed.equals(flag);
    }

    Predicate<Task> byTag(String tag) {
      return t -> t.getTags().contains(tag.toLowerCase());
    }

    Predicate<Task> byPriorityRange(Integer min, Integer max) {
      return t -> t.priority >= min && t.priority <= max;
    }

    Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
      return t -> {
        if (before != null && t.getDueDate() != null && t.getDueDate().isAfter(before)) {
          return false;
        }
        if (after != null && t.getDueDate() != null && t.getDueDate().isBefore(after)) {
          return false;
        }
        return true;
      };
    }
  }

  private static class Sorters {
    Comparator<Task> defaultComparator() {
      return Comparator
          .comparing((Task t) -> t.dueDate, Comparator.nullsLast(Comparator.naturalOrder()))
          .thenComparingInt(task -> -task.priority)
          .thenComparingInt(task -> task.id);
    }
  }

  private static class Task {
    private final int id;
    private final String title;
    private final boolean completed;
    private final int priority;
    private final LocalDate dueDate;
    private final Set<String> tags;

    Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
      this.id = id;
      this.title = Objects.requireNonNull(title).strip();
      this.completed = completed;
      this.priority = priority;
      this.dueDate = dueDate;
      this.tags = Objects.requireNonNull(tags);
    }

    public int getId() {
      return id;
    }

    public String getTitle() {
      return title;
    }

    public boolean isCompleted() {
      return completed;
    }

    public int getPriority() {
      return priority;
    }

    public LocalDate getDueDate() {
      return dueDate;
    }

    public Set<String> getTags() {
      return tags;
    }
  }

  private static class TaskView {
    private final int id;
    private final String title;
    private final boolean completed;
    private final int priority;
    private final String dueIso;
    private final String tagsCsv;

    TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
      this.id = id;
      this.title = Objects.requireNonNull(title).strip();
      this.completed = completed;
      this.priority = priority;
      this.dueIso = dueDate == null ? "" : dueDate.format(DateTimeFormatter.ISO_DATE);
      this.tagsCsv = tags.stream().sorted().collect(Collectors.joining(","));
    }
  }
}