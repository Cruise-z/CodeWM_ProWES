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

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Validator validator = new Validator();
            int id = idGenerator.nextId();
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(id, normalizedTitle, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Validator validator = new Validator();
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            if (newTitle != null) task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) validator.validatePriority(newPriority.intValue());
            if (newDueIso != null) task.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags.length > 0) task.setTags(validator.normalizeTags(newTags));
            repository.update(task);
        }

        public void delete(int id) {
            repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " does not exist."));
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Validator validator = new Validator();
            FilterCriteria filterCriteria = FilterCriteria.builder()
                    .completed(completed)
                    .minPriority(minPriority)
                    .maxPriority(maxPriority)
                    .tag(validator.normalizeTags(tag))
                    .dueBefore(validator.parseDateOrNull(dueBeforeIso))
                    .dueAfter(validator.parseDateOrNull(dueAfterIso)).build();
            Comparator<Task> comparator = sortSpec == null ? Sorters.defaultComparator() : Sorters.customComparator(sortSpec);

            Predicate<Task> filter = Filters.byCompleted(filterCriteria.getCompleted())
                    .and(Filters.byPriorityRange(filterCriteria.getMinPriority(), filterCriteria.getMaxPriority()))
                    .and(Filters.byTag(filterCriteria.getTag()))
                    .and(Filters.byDueBounds(filterCriteria.getDueBefore(), filterCriteria.getDueAfter()));
            return repository.all().stream()
                    .filter(filter)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> taskView.getId() + "|" +
                            taskView.getTitle() + "|" +
                            taskView.getPriority() + "|" +
                            Optional.ofNullable(taskView.getDueIso()).orElse("null") + "|" +
                            (taskView.isCompleted() ? "true" : "false") + "|" +
                            String.join(",", Optional.ofNullable(taskView.getTagsCsv()).orElse("")))
                    .collect(Collectors.joining(System.lineSeparator()));
        }

        private static class FilterCriteria {
            private final Boolean completed;
            private final Integer minPriority;
            private final Integer maxPriority;
            private final String tag;
            private final LocalDate dueBefore;
            private final LocalDate dueAfter;

            private FilterCriteria(Boolean completed, Integer minPriority, Integer maxPriority, String tag, LocalDate dueBefore, LocalDate dueAfter) {
                this.completed = completed;
                this.minPriority = minPriority;
                this.maxPriority = maxPriority;
                this.tag = tag;
                this.dueBefore = dueBefore;
                this.dueAfter = dueAfter;
            }

            private static Builder builder() {
                return new Builder();
            }

            private static class Builder {
                private Boolean completed;
                private Integer minPriority;
                private Integer maxPriority;
                private String tag;
                private LocalDate dueBefore;
                private LocalDate dueAfter;

                public Builder completed(Boolean completed) {
                    this.completed = completed;
                    return this;
                }

                public Builder minPriority(Integer minPriority) {
                    this.minPriority = minPriority;
                    return this;
                }

                public Builder maxPriority(Integer maxPriority) {
                    this.maxPriority = maxPriority;
                    return this;
                }

                public Builder tag(String tag) {
                    this.tag = tag;
                    return this;
                }

                public Builder dueBefore(LocalDate dueBefore) {
                    this.dueBefore = dueBefore;
                    return this;
                }

                public Builder dueAfter(LocalDate dueAfter) {
                    this.dueAfter = dueAfter;
                    return this;
                }

                public FilterCriteria build() {
                    return new FilterCriteria(this.completed, this.minPriority, this.maxPriority, this.tag, this.dueBefore, this.dueAfter);
                }
            }

            private LocalDate getDueBefore() {
                return dueBefore;
            }

            private LocalDate getDueAfter() {
                return dueAfter;
            }

            private String getTag() {
                return tag;
            }

            private Integer getMaxPriority() {
                return maxPriority;
            }

            private Integer getMinPriority() {
                return minPriority;
            }

            private Boolean getCompleted() {
                return completed;
            }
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
            this.title = Objects.requireNonNull(title, "Title cannot be null");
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

        void setTitle(String title) {
            this.title = Objects.requireNonNull(title, "Title cannot be null");
        }

        boolean isCompleted() {
            return completed;
        }

        void setCompleted(boolean completed) {
            this.completed = completed;
        }

        int getPriority() {
            return priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        Set<String> getTags() {
            return tags;
        }

        void setTags(Set<String> tags) {
            this.tags = tags;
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
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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

        String getDueIso() {
            return dueIso;
        }

        String getTagsCsv() {
            return tagsCsv;
        }

        private static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() == null ? null : task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
            String tagsCsv = task.getTags().stream().sorted().collect(Collectors.joining(","));
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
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
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            int taskId = task.getId();
            if (store.containsKey(taskId)) {
                throw new IllegalArgumentException("Task with id " + taskId + " already exists.");
            }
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

        private static void validateNotEmptyString(String s, String fieldName) {
            if (s == null || s.trim().isEmpty()) {
                throw new IllegalArgumentException(fieldName + " must be non-null and non-empty.");
            }
        }

        private static void validateNumberInRange(int n, int min, int max, String fieldName) {
            if (n < min || n > max) {
                throw new IllegalArgumentException(fieldName + " must be between " + min + " and " + max);
            }
        }

        private static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO 8601 date: " + dueIso);
            }
        }

        private static SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return new TreeSet<>();
            SortedSet<String> normalizedTags = Arrays.stream(tags)
                    .filter(s -> s != null && !s.trim().isEmpty())
                    .map(s -> s.trim().toLowerCase(Locale.US))
                    .collect(Collectors.toCollection(TreeSet::new));
            return normalizedTags;
        }

        private static void validatePriority(int priority) {
            validateNumberInRange(priority, 1, 5, "Priority");
        }

        private static String normalizeTitle(String title) {
            validateNotEmptyString(title, "Title");
            return title.trim();
        }

        private static LocalDate parseDate(String dueIso) {
            validateNotEmptyString(dueIso, "Due Date");
            return parseDateOrNull(dueIso);
        }
    }

    static class Filters {
        private static Predicate<Task> byCompleted(Boolean completed) {
            if (completed == null) return t -> true;
            return t -> t.isCompleted() == completed;
        }

        private static Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            tag = tag.toLowerCase(Locale.US);
            return t -> t.getTags().stream().anyMatch(tag::equals);
        }

        private static Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            if (minPriority == null && maxPriority == null) return t -> true;
            if (minPriority == null) return t -> t.getPriority() <= maxPriority;
            if (maxPriority == null) return t -> t.getPriority() >= minPriority;
            return t -> t.getPriority() >= minPriority && t.getPriority() <= maxPriority;
        }

        private static Predicate<Task> byDueBounds(LocalDate dueBefore, LocalDate dueAfter) {
            if (dueBefore == null && dueAfter == null) return t -> true;
            if (dueBefore == null) return t -> t.getDueDate().compareTo(dueAfter) >= 0;
            if (dueAfter == null) return t -> t.getDueDate().compareTo(dueBefore) <= 0;
            return t -> t.getDueDate().compareTo(dueAfter) >= 0 && t.getDueDate().compareTo(dueBefore) <= 0;
        }
    }

    static class Sorters {
        private static Comparator<Task> defaultComparator() {
            Comparator<Task> byNullsLast = Comparator.comparing((Task t) -> t.getDueDate() == null)
                    .thenComparing(Comparator.comparingInt(Task::getId));
            Comparator<Task> byDescendingPriority = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> byId = Comparator.comparingInt(Task::getId);
            return Comparator.comparing((Function<Task, Task>) Function.identity(), byNullsLast)
                    .thenComparing(byDescendingPriority)
                    .thenComparing(byId);
        }

        private static Comparator<Task> customComparator(String sortSpec) {
            // For simplicity, defaultComparator() is used for now. You can extend this to support different sorting rules.
            return defaultComparator();
        }
    }

    public static void main(String[] args) {
        // Entry point intentionally empty as per requirements
    }
}