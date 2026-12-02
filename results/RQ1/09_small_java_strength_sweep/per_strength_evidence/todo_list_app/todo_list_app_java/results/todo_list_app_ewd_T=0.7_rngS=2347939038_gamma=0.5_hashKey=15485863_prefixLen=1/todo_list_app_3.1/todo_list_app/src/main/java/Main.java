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
                Task updatedTask = validator.validateAndNormalizeTask(newTitle, newPriority != null ? newPriority : task.getPriority(),
                        newDueIso, newTags.length == 0 ? task.getTagsAsArray() : newTags);
                updatedTask.setId(id);
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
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
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> combinedPredicate = filters.buildPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            List<Task> filteredTasks = tasks.stream().filter(combinedPredicate).collect(Collectors.toList());
            Comparator<Task> comparator = sortSpec != null ? parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);
            return filteredTasks.stream().map(this::convertToTaskView).collect(Collectors.toList());
        }

        private Comparator<Task> parseSortSpec(String sortSpec) {
            // Implement custom sort parsing if needed
            return sorters.defaultComparator();
        }

        private TaskView convertToTaskView(Task task) {
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().toString() : "", task.getTagsAsString());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id, taskView.title, taskView.priority, taskView.dueIso, taskView.completed, taskView.tagsCsv))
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

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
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

        public LocalDate getDueDate() {
            return dueDate;
        }

        public Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        public String[] getTagsAsArray() {
            return tags.toArray(new String[0]);
        }

        public String getTagsAsString() {
            return String.join(",", tags);
        }

        private Task() {}

        private Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        static final class Builder {
            private int id;
            private String title;
            private boolean completed = false;
            private int priority;
            private LocalDate dueDate;
            private Set<String> tags;

            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Builder completed(boolean completed) {
                this.completed = completed;
                return this;
            }

            public Builder priority(int priority) {
                this.priority = priority;
                return this;
            }

            public Builder dueDate(LocalDate dueDate) {
                this.dueDate = dueDate;
                return this;
            }

            public Builder tags(Set<String> tags) {
                this.tags = tags;
                return this;
            }

            public Builder id(int id) {
                this.id = id;
                return this;
            }

            public Task build() {
                return new Task(id, title, completed, priority, dueDate, tags);
            }
        }
    }

    static final class TaskView {
        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;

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

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static final class InMemoryRepository implements Repository {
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

    static final class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static final class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task.Builder()
                    .title(normalizedTitle)
                    .priority(priority)
                    .dueDate(dueDate)
                    .tags(normalizedTags)
                    .build();
        }

        private String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.strip();
        }

        private void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException(String.format("Priority must be between %d and %d", MIN_PRIORITY, MAX_PRIORITY));
            }
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.strip(), dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in the format yyyy-MM-dd", e);
            }
        }

        private SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase(Locale.ROOT));
                }
            }
            return normalizedTags;
        }
    }

    static final class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true; // no filter
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true; // no filter
            }
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(String before, String after) {
            LocalDate dateBefore = Validator.parseDateOrNull(before);
            LocalDate dateAfter = Validator.parseDateOrNull(after);
            Predicate<Task> byBefore = dateBefore != null ?
                    task -> task.getDueDate() != null && task.getDueDate().isBefore(dateBefore.plusDays(1)) :
                    task -> true; // no filter
            Predicate<Task> byAfter = dateAfter != null ?
                    task -> task.getDueDate() != null && task.getDueDate().isAfter(dateAfter.minusDays(1)) :
                    task -> true; // no filter
            return byBefore.and(byAfter);
        }

        public Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBefore, String dueAfter) {
            Predicate<Task> byCompletedPredicate = byCompleted(completed);
            Predicate<Task> byTagPredicate = byTag(tag);
            Predicate<Task> byPriorityRangePredicate = byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBoundsPredicate = byDueBounds(dueBefore, dueAfter);
            return task -> byCompletedPredicate.test(task) && byTagPredicate.test(task) &&
                           byPriorityRangePredicate.test(task) && byDueBoundsPredicate.test(task);
        }
    }

    static final class Sorters {
        private static final Comparator<Task> defaultComparator() {
            Comparator<Task> byDue = Comparator.nullsLast(Comparator.comparing(Task::getDueDate));
            Comparator<Task> byPriorityDesc = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> byIdAsc = Comparator.comparingInt(Task::getId);
            return byDue.thenComparing(byPriorityDesc).thenComparing(byIdAsc);
        }

        public Comparator<Task> defaultComparator() {
            return defaultComparator();
        }
    }
}