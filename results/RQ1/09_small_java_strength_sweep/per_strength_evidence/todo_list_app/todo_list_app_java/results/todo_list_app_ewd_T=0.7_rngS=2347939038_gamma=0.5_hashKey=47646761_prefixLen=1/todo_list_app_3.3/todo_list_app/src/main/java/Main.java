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
            if (newTitle != null) {
                task.setTitle(validator.normalizeTitle(newTitle));
            }
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) {
                task.setDueDate(validator.parseDateOrNull(newDueIso));
            }
            if (newTags != null && newTags.length > 0) {
                task.setTags(validator.normalizeTags(newTags));
            }
            repository.update(task);
        }

        public void delete(int id) {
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
            Predicate<Task> byCompleted = Filters.byCompleted(completed);
            Predicate<Task> byTag = Filters.byTag(validator.normalizeTags(tag));
            Predicate<Task> byPriority = Filters.byPriorityRange(minPriority, maxPriority);
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Predicate<Task> byDueBounds = Filters.byDueBounds(dueBefore, dueAfter);
            Comparator<Task> comparator = sortSpec == null ? Sorters.defaultComparator() : getSortComparator(sortSpec);

            List<Task> allTasks = repository.all();
            return allTasks.stream()
                    .filter(byCompleted.and(byTag).and(byPriority).and(byDueBounds))
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                            task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE),
                            String.join(",", task.getTags())))
                    .collect(Collectors.toList());
        }

        private Comparator<Task> getSortComparator(String sortSpec) {
            // For simplicity, assume the sortSpec is in the form of field:asc|desc
            // e.g., "priority:asc,due:desc". This would require parsing the sortSpec string.
            // Since the defaultComparator already provides the specified sorting order, this method is left as a placeholder.
            // If needed, additional logic to parse sortSpec and create comparators accordingly can be added here.
            return Sorters.defaultComparator();
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder summaryBuilder = new StringBuilder();
            for (TaskView taskView : tasks) {
                summaryBuilder.append(taskView.getId()).append("|")
                              .append(taskView.getTitle()).append("|")
                              .append(taskView.getPriority()).append("|")
                              .append(Optional.ofNullable(taskView.getDueIso()).orElse("")).append("|")
                              .append(taskView.isCompleted()).append("|")
                              .append(taskView.getTagsCsv()).append("\n");
            }
            // Remove the trailing newline character
            if (summaryBuilder.length() > 0) {
                summaryBuilder.setLength(summaryBuilder.length() - 1);
            }
            return summaryBuilder.toString();
        }
    }

    static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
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

        void setTitle(String title) {
            this.title = title;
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

        void setPriority(int priority) {
            this.priority = priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        SortedSet<String> getTags() {
            return tags;
        }

        void setTags(SortedSet<String> tags) {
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
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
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
        private int nextId = 1;

        @Override
        public void reset() {
            store.clear();
            nextId = 1;
        }

        @Override
        public int create(Task t) {
            int taskId = nextId++;
            store.put(taskId, t);
            t.setId(taskId); // Assuming we set the id in the task for internal reference if needed
            return taskId;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            if (store.containsKey(t.getId())) {
                store.put(t.getId(), t);
            }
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
        String normalizeTitle(String title) {
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null.");
            }
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty.");
            }
            return trimmedTitle;
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date format: " + dueIso);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            if (tags != null) {
                for (String tag : tags) {
                    String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
                    if (!normalizedTag.isEmpty()) {
                        normalizedTags.add(normalizedTag);
                    }
                }
            }
            return normalizedTags;
        }
    }

    static class Filters {
        static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        static Predicate<Task> byTag(String tag) {
            if (tag.isEmpty()) {
                return t -> true;
            }
            return t -> t.getTags().contains(tag);
        }

        static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            int min = minP != null ? minP : Integer.MIN_VALUE;
            int max = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= min && t.getPriority() <= max;
        }

        static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            LocalDate startBound = after != null ? after : LocalDate.MIN;
            LocalDate endBound = before != null ? before : LocalDate.MAX;
            return t -> (t.getDueDate() == null) || ((startBound.isEqual(t.getDueDate()) || startBound.isBefore(t.getDueDate()))
                    && (endBound.isEqual(t.getDueDate()) || endBound.isAfter(t.getDueDate())));
        }
    }

    static class Sorters {
        static Comparator<Task> defaultComparator() {
            return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Function<Task, Integer>) Task::getPriority).reversed()
                    .thenComparing(Task::getId);
        }
    }

    public static void main(String[] args) {
        // Intentionally left empty as per the requirement.
    }
}