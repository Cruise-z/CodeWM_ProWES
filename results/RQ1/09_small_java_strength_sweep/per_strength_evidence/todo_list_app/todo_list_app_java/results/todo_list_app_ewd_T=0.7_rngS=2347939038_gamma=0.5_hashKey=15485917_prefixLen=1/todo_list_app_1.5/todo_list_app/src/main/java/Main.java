import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Entry point does nothing, just returns
    }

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
            Task task = validator.validateAndNormalizeTask(
                idGenerator.nextId(), title, priority, dueIso, tags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(
                id, 
                newTitle != null ? newTitle : existingTask.getTitle(),
                newPriority != null ? newPriority : existingTask.getPriority(),
                newDueIso != null ? newDueIso : existingTask.getDueDate().toString(),
                newTags.length > 0 ? newTags : existingTask.getTags().toArray(new String[0])
            );
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(
                task.getId(),
                task.getTitle(),
                completed,
                task.getPriority(),
                task.getDueDate(),
                task.getTags()
            );
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, 
                                  String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> predicate = filters.byCompleted(completed)
                .and(filters.byTag(tag))
                .and(filters.byPriorityRange(minPriority, maxPriority))
                .and(filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> comparator = sortSpec != null ? 
                new Comparator<Task>() {
                    @Override
                    public int compare(Task t1, Task t2) {
                        throw new UnsupportedOperationException("Custom sort spec not implemented");
                    }
                } : sorters.defaultComparator();

            return repository.all().stream()
                .filter(predicate)
                .sorted(comparator)
                .map(TaskView::from)
                .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                    taskView.id,
                    taskView.title,
                    taskView.priority,
                    taskView.dueIso != null ? taskView.dueIso : "",
                    taskView.completed,
                    taskView.tagsCsv))
                .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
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

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = String.join(",", tags);
        }

        public static TaskView from(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, task.getTags());
        }
    }

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task t) {
            store.put(t.getId(), t);
            return t.getId();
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
        private final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalizeTask(int id, String title, int priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task(id, normalizedTitle, false, priority, dueDate, normalizedTags);
        }

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            String normalizedTag = tag.toLowerCase().trim();
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            if (minP != null && maxP != null && minP > maxP) {
                throw new IllegalArgumentException("minPriority cannot be greater than maxPriority");
            }
            return t -> {
                int priority = t.getPriority();
                return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> {
                LocalDate dueDate = t.getDueDate();
                if (dueDate == null) {
                    return false;
                }
                return (before == null || dueDate.isBefore(before.plusDays(1))) && 
                       (after == null || dueDate.isAfter(after.minusDays(1)));
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingInt(t -> -t.getPriority())
                .thenComparingInt(Task::getId);
        }
    }
}