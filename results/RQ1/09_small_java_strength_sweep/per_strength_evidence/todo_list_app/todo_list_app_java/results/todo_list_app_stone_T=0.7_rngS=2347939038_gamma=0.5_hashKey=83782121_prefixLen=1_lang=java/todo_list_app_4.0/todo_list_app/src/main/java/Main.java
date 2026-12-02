import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Intentionally empty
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
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> tagSet = validator.normalizeTags(tags);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    dueDate,
                    tagSet
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newTagsSet = validator.normalizeTags(newTags);
            repository.findById(id)
                    .ifPresent(task -> {
                        task.setTitle(validator.normalizeTitle(newTitle));
                        task.setCompleted(false); // Resetting completion status on edit
                        task.setPriority(newPriority);
                        task.setDueDate(newDueDate);
                        task.setTags(newTagsSet);
                        repository.update(task);
                    });
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            repository.findById(id)
                    .ifPresent(task -> {
                        task.setCompleted(completed);
                        repository.update(task);
                    });
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag != null ? validator.normalizeTags(tag)[0] : null);
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(
                    dueBeforeIso != null ? LocalDate.parse(dueBeforeIso) : null,
                    dueAfterIso != null ? LocalDate.parse(dueAfterIso) : null
            );

            Comparator<Task> comparator = sortSpec != null ? Task.createComparator(sortSpec) : sorters.defaultComparator();

            return repository.all()
                    .stream()
                    .filter(byCompleted.and(byTag).and(byPriorityRange).and(byDueBounds))
                    .sorted(comparator)
                    .map(Task::toTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed,
                            Optional.ofNullable(taskView.tagsCsv).orElse("")
                    ))
                    .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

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

        public void setTitle(String title) {
            this.title = title;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }

        public TaskView toTaskView() {
            return new TaskView(
                    id,
                    title,
                    completed,
                    priority,
                    dueDate != null ? dueDate.toString() : null,
                    tags.isEmpty() ? "" : String.join(",", tags)
            );
        }

        public static Comparator<Task> createComparator(String sortSpec) {
            // Implement custom sorting based on sortSpec if needed
            return new Sorters().defaultComparator(); // Placeholder
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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
        private int currentMaxId = 0;

        @Override
        public void reset() {
            store.clear();
            currentMaxId = 0;
        }

        @Override
        public int create(Task t) {
            store.put(t.getId(), t);
            currentMaxId = Math.max(currentMaxId, t.getId());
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

    private static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        public String normalizeTitle(String title) {
            String trimmed = title.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return trimmed;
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
                return LocalDate.parse(dueIso, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd", e);
            }
        }

        public Set<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // TreeSet for sorted and deduplicated tags
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return tag == null ? task -> true : task -> task.getTags().contains(tag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            return task -> {
                int priority = task.getPriority();
                return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return false;
                }
                return (before == null || dueDate.isEqual(before) || dueDate.isBefore(before)) &&
                        (after == null || dueDate.isEqual(after) || dueDate.isAfter(after));
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()).orElse(LocalDate.MAX))
                             .thenComparing(Comparator.comparingInt(Task::getPriority).reversed())
                             .thenComparing(Task::getId);
        }
    }
}