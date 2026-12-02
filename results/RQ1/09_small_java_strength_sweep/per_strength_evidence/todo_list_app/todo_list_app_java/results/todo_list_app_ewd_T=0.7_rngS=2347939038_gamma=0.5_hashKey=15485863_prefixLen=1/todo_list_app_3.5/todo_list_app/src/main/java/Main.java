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

            return filteredTasks.stream()
                                .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                                                            task.getDueIso(), task.getTagsAsString()))
                                .collect(Collectors.toList());
        }

        private Comparator<Task> parseSortSpec(String sortSpec) {
            Comparator<Task> comparator = sorters.defaultComparator();
            for (String spec : sortSpec.split(",")) {
                switch (spec.trim().toLowerCase()) {
                    case "dueasc":
                        comparator = comparator.thenComparing(sorters.byDueAscending()).thenComparing(sorters.byPriorityDescending()).thenComparing(sorters.byIdAscending());
                        break;
                    case "priodesc":
                        comparator = comparator.thenComparing(sorters.byPriorityDescending()).thenComparing(sorters.byDueAscending()).thenComparing(sorters.byIdAscending());
                        break;
                    case "idasc":
                        comparator = comparator.thenComparing(sorters.byIdAscending()).thenComparing(sorters.byDueAscending()).thenComparing(sorters.byPriorityDescending());
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown sort specifier: " + spec);
                }
            }
            return comparator;
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                      taskView.id, taskView.title, taskView.priority, taskView.dueIso,
                                                      taskView.completed, taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }

    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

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

        public SortedSet<String> getTags() {
            return tags;
        }

        public String[] getTagsAsArray() {
            return tags.toArray(new String[0]);
        }

        public String getDueIso() {
            return dueDate != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(dueDate) : "";
        }

    }

    static final class TaskView {
        final int id;
        final String title;
        final boolean completed;
        final int priority;
        final String dueIso;
        final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, SortedSet<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = String.join(",", tags);
        }

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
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

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }

    }

    static final class Validator {
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String tag : tags) {
                String trimmedTag = tag.trim().toLowerCase(Locale.ROOT);
                if (!trimmedTag.isEmpty()) {
                    normalizedTags.add(trimmedTag);
                }
            }
            return normalizedTags;
        }

        void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException(String.format("Priority must be between %d and %d", MIN_PRIORITY, MAX_PRIORITY));
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            try {
                return dueIso == null || dueIso.trim().isEmpty() ? null : LocalDate.parse(dueIso.trim(), ISO_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso + ". Expected ISO yyyy-MM-dd.");
            }
        }

        String normalizeTitle(String title) {
            title = title != null ? title.trim() : "";
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title;
        }

        Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            title = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            Task task = new Task();
            task.setTitle(title);
            task.setCompleted(false);
            task.setPriority(priority);
            task.setDueDate(dueDate);
            task.setTags(normalizedTags);
            return task;
        }

    }

    static final class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            } else {
                return task -> task.isCompleted() == flag;
            }
        }

        Predicate<Task> byTag(String tag) {
            SortedSet<String> normalizedTag = Validator.normalizeTags(tag);
            if (normalizedTag.isEmpty()) {
                return task -> true;
            } else {
                return task -> !task.getTags().isEmpty() && task.getTags().retainAll(normalizedTag);
            }
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        Predicate<Task> byDueBounds(String before, String after) {
            LocalDate dueBefore = Validator.parseDateOrNull(before);
            LocalDate dueAfter = Validator.parseDateOrNull(after);
            Predicate<Task> byBefore = dueBefore != null
                ? task -> task.getDueDate() != null && task.getDueDate().isBefore(dueBefore.plusDays(1))
                : task -> true;
            Predicate<Task> byAfter = dueAfter != null
                ? task -> task.getDueDate() != null && task.getDueDate().isAfter(dueAfter.minusDays(1))
                : task -> true;
            return byBefore.and(byAfter);
        }

        Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBefore, String dueAfter) {
            Predicate<Task> combinedPredicate = byCompleted(completed)
                                               .and(byTag(tag))
                                               .and(byPriorityRange(minPriority, maxPriority))
                                               .and(byDueBounds(dueBefore, dueAfter));
            return combinedPredicate;
        }

    }

    static final class Sorters {
        private static final Comparator<Task> BY_DUE_ASCENDING = (t1, t2) -> Comparator.nullsLast(LocalDate::compareTo).compare(t1.getDueDate(), t2.getDueDate());
        private static final Comparator<Task> BY_PRIORITY_DESCENDING = (t1, t2) -> Comparator.reverseOrder().compare(t1.getPriority(), t2.getPriority());
        private static final Comparator<Task> BY_ID_ASCENDING = (t1, t2) -> Comparator.comparingInt(Task::getId).compare(t1, t2);

        private Sorters() {}

        static Comparator<Task> defaultComparator() {
            return BY_DUE_ASCENDING.thenComparing(BY_PRIORITY_DESCENDING).thenComparing(BY_ID_ASCENDING);
        }

        static Comparator<Task> byDueAscending() {
            return BY_DUE_ASCENDING;
        }

        static Comparator<Task> byPriorityDescending() {
            return BY_PRIORITY_DESCENDING;
        }

        static Comparator<Task> byIdAscending() {
            return BY_ID_ASCENDING;
        }

    }

}