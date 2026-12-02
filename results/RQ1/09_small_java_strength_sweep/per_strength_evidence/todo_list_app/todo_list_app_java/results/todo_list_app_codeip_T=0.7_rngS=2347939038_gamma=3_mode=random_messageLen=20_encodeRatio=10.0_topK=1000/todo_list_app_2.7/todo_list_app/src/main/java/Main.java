import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {}

    public static class API {
        private static final Repository repo = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repo.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            repo.create(task);
            return task.getId();
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Task not found"));
            if (newTitle != null) task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) task.setPriority(validator.validatePriority(newPriority));
            if (newDueIso != null) task.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags.length > 0) task.setTags(validator.normalizeTags(newTags));
            repo.update(task);
        }

        public static void delete(int id) {
            repo.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Task not found"));
            task.setCompleted(completed);
            repo.update(task);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> predicate = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                    .map(Sorters::fromString)
                    .orElseGet(sorters::defaultComparator);

            return repo.all().stream()
                    .filter(predicate)
                    .sorted(comparator)
                    .map(toTaskView())
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(tv -> String.format("%d|%s|%d|%s|%b|%s",
                            tv.id, tv.title, tv.priority, tv.dueIso, tv.completed, tv.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private static Function<Task, TaskView> toTaskView() {
            return t -> new TaskView(
                    t.getId(),
                    t.getTitle(),
                    t.isCompleted(),
                    t.getPriority(),
                    t.getDueDate() != null ? t.getDueDate().toString() : "",
                    t.getTags().stream().collect(Collectors.joining(","))
            );
        }
    }

    private static class Task {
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

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    private static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    private static interface Repository {
        void reset();
        void create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task task) {
            store.put(task.getId(), task);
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
        public String normalizeTitle(String title) {
            if (title == null) throw new IllegalArgumentException("Title cannot be null");
            String trimmed = title.trim();
            if (trimmed.isEmpty()) throw new IllegalArgumentException("Title cannot be empty after trimming");
            return trimmed;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid due date format. Expected ISO format (yyyy-MM-dd)");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(t -> !t.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) return t -> true;
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            String normalizedTag = tag.trim().toLowerCase();
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Predicate<Task> minPredicate = t -> minP == null || t.getPriority() >= minP;
            Predicate<Task> maxPredicate = t -> maxP == null || t.getPriority() <= maxP;
            return minPredicate.and(maxPredicate);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            Predicate<Task> beforePredicate = t -> before == null || Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX).isBefore(before.plusDays(1));
            Predicate<Task> afterPredicate = t -> after == null || Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MIN).isAfter(after.minusDays(1));
            return beforePredicate.and(afterPredicate);
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            Comparator<Task> dueComparator = Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX));
            Comparator<Task> priorityComparator = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> idComparator = Comparator.comparingInt(Task::getId);
            return dueComparator.thenComparing(priorityComparator).thenComparing(idComparator);
        }

        public Comparator<Task> fromString(String sortSpec) {
            // Implement dynamic comparator creation based on sortSpec if required
            // For now, we only support the default sorting
            return defaultComparator();
        }
    }
}