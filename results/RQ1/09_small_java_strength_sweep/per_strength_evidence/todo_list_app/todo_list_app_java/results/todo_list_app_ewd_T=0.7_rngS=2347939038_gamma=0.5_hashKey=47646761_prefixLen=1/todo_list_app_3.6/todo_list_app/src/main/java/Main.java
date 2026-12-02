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
            Comparator<Task> comparator = null;
            for (String field : sortSpec.split(",")) {
                field = field.strip();
                if (sortFields.containsKey(field)) {
                    Comparator<Task> nextComp = Comparator.comparing((Function<Task, Comparable>) sortFields.get(field));
                    if ("due".equals(field) || "title".equals(field) || "id".equals(field)) {
                        nextComp = nextComp.thenComparing(Comparator.nullsLast(Comparator.naturalOrder()));
                    }
                    if (field.charAt(0) == '-') {
                        nextComp = nextComp.reversed();
                    }
                    comparator = comparator == null ? nextComp : comparator.thenComparing(nextComp);
                }
            }
            return comparator;
        }

        private Function<Task, TaskView> taskToTaskView() {
            return t -> new TaskView(
                    t.getId(),
                    t.getTitle(),
                    t.isCompleted(),
                    t.getPriority(),
                    t.getDueDate() == null ? null : DateTimeFormatter.ISO_LOCAL_DATE.format(t.getDueDate()),
                    String.join(",", t.getTags()));
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView taskView : tasks) {
                sb.append(taskView.id)
                        .append("|").append(taskView.title)
                        .append("|").append(taskView.priority)
                        .append("|").append(Optional.ofNullable(taskView.dueIso).orElse(""))
                        .append("|").append(taskView.completed ? "true" : "false")
                        .append("|").append(taskView.tagsCsv).append("\n");
            }
            return sb.toString().stripTrailing();
        }
    }

    static class Task {

        private final int id;
        private String title;
        private boolean completed;
        private int priority;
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

        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;
    }

    static interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {

        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task t) {
            int id = t.getId();
            if (store.containsKey(id)) {
                throw new IllegalArgumentException("Task with id " + id + " already exists.");
            }
            store.put(id, t);
            return id;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            int id = t.getId();
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            store.put(id, t);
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

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date format for dueIso: " + dueIso);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return new TreeSet<>();
            return Arrays.stream(tags)
                    .filter(Objects::nonNull)
                    .map(s -> s.trim().toLowerCase())
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }

        String normalizeTitle(String title) {
            if (title == null) throw new IllegalArgumentException("Title cannot be null.");
            title = title.trim();
            if (title.isEmpty()) throw new IllegalArgumentException("Title cannot be blank.");
            return title;
        }
    }

    static class Filters {

        Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) return null;
            return t -> t.isCompleted() == flag;
        }

        Predicate<Task> byTag(String tag) {
            if (tag == null) return null;
            tag = tag.strip();
            if (tag.isEmpty()) return null;
            tag = tag.toLowerCase();
            return t -> t.getTags().contains(tag);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP != null && maxP != null) return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
            if (minP != null) return t -> t.getPriority() >= minP;
            if (maxP != null) return t -> t.getPriority() <= maxP;
            return null;
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before != null && after != null) return t -> (t.getDueDate() == null || (before.isAfter(t.getDueDate()) || before.equals(t.getDueDate())))
                                                                && (t.getDueDate() == null || (after.isBefore(t.getDueDate()) || after.equals(t.getDueDate())));
            if (before != null) return t -> t.getDueDate() == null || (before.isAfter(t.getDueDate()) || before.equals(t.getDueDate()));
            if (after != null) return t -> t.getDueDate() == null || (after.isBefore(t.getDueDate()) || after.equals(t.getDueDate()));
            return null;
        }
    }

    static class Sorters {

        Comparator<Task> defaultComparator() {
            return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task t) -> -t.getPriority())  // Reverse order for descending
                    .thenComparing(Task::getId);
        }
    }

    public static void main(String[] args) {
        // Entry point intentionally kept minimal
    }
}