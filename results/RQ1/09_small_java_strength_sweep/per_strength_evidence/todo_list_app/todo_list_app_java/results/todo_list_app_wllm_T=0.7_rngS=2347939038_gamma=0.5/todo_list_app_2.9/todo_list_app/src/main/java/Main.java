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
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title.trim(), false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newTitle != null) {
                task.setTitle(newTitle.trim());
            }
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) {
                LocalDate dueDate = validator.parseDateOrNull(newDueIso);
                task.setDueDate(dueDate);
            }
            if (newTags.length > 0) {
                Set<String> normalizedTags = validator.normalizeTags(newTags);
                task.setTags(normalizedTags);
            }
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

            if (completed != null) {
                predicates.add(filters.byCompleted(completed));
            }
            if (tag != null) {
                Set<String> normalizedTags = validator.normalizeTags(tag);
                if (!normalizedTags.isEmpty()) {
                    predicates.add(filters.byTag(normalizedTags.iterator().next()));
                }
            }
            if (minPriority != null || maxPriority != null) {
                predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
                LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
                predicates.add(filters.byDueBounds(dueBefore, dueAfter));
            }

            Predicate<Task> combinedPredicate = predicates.stream()
                    .reduce(Predicate::and)
                    .orElse(task -> true);

            List<Task> filteredTasks = repository.all().stream()
                    .filter(combinedPredicate)
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? getComparator(sortSpec) : sorters.defaultComparator();
            return filteredTasks.stream()
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        private Comparator<Task> getComparator(String sortSpec) {
            // For simplicity, we assume sortSpec can only be in a predefined format or null for default.
            return sorters.defaultComparator();
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> task.getId() + "|" + task.getTitle() + "|" + task.getPriority() + "|" +
                            Optional.ofNullable(task.getDueIso()).orElse("") + "|" + task.isCompleted() + "|" +
                            Optional.ofNullable(task.getTagsCsv()).orElse(""))
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private int id;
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
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty");
            }
            this.title = title.trim();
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
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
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
            if (tags == null) {
                this.tags = Collections.emptySet();
            } else {
                this.tags = tags.stream()
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(tag -> !tag.isEmpty())
                        .collect(Collectors.toCollection(TreeSet::new)); // SortedSet to maintain order
            }
        }
    }

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = tags.stream().sorted().collect(Collectors.joining(","));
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
            if (!store.containsKey(t.getId())) {
                throw new IllegalArgumentException("Task not found");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task not found");
            }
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
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), ISO_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag != null ? task -> task.isCompleted() == flag : task -> true;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            return task -> task.getTags().contains(tag.trim().toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null) minP = 0; // No lower bound by default
            if (maxP == null) maxP = 6; // No upper bound by default
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null) before = LocalDate.MAX;
            if (after == null) after = LocalDate.MIN;
            return task -> (task.getDueDate() != null || before == LocalDate.MAX || after == LocalDate.MIN) &&
                           (task.getDueDate() == null || (task.getDueDate().isBefore(before) || task.getDueDate().isEqual(before))) &&
                           (task.getDueDate() == null || (task.getDueDate().isAfter(after) || task.getDueDate().isEqual(after)));
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Function<Task, LocalDate>) Task::getDueDate,
                    Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Function<Task, Integer>) Task::getPriority, Comparator.reverseOrder())
                    .thenComparingInt(Task::getId);
        }
    }

    public static void main(String[] args) {}
}