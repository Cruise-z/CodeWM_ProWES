import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            TitleTaskPair taskInfo = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), taskInfo.title, false, priority, dueDate, normalizedTags);
            validator.checkUniqueTitle(taskInfo.originalTitle, taskInfo.title);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            TitleTaskPair taskInfo = validator.normalizeTitle(newTitle);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newNormalizedTags = validator.normalizeTags(newTags);
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task id does not exist"));
            validator.checkUniqueTitle(taskInfo.originalTitle, taskInfo.title, id);

            Task updatedTask = new Task(existingTask.getId(), taskInfo.title, existingTask.isCompleted(),
                    newPriority == null ? existingTask.getPriority() : newPriority,
                    newDueDate == null ? existingTask.getDueDate() : newDueDate,
                    newNormalizedTags.isEmpty() ? existingTask.getTags() : newNormalizedTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.deleteById(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task id does not exist"));
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(),
                    task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                          String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> allFilters = new Predicate<Task>() {
                @Override
                public boolean test(Task task) {
                    // Always pass by default
                    return true;
                }
            };
            allFilters = allFilters.and(filters.byCompleted(completed));
            allFilters = allFilters.and(filters.byTag(tag));
            allFilters = allFilters.and(filters.byPriorityRange(minPriority, maxPriority));
            allFilters = allFilters.and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(allFilters)
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id, taskView.title, taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed, taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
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
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = new TreeSet<>(tags);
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

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = String.join(",", tags);
        }

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = String.join(",", task.getTags());
        }
    }

    private static class Repository {
        abstract void reset();

        abstract int create(Task t);

        abstract Optional<Task> findById(int id);

        abstract void update(Task t);

        abstract void deleteById(int id);

        abstract List<Task> all();
    }

    private static class InMemoryRepository extends Repository {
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
        public void deleteById(int id) {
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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
        private static final Pattern TRIM_WHITESPACE_ONLY = Pattern.compile("^\\s*$");

        public static class TitleTaskPair {
            public final String originalTitle;
            public final String title;

            public TitleTaskPair(String originalTitle, String title) {
                this.originalTitle = originalTitle;
                this.title = title;
            }
        }

        public static TitleTaskPair normalizeTitle(String title) {
            Objects.requireNonNull(title, "Title cannot be null");
            String normalizedTitle = title.trim();
            if (TRIM_WHITESPACE_ONLY.matcher(normalizedTitle).matches()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return new TitleTaskPair(title, normalizedTitle);
        }

        public static void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        public static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, must be ISO 8601 yyyy-MM-dd", e);
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalizedTag = tag.toLowerCase(Locale.ENGLISH).trim();
                if (!normalizedTag.isEmpty()) {
                    normalizedTags.add(normalizedTag);
                }
            }
            return normalizedTags;
        }

        public static void checkUniqueTitle(String originalTitle, String normalizedTitle) {
            for (Task task : API.repository.all()) {
                if (Objects.equals(normalizedTitle, task.getTitle())) {
                    throw new IllegalArgumentException("Duplicate title: `" + originalTitle + "` after normalizing");
                }
            }
        }

        public static void checkUniqueTitle(String originalTitle, String normalizedTitle, int id) {
            for (Task task : API.repository.all()) {
                if (task.getId() != id && Objects.equals(normalizedTitle, task.getTitle())) {
                    throw new IllegalArgumentException("Duplicate title: `" + originalTitle + "` after normalizing");
                }
            }
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            Set<String> queryTags = Validator.normalizeTags(tag);
            return t -> !t.getTags().isEmpty() && t.getTags().containsAll(queryTags);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Integer effectiveMinP = (minP == null) ? Integer.MIN_VALUE : minP;
            Integer effectiveMaxP = (maxP == null) ? Integer.MAX_VALUE : maxP;
            return t -> t.getPriority() >= effectiveMinP && t.getPriority() <= effectiveMaxP;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            before = (before == null) ? LocalDate.MAX : before;
            after = (after == null) ? LocalDate.MIN : after;
            return t -> (t.getDueDate() != null || before == LocalDate.MAX)
                    && (t.getDueDate() != null || after == LocalDate.MIN)
                    && (t.getDueDate() == null || (t.getDueDate().isBefore(before) || t.getDueDate().isEqual(before)))
                    && (t.getDueDate() == null || (t.getDueDate().isAfter(after) || t.getDueDate().isEqual(after)));
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> (t.getDueDate() == null)) // Put null dates last
                    .thenComparing(Comparator.comparing(Task::getDueDate)
                            .thenComparing(task -> -task.getPriority())) // higher priority gets lower value (ascending numeric but descending priority)
                    .thenComparing(Task::getId);
        }

        public static Comparator<Task> parseSortSpec(String sortSpec) {
            // This function can be extended to handle custom sort specs later on.
            return defaultComparator();
        }
    }

    public static void main(String[] args) {
        // Bootstrap sequence; do nothing that might affect outside world (e.g., input/output, network).
    }
}