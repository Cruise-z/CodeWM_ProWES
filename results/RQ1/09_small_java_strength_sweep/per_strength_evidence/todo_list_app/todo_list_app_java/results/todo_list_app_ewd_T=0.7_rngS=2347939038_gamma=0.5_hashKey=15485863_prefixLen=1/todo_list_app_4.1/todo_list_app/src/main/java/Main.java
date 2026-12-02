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

        private Task cloneAndModify(String title, int priority, LocalDate dueDate, Set<String> tags) {
            return new Task(id, title != null ? title : this.title, completed, priority != 0 ? priority : this.priority,
                           dueDate != null ? dueDate : this.dueDate, tags != null ? tags : new HashSet<>(this.tags));
        }

        static Builder builder() {
            return new Builder();
        }

        static final class Builder {
            private int id = -1;
            private String title;
            private boolean completed = false;
            private int priority;
            private LocalDate dueDate = null;
            private Set<String> tags = new HashSet<>();

            private Builder() {}

            Builder id(int id) {
                this.id = id;
                return this;
            }

            Builder title(String title) {
                this.title = title;
                return this;
            }

            Builder completed(boolean completed) {
                this.completed = completed;
                return this;
            }

            Builder priority(int priority) {
                this.priority = priority;
                return this;
            }

            Builder dueDate(LocalDate date) {
                this.dueDate = date;
                return this;
            }

            Builder tags(Set<String> tags) {
                this.tags.addAll(tags);
                return this;
            }

            Task build() {
                if (id <= 0 || title == null || tags.isEmpty()) {
                    throw new IllegalStateException("Task must be initialized with valid data.");
                }
                return new Task(id, title, completed, priority, dueDate, tags);
            }
        }

    }

    static final class TaskView {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        private TaskView() {}

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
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

    static final class InMemoryRepository implements Repository {
        private Map<Integer, Task> store;

        private InMemoryRepository() {
            reset();
        }

        @Override
        public void reset() {
            store = new HashMap<>();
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
        private int next = 1;

        private IdGenerator() {}

        void reset() {
            next = 1;
        }

        int nextId() {
            int result = next;
            next++;
            return result;
        }

    }

    static final class Validator {
        private Validator() {}

        private Task validateAndNormalizeTask(String title, int priority, String dueIso, String... rawTags) {
            title = normalizeTitle(title);
            validatePriority(priority);
            LocalDate date = parseDateOrNull(dueIso);
            Set<String> tags = normalizeTags(rawTags);

            return Task.builder()
                       .title(title)
                       .priority(priority)
                       .dueDate(date)
                       .tags(tags)
                       .build();
        }

        private String normalizeTitle(String title) {
            title = title.trim();
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Task title must not be blank");
            }
            return title;
        }

        private void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Task priority must be in range 1-5 inclusive");
            }
        }

        private LocalDate parseDateOrNull(String iso) {
            try {
                return iso != null && !iso.isBlank() ? LocalDate.parse(iso, DateTimeFormatter.ISO_LOCAL_DATE) : null;
            } catch (DateTimeParseException | NullPointerException e) {
                throw new IllegalArgumentException(String.format("'%s' cannot be parsed into a date", iso));
            }
        }

        private Set<String> normalizeTags(String... rawTags) {
            SortedSet<String> tags = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

            for (String tag : rawTags) {
                tag = tag.trim().toLowerCase();
                if (!tag.isEmpty()) {
                    tags.add(tag);
                }
            }

            return Collections.unmodifiableSortedSet(tags);
        }

    }

    static final class Filters {
        private Filters() {}

        private Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;  // no-op predicate if null
            } else {
                return task -> task.isCompleted() == flag;
            }
        }

        private Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;  // no-op predicate if null or blank
            } else {
                tag = tag.trim().toLowerCase();
                return task -> task.getTags().stream()
                                    .anyMatch(taskTag -> taskTag.equals(tag));
            }
        }

        private Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Predicate<Task> minPred = minP != null ? task -> task.getPriority() >= minP : task -> true;
            Predicate<Task> maxPred = maxP != null ? task -> task.getPriority() <= maxP : task -> true;
            return minPred.and(maxPred);
        }

        private Predicate<Task> byDueBounds(String before, String after) {
            Predicate<Task> beforePred = !before.trim().isEmpty() ? task -> task.getDueDate() != null
                                                                              && task.getDueDate().isBefore(LocalDate.parse(before))
                                                                              : task -> true;
            Predicate<Task> afterPred = !after.trim().isEmpty() ? task -> task.getDueDate() != null
                                                                           && task.getDueDate().isAfter(LocalDate.parse(after))
                                                                          : task -> true;
            Predicate<Task> exactPred = !before.trim().isEmpty() && before.equals(after)
                          ? task -> task.getDueDate() != null
                                                  && task.getDueDate().equals(LocalDate.parse(after))
                          : task -> true;
            return beforePred.or(afterPred.or(exactPred));
        }

        private Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority,
                                                  String tag, String dueBefore, String dueAfter) {
            Predicate<Task> combinedPredicate = Task::new;
            combinedPredicate = completed != null ? combinedPredicate.and(byCompleted(completed)) : combinedPredicate;
            combinedPredicate = tag != null ? combinedPredicate.and(byTag(tag)) : combinedPredicate;
            combinedPredicate = minPriority != null || maxPriority != null
                                  ? combinedPredicate.and(byPriorityRange(minPriority, maxPriority)) : combinedPredicate;
            combinedPredicate = dueBefore != null || dueAfter != null
                                  ? combinedPredicate.and(byDueBounds(dueBefore, dueAfter)) : combinedPredicate;
            return combinedPredicate;
        }

    }

    static final class Sorters {
        private Sorters() {}

        private Comparator<Task> defaultComparator() {
            Comparator<Task> comparator = Comparator.comparing(Task::getDueDate, Comparator.nullsLast(LocalDate::compareTo));
            comparator = comparator.thenComparingInt(Task::getPriority).reversed();
            comparator = comparator.thenComparingInt(Task::getId);
            return comparator;
        }

    }

}