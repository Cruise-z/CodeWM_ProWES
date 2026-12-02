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
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        public static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    private static class Repository {
        private Map<Integer, Task> store;

        Repository() {
            this.store = new HashMap<>();
        }

        public void reset() {
            store.clear();
        }

        public int create(Task t) {
            store.put(t.getId(), t);
            return t.getId();
        }

        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        public void update(Task t) {
            store.put(t.getId(), t);
        }

        public void delete(int id) {
            store.remove(id);
        }

        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    private static class InMemoryRepository extends Repository {}

    private static class IdGenerator {
        private int next;

        IdGenerator() {
            this.next = 1;
        }

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        static DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        static String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty");
            }
            return title.trim();
        }

        static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, must be ISO 8601", e);
            }
        }

        static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase(Locale.ROOT));
                }
            }
            return normalizedTags;
        }
    }

    private static class Filters {
        static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            Set<String> normalizedTags = Validator.normalizeTags(tag);
            return t -> t.getTags().contains(normalizedTags.first());
        }

        static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            int finalMinP = minP != null ? minP : Integer.MIN_VALUE;
            int finalMaxP = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= finalMinP && t.getPriority() <= finalMaxP;
        }

        static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> (before == null || (t.getDueDate() != null && !t.getDueDate().isAfter(before))) &&
                       (after == null || (t.getDueDate() != null && !t.getDueDate().isBefore(after)));
        }
    }

    private static class Sorters {
        static Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(t -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Function<Task, Integer>) Task::getPriority).reversed()
                    .thenComparing(Task::getId);
        }
    }

    public static void main(String[] args) {}
}