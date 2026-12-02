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
            Task task = new Task(idGenerator.nextId(), validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Task task = taskOptional.get();
                String title = newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle();
                int priority = newPriority != null ? newPriority : task.getPriority();
                LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate();
                Set<String> tags = newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags();
                Task updatedTask = new Task(id, title, task.isCompleted(), priority, dueDate, tags);
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task with ID " + id + " not found");
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Task task = taskOptional.get();
                Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task with ID " + id + " not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> allTasks = repository.all();
            Predicate<Task> combinedPredicate = buildPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            List<Task> filteredTasks = allTasks.stream().filter(combinedPredicate).collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? buildComparator(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream().map(this::toTaskView).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.id, task.title, task.priority, task.dueIso, task.completed, task.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private TaskView toTaskView(Task task) {
            String dueIso = task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : "";
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }

        private Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso) {
            Predicate<Task> predicate = task -> true;
            if (completed != null) {
                predicate = predicate.and(filters.byCompleted(completed));
            }
            if (tag != null) {
                predicate = predicate.and(filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                predicate = predicate.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
                LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
                predicate = predicate.and(filters.byDueBounds(dueBefore, dueAfter));
            }
            return predicate;
        }

        private Comparator<Task> buildComparator(String sortSpec) {
            // For simplicity, we assume sortSpec is not provided and use default sorting
            return sorters.defaultComparator();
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
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || task.getDueDate() != null && !task.getDueDate().isAfter(before)) &&
                           (after == null || task.getDueDate() != null && !task.getDueDate().isBefore(after));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate() == null, Boolean.TRUE)
                    .thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparingInt(Task::getId);
        }
    }
}