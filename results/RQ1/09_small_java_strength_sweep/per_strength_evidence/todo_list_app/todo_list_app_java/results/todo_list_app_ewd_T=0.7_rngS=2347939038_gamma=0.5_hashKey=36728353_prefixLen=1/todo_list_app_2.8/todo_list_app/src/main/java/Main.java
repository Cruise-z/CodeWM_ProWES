import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private static final API api = new API();

    public static void main(String[] args) {}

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
            Task task = new Task(
                idGenerator.nextId(),
                validator.normalizeTitle(title),
                false,
                priority,
                validator.parseDateOrNull(dueIso),
                validator.normalizeTags(tags)
            );
            validator.validatePriority(task.getPriority());
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task existingTask = optionalTask.get();
            Task updatedTask = new Task(
                id,
                newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle(),
                existingTask.isCompleted(),
                newPriority != null ? newPriority : existingTask.getPriority(),
                newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate(),
                newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags()
            );
            validator.validatePriority(updatedTask.getPriority());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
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
            List<Task> tasks = repository.all();
            Predicate<Task> completedPredicate = completed == null ? t -> true : filters.byCompleted(completed);
            Predicate<Task> tagPredicate = tag == null ? t -> true : filters.byTag(tag);
            Predicate<Task> priorityPredicate = minPriority == null && maxPriority == null
                ? t -> true
                : filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> dueBoundsPredicate = dueBeforeIso == null && dueAfterIso == null
                ? t -> true
                : filters.byDueBounds(
                    dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                    dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null
                );

            Comparator<Task> comparator = sortSpec != null
                ? getCustomComparator(sortSpec)
                : sorters.defaultComparator();

            List<Task> filteredTasks = tasks.stream()
                .filter(completedPredicate.and(tagPredicate).and(priorityPredicate).and(dueBoundsPredicate))
                .sorted(comparator)
                .collect(Collectors.toList());

            return filteredTasks.stream()
                .map(task -> new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().toString() : null,
                    task.getTags().stream().sorted().collect(Collectors.joining(","))
                ))
                .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder summaryBuilder = new StringBuilder();
            for (TaskView task : tasks) {
                if (summaryBuilder.length() > 0) {
                    summaryBuilder.append('\n');
                }
                summaryBuilder.append(task.id).append("|").append(task.title).append("|")
                    .append(task.priority).append("|").append(task.dueIso).append("|")
                    .append(task.completed ? "true" : "false").append("|").append(task.tagsCsv);
            }
            return summaryBuilder.toString();
        }

        private Comparator<Task> getCustomComparator(String sortSpec) {
            // Implement custom comparator parsing logic based on sortSpec if needed
            // For simplicity, returning the default comparator here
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
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(tag -> !tag.isEmpty())
                .collect(Collectors.toCollection(TreeSet::new)); // TreeSet maintains sorted order
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true; // No filtering
            }
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = new Validator().normalizeTags(tag).stream().findFirst().orElse("");
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null) minP = 1;
            if (maxP == null) maxP = 5;
            return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null) before = LocalDate.MAX;
            if (after == null) after = LocalDate.MIN;
            return t -> {
                LocalDate dueDate = t.getDueDate();
                if (dueDate == null) return true; // Treat null dueDate as always valid
                return dueDate.compareTo(before) <= 0 && dueDate.compareTo(after) >= 0;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            Comparator<Task> comparator = Comparator
                .comparing((Task t) -> t.getDueDate() == null, Comparator.reverseOrder()) // nulls last
                .thenComparing((Task t) -> t.getDueDate())
                .thenComparingInt(Task::getPriority).reversed()
                .thenComparingInt(Task::getId);
            return comparator;
        }
    }
}