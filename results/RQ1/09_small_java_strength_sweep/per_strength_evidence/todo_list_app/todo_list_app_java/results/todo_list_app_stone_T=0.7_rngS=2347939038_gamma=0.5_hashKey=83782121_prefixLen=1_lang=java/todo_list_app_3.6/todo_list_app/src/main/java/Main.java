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
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newPriority != null) {
                validator.validatePriority(newPriority);
            }
            LocalDate newDueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
            Set<String> newTagsSet = newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags();

            Task updatedTask = new Task(
                    id,
                    newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle(),
                    existingTask.isCompleted(),
                    newPriority != null ? newPriority : existingTask.getPriority(),
                    newDueDate,
                    newTagsSet
            );

            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(
                    id,
                    existingTask.getTitle(),
                    completed,
                    existingTask.getPriority(),
                    existingTask.getDueDate(),
                    existingTask.getTags()
            );
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();

            Predicate<Task> combinedFilter = tasks.stream()
                    .map(task -> filters.byCompleted(completed)
                            .and(filters.byTag(tag))
                            .and(filters.byPriorityRange(minPriority, maxPriority))
                            .and(filters.byDueBounds(
                                    dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                                    dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null
                            )))
                    .reduce(Predicate::and)
                    .orElse(t -> true);

            List<Task> filteredTasks = tasks.stream()
                    .filter(combinedFilter)
                    .sorted(sortSpec != null ? getComparator(sortSpec) : sorters.defaultComparator())
                    .collect(Collectors.toList());

            return filteredTasks.stream()
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                            String.join(",", task.getTags()))
                    ).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.id,
                            task.title,
                            task.priority,
                            Optional.ofNullable(task.dueIso).orElse(""),
                            task.completed,
                            Optional.ofNullable(task.tagsCsv).orElse("")))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> getComparator(String sortSpec) {
            // For simplicity, assume the sortSpec is correctly formed
            return Arrays.stream(sortSpec.split(","))
                    .map(field -> {
                        switch (field.trim().toLowerCase()) {
                            case "dueasc":
                                return Comparator.comparing((Task task) -> task.getDueDate()).thenComparing(task -> -task.getPriority()).thenComparing(Task::getId);
                            case "duedesc":
                                return Comparator.comparing((Task task) -> task.getDueDate()).reversed().thenComparing(task -> -task.getPriority()).thenComparing(Task::getId);
                            case "priorityasc":
                                return Comparator.comparingInt(Task::getPriority).thenComparing(Task::getId);
                            case "prioritydesc":
                                return Comparator.comparingInt(Task::getPriority).reversed().thenComparing(Task::getId);
                            case "idasc":
                                return Comparator.comparingInt(Task::getId);
                            case "iddesc":
                                return Comparator.comparingInt(Task::getId).reversed();
                            default:
                                throw new IllegalArgumentException("Invalid sort field: " + field);
                        }
                    })
                    .reduce(Comparator::thenComparing)
                    .orElse(sorters.defaultComparator());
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
            if (!store.containsKey(t.getId())) {
                throw new IllegalArgumentException("Task not found");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task not found");
            }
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
        private static final String TAG_REGEX = "[a-zA-Z]+";

        public String normalizeTitle(String title) {
            String trimmed = title == null ? "" : title.trim();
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
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(tag -> tag == null ? "" : tag.trim().toLowerCase())
                    .filter(tag -> !tag.isEmpty())
                    .distinct()
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return flag ? Task::isCompleted : t -> !t.isCompleted();
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            int finalMinP = minP != null ? minP : Integer.MIN_VALUE;
            int finalMaxP = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= finalMinP && t.getPriority() <= finalMaxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> {
                LocalDate dueDate = t.getDueDate();
                if (dueDate == null) {
                    return true;
                }
                boolean beforeCondition = before == null || dueDate.isEqual(before) || dueDate.isBefore(before);
                boolean afterCondition = after == null || dueDate.isEqual(after) || dueDate.isAfter(after);
                return beforeCondition && afterCondition;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate()).thenComparing(task -> -task.getPriority()).thenComparing(Task::getId);
        }
    }
}