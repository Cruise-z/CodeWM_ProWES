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
            StringBuilder summaryBuilder = new StringBuilder();
            for (TaskView task : tasks) {
                if (summaryBuilder.length() > 0) {
                    summaryBuilder.append('\n');
                }
                summaryBuilder.append(task.id).append("|")
                              .append(task.title).append("|")
                              .append(task.priority).append("|")
                              .append(task.dueIso == null ? "" : task.dueIso).append("|")
                              .append(task.completed ? "true" : "false").append("|")
                              .append(task.tagsCsv);
            }
            return summaryBuilder.toString();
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
            this.tags = tags != null ? tags : Collections.emptySortedSet();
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
            this.title = Objects.requireNonNull(title, "Title cannot be null");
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
            String trimmedTitle = Objects.requireNonNull(title, "Title cannot be null").trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty or blank");
            }
            return trimmedTitle;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public int validatePriorityAndGet(Integer priority) {
            if (priority == null) return priority;
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String isoDate) {
            if (isoDate == null || isoDate.trim().isEmpty()) {
                return null;
            }
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;
                return LocalDate.parse(isoDate, formatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return new TreeSet<>();
            TreeSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalizedTag = Objects.requireNonNull(tag, "Tag cannot be null").trim().toLowerCase(Locale.ROOT);
                if (!normalizedTag.isEmpty()) {
                    normalizedTags.add(normalizedTag);
                }
            }
            return normalizedTags;
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) return t -> true;
            return t -> t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            return t -> t.getTags().contains(tag.toLowerCase(Locale.ROOT));
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) return t -> true;
            if (minP != null && maxP != null) return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
            if (minP != null) return t -> t.getPriority() >= minP;
            if (maxP != null) return t -> t.getPriority() <= maxP;
            throw new IllegalStateException("Unexpected priority range configuration");
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) return t -> true;
            if (before != null && after != null) return t -> (t.getDueDate() == null || (t.getDueDate().isEqual(before) || t.getDueDate().isEqual(after) || (t.getDueDate().isAfter(after) && t.getDueDate().isBefore(before))));
            if (before != null) return t -> (t.getDueDate() == null || (t.getDueDate().isEqual(before) || t.getDueDate().isBefore(before)));
            if (after != null) return t -> (t.getDueDate() == null || (t.getDueDate().isEqual(after) || t.getDueDate().isAfter(after)));
            throw new IllegalStateException("Unexpected due bounds configuration");
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate() == null)
                    .thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(Task::getPriority).reversed()
                    .thenComparingInt(Task::getId);
        }
    }
}