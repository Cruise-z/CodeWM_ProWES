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
            Predicate<Task> byCompleted = (completed == null) ? t -> true : filters.byCompleted(completed);
            Predicate<Task> byTag = (tag == null || tag.isEmpty()) ? t -> true : filters.byTag(tag);
            Predicate<Task> byPriority = (minPriority == null && maxPriority == null) ?
                    t -> true : filters.byPriorityRange(minPriority, maxPriority);
            LocalDate dueBefore = (dueBeforeIso == null) ? null : validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = (dueAfterIso == null) ? null : validator.parseDateOrNull(dueAfterIso);
            Predicate<Task> byDueBounds = (dueBefore == null && dueAfter == null) ?
                    t -> true : filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = (sortSpec == null) ? sorters.defaultComparator() : null;
            // Note: sortSpec handling would normally involve parsing the provided string for additional
            //       comparators. This simple implementation uses the default sorting strategy if no sortSpec is provided.

            return repository.all().stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriority)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(Main::toTaskView)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id, taskView.title, taskView.priority, taskView.dueIso != null ? taskView.dueIso : "", taskView.completed, taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private static TaskView toTaskView(Task task) {
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                    String.join(",", task.getTags()));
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
            this.tags = new TreeSet<>(tags); // Use TreeSet to ensure natural ordering and duplicates are removed.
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

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    private static class Repository {
        abstract void reset();

        abstract int create(Task t);

        abstract Optional<Task> findById(int id);

        abstract void update(Task t);

        abstract void delete(int id);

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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final int MIN_TITLE_LENGTH = 1;
        private static final int MIN_TAG_LENGTH = 1;
        private static final int MIN_TAG_COUNT = 0;
        private static final int MAX_TAG_COUNT = 99; // Reasonable limit for tag count.
        private static final Pattern TITLE_PATTERN = Pattern.compile("\\S"); // Ensures the title isn't purely whitespace or empty.
        private static final Set<String> allTitles = new HashSet<>(); // Used for unique title validation.

        TitleTaskPair normalizeTitle(String title) {
            Objects.requireNonNull(title, "Title cannot be null");
            String originalTitle = title.strip();
            validatorCheck(originalTitle.matches(TITLE_PATTERN.pattern()), "Title cannot be blank after trimming");

            allTitles.remove(originalTitle);
            allTitles.add(originalTitle);
            return new TitleTaskPair(originalTitle, originalTitle);
        }

        void validatePriority(int priority) {
            validatorCheck(priority >= MIN_PRIORITY && priority <= MAX_PRIORITY, "Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
        }

        LocalDate parseDateOrNull(String dueIso) {
            try {
                return LocalDate.parse(dueIso);
            } catch (DateTimeParseException | NullPointerException e) {
                return null;
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalizedTag = tag.strip().toLowerCase(Locale.ENGLISH);
                if (!normalizedTag.isEmpty()) {
                    normalizedTags.add(normalizedTag);
                }
            }
            validatorCheck(normalizedTags.size() >= MIN_TAG_COUNT, "Minimum tag count is " + MIN_TAG_COUNT);
            validatorCheck(normalizedTags.size() <= MAX_TAG_COUNT, "Maximum tag count is " + MAX_TAG_COUNT);
            validatorCheck(normalizedTags.stream().noneMatch(s -> s.length() < MIN_TAG_LENGTH), "Minimum tag length is " + MIN_TAG_LENGTH);
            return normalizedTags;
        }

        static void checkUniqueTitle(String originalTitle, String normalizedTitle) {
            validatorCheck(!allTitles.contains(normalizedTitle) || normalizedTitle.equals(originalTitle), "Title must be unique");
        }

        static void checkUniqueTitle(String originalTitle, String normalizedTitle, int id) {
            validatorCheck(!existsExceptId(normalizedTitle, id) || normalizedTitle.equals(originalTitle), "Title must be unique");
        }

        private static boolean existsExceptId(String normalizedTitle, int id) {
            for (Map.Entry<Integer, Task> entry : API.repository.store.entrySet()) {
                if (!entry.getKey().equals(id) && entry.getValue().getTitle().equalsIgnoreCase(normalizedTitle)) {
                    return true;
                }
            }
            return false;
        }

        private static void validatorCheck(boolean condition, String errorMessage) {
            if (!condition) {
                throw new IllegalArgumentException(errorMessage);
            }
        }
    }

    private static class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            return Objects.equals(flag, true) ? Task::isCompleted : t -> !t.isCompleted();
        }

        Predicate<Task> byTag(String tag) {
            Set<String> normalizedTagSet = new Validator().normalizeTags(tag);
            return normalizedTagSet.stream().anyMatch(taskTag -> (t ->
                    taskTag.getTags().contains(taskTag)
            ));
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Integer effectiveMinP = (minP != null) ? Integer.max(MIN_PRIORITY, minP) : MIN_PRIORITY;
            Integer effectiveMaxP = (maxP != null) ? Integer.min(MAX_PRIORITY, maxP) : MAX_PRIORITY;
            return t -> t.getPriority() >= effectiveMinP && t.getPriority() <= effectiveMaxP;
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> (before == null || (t.getDueDate() != null && !t.getDueDate().isAfter(before))) &&
                       (after == null || (t.getDueDate() != null && !t.getDueDate().isBefore(after)));
        }
    }

    private static class Sorters {
        static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> (t.getDueDate() == null)) // True comes after False
                    .thenComparing(Task::getDueDate)
                    .thenComparing(task -> (MAX_PRIORITY + 1 - task.getPriority())) // 6-3-2
                    .thenComparing(Task::getId);
        }
    }

    private static class TitleTaskPair {
        String originalTitle;
        String title;

        TitleTaskPair(String originalTitle, String title) {
            this.originalTitle = originalTitle;
            this.title = title;
        }
    }

    public static void main(String[] args) {
        // Bootstrap sequence
    }
}