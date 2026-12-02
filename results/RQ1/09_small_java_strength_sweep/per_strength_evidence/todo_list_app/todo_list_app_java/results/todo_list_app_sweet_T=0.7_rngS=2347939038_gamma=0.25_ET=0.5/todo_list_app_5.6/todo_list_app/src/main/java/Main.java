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
            TitleTaskPair taskInfo = validator.validateAndNormalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> tagSet = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), taskInfo.title(), taskInfo.completed(), priority, dueDate, tagSet);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            TitleTaskPair taskInfo = validator.validateAndNormalizeTitle(newTitle);
            LocalDate dueDate = validator.parseDateOrNull(newDueIso);
            Set<String> tagSet = validator.normalizeTags(newTags);
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = new Task(existingTask.getId(), taskInfo.title(), taskInfo.completed(), newPriority, dueDate, tagSet);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Set<Boolean> completedFlags = (completed == null) ? Collections.emptySet() : Set.of(completed);
            Set<Integer> priorityRange = (minPriority == null || maxPriority == null) ? Collections.emptySet() : Range.of(minPriority, maxPriority);
            Set<String> normalizeTags = (tag == null) ? Collections.emptySet() : validator.normalizeTags(tag);

            Set<LocalDate> dueBefore = (dueBeforeIso == null) ? Collections.emptySet() : Set.of(validator.parseDateOrNull(dueBeforeIso));
            Set<LocalDate> dueAfter = (dueAfterIso == null) ? Collections.emptySet() : Set.of(validator.parseDateOrNull(dueAfterIso));

            Set<Predicate<Task>> predicates = new LinkedHashSet<>();
            for (Boolean flag : completedFlags) predicates.add(filters.byCompleted(flag));
            for (String tg : normalizeTags) predicates.add(filters.byTag(tg));
            for (Integer pri : priorityRange) predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            for (LocalDate bfr : dueBefore) predicates.add(filters.byDueBounds(bfr, null));
            for (LocalDate afr : dueAfter) predicates.add(filters.byDueBounds(null, afr));

            Comparator<Task> comparator = (sortSpec == null) ? sorters.defaultComparator() : compileCustomSort(sortSpec);

            return repository.all().stream()
                    .filter(predicates.stream().reduce(Predicate::and).orElse(x -> true))
                    .sorted(comparator)
                    .map(Main::toTaskView)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(view -> String.format("%d|%s|%d|%s|%b|%s",
                            view.id,
                            view.title,
                            view.priority,
                            Optional.ofNullable(view.dueIso).orElse(""),
                            view.completed,
                            Optional.ofNullable(view.tagsCsv).orElse("")))
                    .collect(Collectors.joining("\n"));
        }

        private static TaskView toTaskView(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    toStringOrEmpty(task.getDueDate()),
                    String.join(",", task.getTags())
            );
        }

        private static String toStringOrEmpty(LocalDate date) {
            return date == null ? "" : TASK_DATE_FORMATTER.format(date);
        }

        private static Comparator<Task> compileCustomSort(String sortSpec) {
            try {
                // Implement sortSpec parsing here if required.
                // Currently supporting only default sorting based on specifications.
                return sorters.defaultComparator();
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Invalid sort spec: " + sortSpec, e);
            }
        }
    }

    public static void main(String[] args) {
        // Bootstrap can be added here if required in future, currently returning immediately as per protocol.
    }

    private static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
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

    private static class Range<E extends Comparable<E>> {
        private final E start;
        private final E end;

        Range(E start, E end) {
            this.start = start;
            this.end = end;
        }

        static <E extends Comparable<E>> Range<E> of(E start, E end) {
            return new Range<>(start, end);
        }

        boolean isWithin(E value) {
            return Objects.compare(this.start, value, this.start) <= 0 && Objects.compare(value, this.end, this.start) <= 0;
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

    private static class IdGenerator {
        private int next = 1;

        void reset() {
            this.next = 1;
        }

        int nextId() {
            return this.next++;
        }
    }

    private static class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final Set<Character> ALLOWED_TAG_SPECIAL_CHARS = Set.of('_', '-', '+', '/', '.', ',');
        private static final Set<String> ALLOWED_TAG_PATTERN_PARTS = Pattern.compile("[A-Za-z0-9]")
                .matcher(new String(ALLOWED_TAG_SPECIAL_CHARS.stream().map(s -> s.toString()).collect(Collectors.joining())))
                .results()
                .map(MatchResult::group)
                .collect(Collectors.toSet());
        private static final Set<String> ALLOWED_TAG_PATTERN_PART_LIST = new TreeSet<>(ALLOWED_TAG_PATTERN_PARTS).subSet(ALLOWED_TAG_PATTERN_PARTS.iterator().next(), false, ALLOWED_TAG_PATTERN_PARTS.iterator().next(), false);

        static TitleTaskPair validateAndNormalizeTitle(String title) {
            Objects.requireNonNull(title, "Title cannot be null");
            TitleTaskPair taskInfo = new TitleTaskPair(title.trim());
            if (taskInfo.title().isEmpty()) throw new IllegalArgumentException("Title cannot be blank after trimming");
            return taskInfo;
        }

        static void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        static LocalDate parseDateOrNull(String dueIso) {
            try {
                return Optional.ofNullable(dueIso).map(dateStr -> LocalDateTime.parse(dateStr, TASK_DATE_FORMATTER).toLocalDate()).orElse(null);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, must be ISO format.", e);
            }
        }

        static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizeTags = new TreeSet<>();
            for (String tag : tags) {
                normalizeTags.addAll(Arrays.stream(tag.split(TAG_DELIMITER_REGEX))
                        .map(str -> str.trim().toLowerCase())
                        .filter(tagValue -> !tagValue.isEmpty())
                        .filter(tagValue -> ALLOWED_TAG_PATTERN_PART_LIST.stream().anyMatch(charVal -> tagValue.contains(charVal)))
                        .collect(Collectors.toSet()));
            }
            return normalizeTags;
        }
    }

    private static class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            return task -> (flag == null || task.isCompleted() == flag);
        }

        Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || task.getDueDate() != null && task.getDueDate().isBefore(before.minusDays(1))) &&
                          (after == null || task.getDueDate() != null && task.getDueDate().isAfter(after.plusDays(1)));
        }
    }

    private static class Sorters {
        static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> (MAX_PRIORITY + 1) - task.getPriority())
                    .thenComparing(Task::getId);
        }
    }

    private static class TitleTaskPair {
        private final String title;
        private final boolean completed;

        TitleTaskPair(String title) {
            this.title = title;
            this.completed = false;
        }

        String title() {
            return title;
        }

        boolean completed() {
            return completed;
        }
    }

    private static final DateTimeFormatter TASK_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final String TAG_DELIMITER_REGEX = "[ ,;]+";
}