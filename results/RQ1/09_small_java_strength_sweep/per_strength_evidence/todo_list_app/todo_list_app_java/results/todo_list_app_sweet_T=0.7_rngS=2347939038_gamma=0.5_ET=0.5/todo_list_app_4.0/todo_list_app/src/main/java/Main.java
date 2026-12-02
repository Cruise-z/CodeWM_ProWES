import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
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
            Task task = validator.validateAndNormalize(title, priority, dueIso, tags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = validator.validateAndNormalize(
                        newTitle != null ? newTitle : task.getTitle(),
                        newPriority != null ? newPriority : task.getPriority(),
                        newDueIso != null ? newDueIso : (task.getDueDate() != null ? task.getDueDate().toString() : null),
                        newTags.length > 0 ? newTags : task.getTags().toArray(new String[0])
                );
                repository.update(updatedTask);
            }
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setCompleted(completed);
                repository.update(task);
            }
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            List<Predicate<Task>> predicates = new ArrayList<>();

            if (completed != null) {
                predicates.add(filters.byCompleted(completed));
            }
            if (tag != null) {
                predicates.add(filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null;
                LocalDate dueAfter = dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null;
                predicates.add(filters.byDueBounds(dueBefore, dueAfter));
            }

            List<Task> filteredTasks = tasks.stream()
                    .filter(predicates.stream().reduce(Predicate::and).orElse(x -> true))
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? sorters.customComparator(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream()
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> taskView.getId() + "|" + taskView.getTitle() + "|" + taskView.getPriority() + "|" +
                            Optional.ofNullable(taskView.getDueIso()).orElse("") + "|" + taskView.isCompleted() + "|" +
                            taskView.getTagsCsv())
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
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

        public void setTitle(String title) {
            this.title = title;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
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
            this.dueIso = dueDate != null ? dueDate.toString() : null;
            this.tagsCsv = String.join(",", tags);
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

        public String getDueIso() {
            return dueIso;
        }

        public String getTagsCsv() {
            return tagsCsv;
        }
    }

    public static interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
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
        public int create(Task task) {
            store.put(task.getId(), task);
            return task.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            if (store.containsKey(task.getId())) {
                store.put(task.getId(), task);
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
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        private static final DateTimeFormatter ISO_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public Task validateAndNormalize(String title, int priority, String dueIso, String... tags) {
            return new Task(
                    idGenerator.nextId(),
                    normalizeTitle(title),
                    false,
                    validatePriority(priority),
                    parseDateOrNull(dueIso),
                    normalizeTags(tags)
            );
        }

        private String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        private int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), ISO_DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in ISO format (yyyy-MM-dd)", e);
            }
        }

        private SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                    .map(s -> s.toLowerCase(Locale.ROOT).trim())
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag.toLowerCase(Locale.ROOT));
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
        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator
                .comparing((Task t) -> Optional.ofNullable(t.getDueDate()), Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing((Task t) -> -t.getPriority())
                .thenComparing(Task::getId);

        public Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }

        public Comparator<Task> customComparator(String sortSpec) {
            // For simplicity, we assume sortSpec can only have one of the fields mentioned
            switch (sortSpec.toLowerCase(Locale.ROOT)) {
                case "title":
                    return Comparator.comparing(Task::getTitle);
                case "priority":
                    return Comparator.comparingInt(Task::getPriority).reversed();
                case "id":
                    return Comparator.comparingInt(Task::getId);
                default:
                    return DEFAULT_COMPARATOR;
            }
        }
    }

    public static void main(String[] args) {
        // No-op main method, fulfills protocol requirement of returning without side effects
    }
}