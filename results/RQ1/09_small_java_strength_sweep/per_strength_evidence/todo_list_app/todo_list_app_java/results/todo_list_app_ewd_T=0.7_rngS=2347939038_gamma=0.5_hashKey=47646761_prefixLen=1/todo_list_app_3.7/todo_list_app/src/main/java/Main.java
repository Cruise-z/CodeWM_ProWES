import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    static class API {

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
            int id = idGenerator.nextId();
            Task task = new Task(id, validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isEmpty()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.priority = newPriority;
            }
            if (newTitle != null) {
                task.title = validator.normalizeTitle(newTitle);
            }
            if (newDueIso != null) {
                task.dueDate = validator.parseDateOrNull(newDueIso);
            }
            if (newTags != null) {
                task.tags = validator.normalizeTags(newTags);
            }
            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isEmpty()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Comparator<Task> comparator = Objects.requireNonNullElseGet(sortSpecToComparator(sortSpec), sorters::defaultComparator);

            Predicate<Task> byCompletedFlag = Objects.requireNonNullElseGet(
                    filters.byCompleted(completed), t -> true);
            Predicate<Task> byTagFilter = Objects.requireNonNullElseGet(
                    filters.byTag(tag), t -> true);
            Predicate<Task> byPriorityFilter = Objects.requireNonNullElseGet(
                    filters.byPriorityRange(minPriority, maxPriority), t -> true);
            Predicate<Task> byDueBoundsFilter = Objects.requireNonNullElseGet(
                    filters.byDueBounds(dueBefore, dueAfter), t -> true);

            return repository.all().stream()
                    .filter(byCompletedFlag.and(byTagFilter).and(byPriorityFilter).and(byDueBoundsFilter))
                    .sorted(comparator)
                    .map(taskToTaskView())
                    .collect(Collectors.toList());
        }

        private Comparator<Task> sortSpecToComparator(String sortSpec) {
            // Assuming sortSpec is in the form of "due,completed,priority,id"
            if (sortSpec == null) return null;
            Map<String, Function<Task, ?>> sortFields = Map.of(
                    "due", Task::getDueDate,
                    "priority", Task::getPriority,
                    "id", Task::getId,
                    "title", Task::getTitle,
                    "completed", Task::isCompleted);
            Comparator<Task> overallComparator = null;
            for (String field : sortSpec.split(",")) {
                boolean reverseOrder = field.startsWith("-");
                String fieldName = field.startsWith("-") ? field.substring(1) : field;
                Comparator<Task> fieldComparator = Comparator.comparing((Function<Task, ?>) sortFields.get(fieldName));
                fieldComparator = reverseOrder ? fieldComparator.reversed() : fieldComparator;
                overallComparator = overallComparator == null ? fieldComparator : overallComparator.thenComparing(fieldComparator);
            }
            return overallComparator;
        }

        private Function<Task, TaskView> taskToTaskView() {
            return task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                    task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                    String.join(",", task.getTags()));
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView ->
                            String.join("|", Arrays.asList(
                                    String.valueOf(taskView.id),
                                    taskView.title,
                                    String.valueOf(taskView.priority),
                                    taskView.dueIso,
                                    String.valueOf(taskView.completed),
                                    taskView.tagsCsv
                            )
                    ))
                    .collect(Collectors.joining("\n"));
        }
    }

    static class Task {

        private final int id;
        private String title;
        private boolean completed;
        private final int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        int getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        boolean isCompleted() {
            return completed;
        }

        int getPriority() {
            return priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        Set<String> getTags() {
            return tags;
        }
    }

    static class TaskView {

        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    static interface Repository {

        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {

        private final Map<Integer, Task> store;

        InMemoryRepository() {
            this.store = new HashMap<>();
        }

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            int taskId = task.getId();
            store.put(taskId, task);
            return taskId;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            int taskId = task.getId();
            if (!store.containsKey(taskId)) {
                throw new IllegalArgumentException("Task with id " + taskId + " does not exist.");
            }
            store.put(taskId, task);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    static class IdGenerator {

        private int next = 1;

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    static class Validator {

        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        String normalizeTitle(String title) {
            if (title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty or blank");
            }
            return title.trim();
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format for dueIso: " + dueIso, e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return new TreeSet<>();
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalTag = Optional.ofNullable(tag).orElse("").trim().toLowerCase(Locale.US);
                if (!normalTag.isBlank()) {
                    normalizedTags.add(normalTag);
                }
            }
            return normalizedTags;
        }
    }

    static class Filters {

        Predicate<Task> byCompleted(Boolean completedFlag) {
            if (completedFlag == null) return null;
            return t -> t.isCompleted() == completedFlag;
        }

        Predicate<Task> byTag(String tag) {
            if (tag == null) return null;
            tag = tag.toLowerCase(Locale.US);
            return t -> t.getTags().stream().anyMatch(tag::equals);
        }

        Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            if (minPriority == null && maxPriority == null) return null;
            int finalMin = minPriority != null ? minPriority : Integer.MIN_VALUE;
            int finalMax = maxPriority != null ? maxPriority : Integer.MAX_VALUE;
            if (finalMin > finalMax) {
                throw new IllegalArgumentException("Minimum priority must be less than maximum priority.");
            }
            return t -> t.getPriority() >= finalMin && t.getPriority() <= finalMax;
        }

        Predicate<Task> byDueBounds(LocalDate dueBefore, LocalDate dueAfter) {
            if (dueBefore == null && dueAfter == null) return null;
            if (dueBefore != null && dueAfter != null && dueBefore.isBefore(dueAfter)) {
                throw new IllegalArgumentException("DueAfter must be earlier than or equal to DueBefore.");
            }
            return t -> (dueAfter == null || !t.dueDate.isBefore(dueAfter)) &&
                        (dueBefore == null || !t.dueDate.isAfter(dueBefore));
        }
    }

    static class Sorters {

        Comparator<Task> defaultComparator() {
            Comparator<Task> dueDateComparator = Comparator.comparing((Task t) -> t.getDueDate() == null ? LocalDate.MAX : t.getDueDate());
            Comparator<Task> priorityComparator = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> idComparator = Comparator.comparingInt(Task::getId);
            return dueDateComparator.thenComparing(priorityComparator).thenComparing(idComparator);
        }
    }

    static void main(String[] args) {
        // Thin runtime entry point, does nothing except initialize.
        // API is exposed statically through Main.API class.
        API.reset();
    }
}