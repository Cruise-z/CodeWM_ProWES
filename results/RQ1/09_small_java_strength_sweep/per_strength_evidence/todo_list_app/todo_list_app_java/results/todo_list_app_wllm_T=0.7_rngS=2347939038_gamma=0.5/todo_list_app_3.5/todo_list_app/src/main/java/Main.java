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
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newTitle != null) task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) task.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags.length > 0) task.setTags(validator.normalizeTags(newTags));

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Predicate<Task>> predicates = new ArrayList<>();

            if (completed != null) predicates.add(filters.byCompleted(completed));
            if (tag != null) predicates.add(filters.byTag(validator.normalizeTag(tag)));
            if (minPriority != null || maxPriority != null) predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            if (dueBeforeIso != null || dueAfterIso != null) predicates.add(filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            ));

            Predicate<Task> combinedPredicate = predicates.stream()
                    .reduce(Predicate::and)
                    .orElse(task -> true);

            Comparator<Task> comparator = sortSpec != null
                    ? validator.validateSortSpec(sortSpec)
                    : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(combinedPredicate)
                    .sorted(comparator)
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            Optional.ofNullable(task.getDueDate())
                                    .map(DateTimeFormatter.ISO_LOCAL_DATE::format)
                                    .orElse(null),
                            tagsToString(task.getTags())))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed ? "true" : "false",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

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

        public void setTitle(String title) {
            this.title = title;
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

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    public static interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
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

    public static class IdGenerator {
        private int next = 0;

        public void reset() {
            next = 0;
        }

        public int nextId() {
            return ++next;
        }
    }

    public static class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Invalid priority");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(this::normalizeTag)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }

        private String normalizeTag(String tag) {
            return tag.toLowerCase().trim();
        }

        public Comparator<Task> validateSortSpec(String sortSpec) {
            switch (sortSpec.toLowerCase().trim()) {
                // Add more custom sort specs here if needed
                default:
                    return sorters.defaultComparator();
            }
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return task -> completed == null || task.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || (task.getDueDate() != null && !task.getDueDate().isAfter(before))) &&
                         (after == null || (task.getDueDate() != null && !task.getDueDate().isBefore(after)));
        }
    }

    public static class Sorters {
        private static final DateTimeComparator DATE_COMPARATOR = new DateTimeComparator();

        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator
                .comparing(Task::getDueDate, DATE_COMPARATOR)
                .thenComparing((Function<Task, Integer>) Task::getPriority, Comparator.reverseOrder())
                .thenComparingInt(Task::getId);

        private static class DateTimeComparator implements Comparator<LocalDate>, java.io.Serializable {
            @Override
            public int compare(LocalDate o1, LocalDate o2) {
                if (o1 == null) {
                    return o2 == null ? 0 : 1; // Null is considered last
                }
                if (o2 == null) {
                    return -1; // o2 is null, so o1 is earlier
                }
                return o1.compareTo(o2);
            }
        }

        public Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }
    }

    public static void main(String[] args) {}
}