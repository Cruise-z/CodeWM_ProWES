import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Validator.validatePriority(priority);
            LocalDate dueDate = Validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = Validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Validator.validatePriority(newPriority);
            LocalDate newDueDate = Validator.parseDateOrNull(newDueIso);
            Set<String> newNormalizedTags = Validator.normalizeTags(newTags);
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = new Task(
                    existingTask.getId(),
                    Validator.normalizeTitle(newTitle),
                    existingTask.isCompleted(),
                    newPriority != null ? newPriority : existingTask.getPriority(),
                    newDueDate != null ? newDueDate : existingTask.getDueDate(),
                    newNormalizedTags != null ? newNormalizedTags : existingTask.getTags()
            );
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> completedPredicate = Filters.byCompleted(completed);
            Predicate<Task> tagPredicate = Filters.byTag(tag);
            Predicate<Task> priorityPredicate = Filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = Filters.byDueBounds(Validator.parseDateOrNull(dueBeforeIso), Validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> comparator = sortSpec != null ? Sorters.defaultComparator() : Sorters.defaultComparator();

            return repository.all().stream()
                    .filter(completedPredicate)
                    .filter(tagPredicate)
                    .filter(priorityPredicate)
                    .filter(duePredicate)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder summary = new StringBuilder();
            for (TaskView taskView : tasks) {
                if (summary.length() > 0) {
                    summary.append("\n");
                }
                summary.append(taskView.id).append("|")
                        .append(taskView.title).append("|")
                        .append(taskView.priority).append("|")
                        .append(taskView.dueIso != null ? taskView.dueIso : "").append("|")
                        .append(taskView.completed).append("|")
                        .append(taskView.tagsCsv);
            }
            return summary.toString();
        }
    }

    public static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = Validator.normalizeTitle(title);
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
            return Collections.unmodifiableSet(tags);
        }
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        private TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null;
            this.tagsCsv = String.join(",", task.getTags());
        }

        public static TaskView fromTask(Task task) {
            return new TaskView(task);
        }
    }

    public static class Repository {
        public void reset() {}

        public int create(Task t) { throw new UnsupportedOperationException(); }

        public Optional<Task> findById(int id) { throw new UnsupportedOperationException(); }

        public void update(Task t) { throw new UnsupportedOperationException(); }

        public void delete(int id) { throw new UnsupportedOperationException(); }

        public List<Task> all() { throw new UnsupportedOperationException(); }
    }

    public static class InMemoryRepository implements Repository {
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

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        public static String normalizeTitle(String title) {
            return Optional.ofNullable(title).map(String::strip).orElse("").toLowerCase();
        }

        public static void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Invalid priority");
            }
        }

        public static LocalDate parseDateOrNull(String dueIso) {
            try {
                return Optional.ofNullable(dueIso).map(dateStr -> LocalDate.parse(dateStr.trim(), DateTimeFormatter.ISO_LOCAL_DATE)).orElse(null);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format");
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalizedTag = tag.strip().toLowerCase();
                if (!normalizedTag.isEmpty()) {
                    normalizedTags.add(normalizedTag);
                }
            }
            return normalizedTags;
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t -> t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            Set<String> normalizedTags = Validator.normalizeTags(tag);
            return normalizedTags.isEmpty() ? t -> true : t -> t.getTags().stream().anyMatch(normalizedTags::contains);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return minP == null && maxP == null ? t -> true :
                    t -> (minP == null || minP <= t.getPriority()) && (maxP == null || t.getPriority() <= maxP);
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return before == null && after == null ? t -> true :
                    t -> (after == null || (t.getDueDate() != null && !t.getDueDate().isBefore(after)))
                            && (before == null || (t.getDueDate() != null && !t.getDueDate().isAfter(before)));
        }
    }

    public static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }
    }

    public static void main(String[] args) {
        // Bootstrap logic can be added here if needed
    }
}