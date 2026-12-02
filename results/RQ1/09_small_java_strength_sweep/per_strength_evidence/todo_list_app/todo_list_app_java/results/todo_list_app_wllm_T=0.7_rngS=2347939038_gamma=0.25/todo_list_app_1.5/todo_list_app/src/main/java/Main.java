import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, no side effects
    }

    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Validator validator = new Validator();
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Validator validator = new Validator();
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = new Task(
                        task.getId(),
                        newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle(),
                        task.isCompleted(),
                        newPriority != null ? validator.validatePriority(newPriority) : task.getPriority(),
                        newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate(),
                        newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags()
                );
                repository.update(updatedTask);
            }
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            optionalTask.ifPresent(task -> {
                Task updatedTask = new Task(
                        task.getId(),
                        task.getTitle(),
                        completed,
                        task.getPriority(),
                        task.getDueDate(),
                        task.getTags()
                );
                repository.update(updatedTask);
            });
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Validator validator = new Validator();
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            List<Predicate<Task>> predicates = new ArrayList<>();
            if (completed != null) {
                predicates.add(Filters.byCompleted(completed));
            }
            if (tag != null) {
                predicates.add(Filters.byTag(validator.normalizeTags(tag)[0]));
            }
            if (minPriority != null || maxPriority != null) {
                predicates.add(Filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBefore != null || dueAfter != null) {
                predicates.add(Filters.byDueBounds(dueBefore, dueAfter));
            }
            Predicate<Task> combinedPredicate = predicates.stream().reduce(Predicate::and).orElse(task -> true);

            Comparator<Task> comparator = sortSpec != null ? Sorters.fromString(sortSpec) : Sorters.defaultComparator();

            return repository.all().stream()
                    .filter(combinedPredicate)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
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

    private static class Task {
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

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        public static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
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
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null || tags.length == 0) {
                return Collections.emptySortedSet();
            }
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase());
                }
            }
            return normalizedTags;
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag.equals(task.isCompleted());
        }

        public static Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                boolean minCheck = minP == null || priority >= minP;
                boolean maxCheck = maxP == null || priority <= maxP;
                return minCheck && maxCheck;
            };
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean beforeCheck = before == null || (dueDate != null && !dueDate.isAfter(before));
                boolean afterCheck = after == null || (dueDate != null && !dueDate.isBefore(after));
                return beforeCheck && afterCheck;
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public static Comparator<Task> fromString(String sortSpec) {
            // Implement custom sort logic based on sortSpec if needed
            // For now, we'll just use the default comparator
            return defaultComparator();
        }
    }
}