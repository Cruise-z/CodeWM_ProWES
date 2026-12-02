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
        private static final IdGenerator idGen = new IdGenerator();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repo.reset();
            idGen.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                idGen.nextId(),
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
                              .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task = new Task(
                id,
                newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle(),
                task.isCompleted(),
                newPriority != null ? validator.validatePriority(newPriority) : task.getPriority(),
                newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate(),
                newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags()
            );
            repo.update(task);
        }

        public static void delete(int id) {
            repo.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repo.findById(id)
                              .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            repo.update(new Task(
                id, task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags()
            ));
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                          String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> predicate = filters.byCompleted(completed)
                                             .and(filters.byTag(tag))
                                             .and(filters.byPriorityRange(minPriority, maxPriority))
                                             .and(filters.byDueBounds(
                                                 validator.parseDateOrNull(dueBeforeIso),
                                                 validator.parseDateOrNull(dueAfterIso)
                                             ));

            Comparator<Task> comparator = sortSpec != null
                ? Task.comparatorFromSpec(sortSpec)
                : sorters.defaultComparator();

            return repo.all().stream()
                      .filter(predicate)
                      .sorted(comparator)
                      .map(Task::toTaskView)
                      .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            StringBuilder summaryBuilder = new StringBuilder();
            for (TaskView taskView : tasks) {
                summaryBuilder.append(taskView.getId()).append("|")
                              .append(taskView.getTitle()).append("|")
                              .append(taskView.getPriority()).append("|")
                              .append(taskView.getDueIso()).append("|")
                              .append(taskView.isCompleted()).append("|")
                              .append(taskView.getTagsCsv()).append("\n");
            }
            if (summaryBuilder.length() > 0) {
                summaryBuilder.setLength(summaryBuilder.length() - 1);
            }
            return summaryBuilder.toString();
        }
    }

    private static class Task {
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
            this.tags = Collections.unmodifiableSet(new TreeSet<>(tags));
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public boolean isCompleted() { return completed; }
        public int getPriority() { return priority; }
        public LocalDate getDueDate() { return dueDate; }
        public Set<String> getTags() { return tags; }

        public static Comparator<Task> comparatorFromSpec(String sortSpec) {
            // Implement sort spec parsing if required
            return defaultComparator();
        }

        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()))
                             .thenComparingInt((Task t) -> -t.getPriority())
                             .thenComparingInt(Task::getId);
        }

        public TaskView toTaskView() {
            return new TaskView(
                id, title, completed, priority, dueDate, tags.stream().collect(Collectors.joining(","))
            );
        }
    }

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = tagsCsv;
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public boolean isCompleted() { return completed; }
        public int getPriority() { return priority; }
        public String getDueIso() { return dueIso; }
        public String getTagsCsv() { return tagsCsv; }
    }

    private interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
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
            if (!store.containsKey(task.getId())) {
                throw new IllegalArgumentException("Task not found");
            }
            store.put(task.getId(), task);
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
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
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

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            String normTag = tag.trim().toLowerCase();
            return t -> t.getTags().contains(normTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            int min = minP != null ? minP : Integer.MIN_VALUE;
            int max = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= min && t.getPriority() <= max;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            LocalDate lowerBound = after != null ? after : LocalDate.MIN;
            LocalDate upperBound = before != null ? before : LocalDate.MAX;
            return t -> Optional.ofNullable(t.getDueDate())
                                .map(date -> date.compareTo(lowerBound) >= 0 && date.compareTo(upperBound) <= 0)
                                .orElse(false);
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()))
                             .thenComparingInt((Task t) -> -t.getPriority())
                             .thenComparingInt(Task::getId);
        }
    }
}