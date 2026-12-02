import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private API api;

    public Main() {
        this.api = new API();
    }

    public static void main(String[] args) {}

    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;

        public API() {
            this.repository = new InMemoryRepository();
            this.idGenerator = new IdGenerator();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Validator validator = new Validator();
            String normalizedTitle = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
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
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }

            Task existingTask = optionalTask.get();
            Validator validator = new Validator();

            String updatedTitle = newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle();
            int updatedPriority = newPriority != null ? validator.validatePriorityAndGet(newPriority) : existingTask.getPriority();
            LocalDate updatedDueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
            SortedSet<String> updatedTags = newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags();

            Task updatedTask = new Task(
                    id,
                    updatedTitle,
                    existingTask.isCompleted(),
                    updatedPriority,
                    updatedDueDate,
                    updatedTags
            );

            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }

            Task existingTask = optionalTask.get();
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
            Validator validator = new Validator();
            Predicate<Task> completedPredicate = Filters.byCompleted(completed);
            Predicate<Task> tagPredicate = Filters.byTag(tag != null ? validator.normalizeTags(tag)[0] : null);
            Predicate<Task> priorityRangePredicate = Filters.byPriorityRange(minPriority, maxPriority);
            LocalDate dueBefore = dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null;
            LocalDate dueAfter = dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null;
            Predicate<Task> dueBoundsPredicate = Filters.byDueBounds(dueBefore, dueAfter);

            List<Task> tasks = repository.all().stream()
                    .filter(completedPredicate.and(tagPredicate).and(priorityRangePredicate).and(dueBoundsPredicate))
                    .sorted(Sorters.defaultComparator())
                    .collect(Collectors.toList());

            return tasks.stream()
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().toString() : null,
                            task.getTags().stream().collect(Collectors.joining(","))
                    ))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView task : tasks) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                String tags = task.getTagsCsv() != null ? task.getTagsCsv() : "";
                String done = task.isCompleted() ? "true" : "false";
                String dueDate = task.getDueIso() != null ? task.getDueIso() : "";

                sb.append(task.getId()).append("|")
                    .append(task.getTitle()).append("|")
                    .append(task.getPriority()).append("|")
                    .append(dueDate).append("|")
                    .append(done).append("|")
                    .append(tags);
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public int validatePriorityAndGet(int priority) {
            return validatePriority(priority);
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                return LocalDate.parse(dueIso, formatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            TreeSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase());
                }
            }
            return normalizedTags;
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
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new HashMap<>();
        }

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
        private int next;

        public IdGenerator() {
            this.next = 1;
        }

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true; // No filter
            }
            return t -> t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return t -> true; // No filter
            }
            return t -> t.getTags().contains(tag.toLowerCase());
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true; // No filter
            }
            if (minP != null && maxP != null) {
                return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
            } else if (minP != null) {
                return t -> t.getPriority() >= minP;
            } else { // maxP != null
                return t -> t.getPriority() <= maxP;
            }
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true; // No filter
            }
            if (before != null && after != null) {
                return t -> (t.getDueDate() != null && t.getDueDate().isEqual(before) || t.getDueDate().isBefore(before)) &&
                           (t.getDueDate() != null && t.getDueDate().isEqual(after) || t.getDueDate().isAfter(after));
            } else if (before != null) {
                return t -> t.getDueDate() != null && (t.getDueDate().isEqual(before) || t.getDueDate().isBefore(before));
            } else { // after != null
                return t -> t.getDueDate() != null && (t.getDueDate().isEqual(after) || t.getDueDate().isAfter(after));
            }
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate() == null)
                    .thenComparing(Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())))
                    .thenComparing(Comparator.comparing((Task t) -> -t.getPriority()))
                    .thenComparing(Comparator.comparing(Task::getId));
        }
    }

    private static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final SortedSet<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
            this.id = id;
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = Objects.requireNonNull(tags, "Tags cannot be null");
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

        public SortedSet<String> getTags() {
            return new TreeSet<>(tags); // Return a copy
        }
    }

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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

        public String getDueIso() {
            return dueIso;
        }

        public String getTagsCsv() {
            return tagsCsv;
        }
    }
}