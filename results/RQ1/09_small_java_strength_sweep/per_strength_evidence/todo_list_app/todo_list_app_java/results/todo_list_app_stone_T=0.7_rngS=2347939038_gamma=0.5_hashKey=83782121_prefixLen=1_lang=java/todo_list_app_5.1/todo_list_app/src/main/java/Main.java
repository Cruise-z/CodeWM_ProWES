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
            String normalizedTitle = validator.normalizeTitle(title);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(
                    idGenerator.nextId(),
                    normalizedTitle,
                    false,
                    priority,
                    dueDate,
                    normalizedTags
            );

            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            String normalizedTitle = validator.normalizeTitle(newTitle);
            SortedSet<String> normalizedTags = validator.normalizeTags(newTags);

            repository.findById(id)
                    .ifPresent(task -> {
                        task.setTitle(normalizedTitle);
                        task.setCompleted(false); // Reset to false unless explicitly set again
                        task.setPriority(newPriority);
                        task.setDueDate(newDueDate);
                        task.setTags(normalizedTags);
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

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                     String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = Objects.isNull(completed) ?
                    task -> true : filters.byCompleted(completed);
            Predicate<Task> byTag = Objects.isNull(tag) ?
                    task -> true : filters.byTag(tag);
            Predicate<Task> byPriorityRange = Objects.isNull(minPriority) || Objects.isNull(maxPriority) ?
                    task -> true : filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = Objects.isNull(dueBeforeIso) && Objects.isNull(dueAfterIso) ?
                    task -> true : filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
                    );
            Comparator<Task> comparator = Objects.isNull(sortSpec) ?
                    sorters.defaultComparator() : Comparator.comparing((Function<Task, Comparable>) task -> null);

            return repository.all()
                    .stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriorityRange)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            Optional.ofNullable(task.getDueDate()).map(date -> date.format(DateTimeFormatter.ISO_LOCAL_DATE)).orElse(null),
                            String.join(",", task.getTags()))
                    )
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

    static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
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

        public void setTitle(String title) {
            this.title = title;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public void setTags(SortedSet<String> tags) {
            this.tags = tags;
        }
    }

    static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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

    static class InMemoryRepository implements Repository {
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
            currentMaxId = Math.max(currentMaxId, t.getId()) + 1;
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

    static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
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
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid dueDate format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .distinct()
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (before != null && dueDate.isAfter(before)) {
                    return false;
                }
                if (after != null && dueDate.isBefore(after)) {
                    return false;
                }
                return true;
            };
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Function<Task, Comparable>) Task::getDueDate, Comparator.nullsLast(Comparable::compareTo))
                             .thenComparing((Function<Task, Comparable>) Task::getPriority).reversed()
                             .thenComparing(Task::getId);
        }
    }
}