import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateAndNormalizeTask(null, title, priority, dueIso, tags);
            int id = idGenerator.nextId();
            task.id = id;
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(RuntimeException::new);
            Task updatedTask = validator.validateAndNormalizeTask(task, newTitle, newPriority, newDueIso, newTags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(RuntimeException::new);
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, 
                                  String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> filter = Filters.byCompleted(completed)
                                                .and(Filters.byTag(tag))
                                                .and(Filters.byPriorityRange(minPriority, maxPriority))
                                                .and(Filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> sorter = sortSpec != null ? parseSorter(sortSpec) : Sorters.defaultComparator();

            return repository.all().stream()
                              .filter(filter)
                              .sorted(sorter)
                              .map(TaskView::fromTask)
                              .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                        taskView.id,
                                                        taskView.title,
                                                        taskView.priority,
                                                        taskView.dueIso == null ? "" : taskView.dueIso,
                                                        taskView.completed,
                                                        taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> parseSorter(String sortSpec) {
            // Parsing logic for custom sortSpec would go here
            // Since we don't need custom sorting in this example, we just return the default
            return Sorters.defaultComparator();
        }
    }

    public static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public int getId() { return id; }
        public String getTitle() { return title; }
        public boolean isCompleted() { return completed; }
        public int getPriority() { return priority; }
        public LocalDate getDueDate() { return dueDate; }
        public Set<String> getTags() { return tags; }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate == null ? null : dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
            this.tagsCsv = String.join(",", tags);
        }

        public static TaskView fromTask(Task task) {
            return new TaskView(task.id, task.title, task.completed, task.priority, task.dueDate, task.tags);
        }
    }

    public interface Repository {
        void reset();
        void create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task t) {
            store.put(t.getId(), t);
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            store.put(t.getId(), t);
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

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        public String normalizeTitle(String title) {
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return trimmedTitle;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date format must be yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                           .map(String::trim)
                           .map(String::toLowerCase)
                           .filter(s -> !s.isEmpty())
                           .sorted()
                           .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task validateAndNormalizeTask(Task existingTask, String title, Integer priority, 
                                                String dueIso, String... tags) {
            Task task = existingTask == null ? new Task() : existingTask;
            if (title != null) {
                task.title = normalizeTitle(title);
            }
            if (priority != null) {
                validatePriority(priority);
                task.priority = priority;
            }
            if (dueIso != null) {
                task.dueDate = parseDateOrNull(dueIso);
            }
            if (tags != null) {
                task.tags = normalizeTags(tags);
            }
            return task;
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return t -> true;
            }
            String lowerCaseTag = tag.toLowerCase().trim();
            return t -> t.getTags().contains(lowerCaseTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            if (minP == null) {
                return t -> t.getPriority() <= maxP;
            }
            if (maxP == null) {
                return t -> t.getPriority() >= minP;
            }
            return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            if (before == null) {
                return t -> t.getDueDate() != null && !t.getDueDate().isBefore(after);
            }
            if (after == null) {
                return t -> t.getDueDate() != null && !t.getDueDate().isAfter(before);
            }
            return t -> t.getDueDate() != null && !t.getDueDate().isAfter(before) && !t.getDueDate().isBefore(after);
        }
    }

    public static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                             .thenComparingInt(t -> -t.getPriority())
                             .thenComparingInt(Task::getId);
        }
    }

    public static void main(String[] args) {
        // No-op
    }
}