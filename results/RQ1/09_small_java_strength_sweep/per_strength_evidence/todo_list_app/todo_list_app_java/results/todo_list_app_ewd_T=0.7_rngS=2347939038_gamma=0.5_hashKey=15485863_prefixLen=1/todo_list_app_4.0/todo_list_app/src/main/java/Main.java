import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, intentionally left empty
    }

    public static final class API {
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
            Task task = validator.validateAndNormalizeTask(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task newTask = validator.validateAndNormalizeTask(newTitle, newPriority != null ? newPriority : task.getPriority(),
                                                                 newDueIso, newTags.length == 0 ? task.getTags() : newTags);
                newTask.setId(task.getId());  // Ensure ID immutability
                repository.update(newTask);
            } else {
                throw new IllegalArgumentException("Task not found");
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setCompleted(completed);
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> combinedPredicate = filters.buildPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);

            List<Task> filteredTasks = tasks.stream()
                                               .filter(combinedPredicate)
                                               .sorted(sortSpec != null ? parseSortSpec(sortSpec) : sorters.defaultComparator())
                                               .collect(Collectors.toList());

            return filteredTasks.stream()
                                .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                                                            task.getDueDate() != null ? task.getDueDate().toString() : "", task.getTagsAsString()))
                                .collect(Collectors.toList());
        }

        private Comparator<Task> parseSortSpec(String sortSpec) {
            Comparator<Task> comparator = null;

            for (String spec : sortSpec.split(",")) {
                Comparator<Task> nextComparator;
                switch (spec) {
                    case "dueDateAsc":
                        nextComparator = Comparator.comparing(Task::getDueDate, Comparator.nullsLast(LocalDate::compareTo));
                        break;
                    case "priorityDesc":
                        nextComparator = Comparator.comparingInt(Task::getPriority).reversed();
                        break;
                    case "idAsc":
                        nextComparator = Comparator.comparingInt(Task::getId);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown sort specifier");
                }
                if (comparator == null) {
                    comparator = nextComparator;
                } else {
                    comparator = comparator.thenComparing(nextComparator);
                }
            }
            return comparator;
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(task -> String.format("%d|%s|%d|%s|%b|%s", task.id, task.title, task.priority, task.dueIso, task.completed, task.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        private Task() {}

        private Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        private int getId() {
            return id;
        }

        private void setId(int id) {
            this.id = id;
        }

        private String getTitle() {
            return title;
        }

        private boolean isCompleted() {
            return completed;
        }

        private int getPriority() {
            return priority;
        }

        private LocalDate getDueDate() {
            return dueDate;
        }

        private Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        private String getTagsAsString() {
            return String.join(",", tags);
        }

        private void setCompleted(boolean completed) {
            this.completed = completed;
        }

        private Task copyWithNewAttributes(String title, int priority, LocalDate dueDate, Set<String> tags) {
            return new Task(id, title, completed, priority, dueDate, tags);
        }

        private Task withId(int id) {
            return new Task(id, title, completed, priority, dueDate, tags);
        }

        @Override
        public String toString() {
            return String.format("Task{id=%d, title='%s', completed=%b, priority=%d, dueDate=%s, tags=%s}", id, title, completed, priority, dueDate, tags);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Task task = (Task) obj;
            return id == task.id &&
                   completed == task.completed &&
                   priority == task.priority &&
                   Objects.equals(title, task.title) &&
                   Objects.equals(dueDate, task.dueDate) &&
                   Objects.equals(tags, task.tags);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, title, completed, priority, dueDate, tags);
        }

    }

    static final class TaskView {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        @Override
        public String toString() {
            return String.format("TaskView{id=%d, title='%s', completed=%b, priority=%d, dueIso='%s', tagsCsv='%s'}", id, title, completed, priority, dueIso, tagsCsv);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TaskView that = (TaskView) obj;
            return id == that.id &&
                   completed == that.completed &&
                   priority == that.priority &&
                   Objects.equals(title, that.title) &&
                   Objects.equals(dueIso, that.dueIso) &&
                   Objects.equals(tagsCsv, that.tagsCsv);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, title, completed, priority, dueIso, tagsCsv);
        }

    }

    static final class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store;

        private InMemoryRepository() {
            store = new HashMap<>();
        }

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            store.put(task.getId(), task);
            return task.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            store.put(task.getId(), task);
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

    static final class IdGenerator {
        private int next = 0;

        private IdGenerator() {}

        private int reset() {
            next = 0;
            return next;
        }

        private int nextId() {
            return ++next;
        }

    }

    static final class Filters {
        private Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;  // Ignore completion filter
            } else {
                return task -> task.isCompleted() == flag;
            }
        }

        private Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;  // Ignore tag filter
            } else {
                String normalizedTag = tag.trim().toLowerCase(Locale.US);
                return task -> task.getTags().contains(normalizedTag);
            }
        }

        private Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Predicate<Task> minPred, maxPred;
            if (minP != null) {
                minPred = task -> task.getPriority() >= minP;
            } else {
                minPred = task -> true;  // Ignore min priority
            }
            if (maxP != null) {
                maxPred = task -> task.getPriority() <= maxP;
            } else {
                maxPred = task -> true;  // Ignore max priority
            }
            return minPred.and(maxPred);
        }

        private Predicate<Task> byDueBounds(String before, String after) {
            Predicate<Task> beforePred, afterPred;
            if (before != null) {
                LocalDate date = DateTimeFormatter.ISO_LOCAL_DATE.parse(before);
                beforePred = task -> !task.getDueDate().isAfter(date);
            } else {
                beforePred = task -> true;  // Ignore before due date
            }
            if (after != null) {
                LocalDate date = DateTimeFormatter.ISO_LOCAL_DATE.parse(after);
                afterPred = task -> !task.getDueDate().isBefore(date);
            } else {
                afterPred = task -> true;  // Ignore after due date
            }
            return beforePred.and(afterPred);
        }

        private Predicate<Task> buildPredicate(Boolean completed, Integer minP, Integer maxP, String tag, String dueBefore, String dueAfter) {
            Predicate<Task> combinedPredicate = byCompleted(completed);
            combinedPredicate = combinedPredicate.and(byTag(tag));
            combinedPredicate = combinedPredicate.and(byPriorityRange(minP, maxP));

            Predicate<LocalDate> byBounds = date -> true;  // Always pass null date checks
            if (dueBefore != null) {
                LocalDate date = DateTimeFormatter.ISO_LOCAL_DATE.parse(dueBefore);
                byBounds = datePredicate -> !datePredicate.isAfter(date);
            }
            Predicate<LocalDate> byAfterBounds = date -> true;  // Always pass null date checks
            if (dueAfter != null) {
                LocalDate date = DateTimeFormatter.ISO_LOCAL_DATE.parse(dueAfter);
                byAfterBounds = datePredicate -> !datePredicate.isBefore(date);
            }

            combinedPredicate = combinedPredicate.and(task ->
                byBounds.test(Optional.ofNullable(task.getDueDate()).orElse(LocalDate.MAX)))
                                               .and(task ->
                                                   byAfterBounds.test(Optional.ofNullable(task.getDueDate()).orElse(LocalDate.MIN)));

            return combinedPredicate;
        }

    }

    static final class Sorters {
        private Comparator<Task> defaultComparator() {
            Comparator<Task> byDue = Comparator.comparing(Task::getDueDate, Comparator.nullsLast(LocalDate::compareTo));
            Comparator<Task> byPriDesc = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> byIdAsc = Comparator.comparingInt(Task::getId);

            return byDue.thenComparing(byPriDesc).thenComparing(byIdAsc);
        }

    }

    static final class Validator {
        private Task validateAndNormalizeTask(String title, int priority, String isoDateStr, String... tags) {
            title = title.strip();
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }

            priority = validatePriority(priority);

            LocalDate date = isoDateStr != null && !isoDateStr.isBlank() ? parseDateOrNull(isoDateStr) : null;

            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task(0, title, false, priority, date, normalizedTags);
        }

        private int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5 inclusive");
            }
            return priority;
        }

        private LocalDate parseDateOrNull(String dueIso) {
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException | NullPointerException e) {
                throw new IllegalArgumentException("Due date must be in the format ISO yyyy-MM-dd", e);
            }
        }

        private SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> result = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String tag : tags) {
                String normTag = tag.trim().toLowerCase(Locale.US);
                if (!normTag.isBlank()) {
                    result.add(normTag);
                }
            }
            return result;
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

}