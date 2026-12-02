import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, intentionally left empty
    }

    public static class API {
        private final InMemoryRepository repository;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;
        private final IdGenerator idGenerator;

        public API() {
            this.repository = new InMemoryRepository();
            this.validator = new Validator();
            this.filters = new Filters();
            this.sorters = new Sorters();
            this.idGenerator = new IdGenerator();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            var normalizedTitle = validator.normalizeTitle(title);
            var dueDate = validator.parseDateOrNull(dueIso);
            var normalizedTags = validator.normalizeTags(tags);
            var id = idGenerator.nextId();
            var task = new Task(id, normalizedTitle, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            var taskOpt = repository.findById(id);
            if (taskOpt.isPresent()) {
                Task existingTask = taskOpt.get();
                String title = newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle();
                int priority = newPriority != null ? validator.validatePriority(newPriority) : existingTask.getPriority();
                LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
                Set<String> tags = newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags();
                Task newTask = new Task(id, title, existingTask.isCompleted(), priority, dueDate, tags);
                repository.update(newTask);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            var taskOpt = repository.findById(id);
            if (taskOpt.isPresent()) {
                Task existingTask = taskOpt.get();
                Task newTask = new Task(existingTask.getId(), existingTask.getTitle(), completed, existingTask.getPriority(),
                                        existingTask.getDueDate(), existingTask.getTags());
                repository.update(newTask);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                  String dueBeforeIso, String dueAfterIso, String sortSpec) {
            var tasks = repository.all().stream();
            Predicate<Task> combinedPredicate = filters.buildPredicate(completed, tag, minPriority, maxPriority, dueBeforeIso, dueAfterIso);
            tasks = tasks.filter(combinedPredicate);
            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                                                  .map(spec -> Comparator.<Task>naturalOrder())
                                                  .orElse(sorters.defaultComparator());
            tasks = tasks.sorted(comparator);
            return tasks.map(TaskView::new).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                        taskView.id,
                                                        taskView.title,
                                                        taskView.priority,
                                                        taskView.dueIso,
                                                        taskView.completed,
                                                        taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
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

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = Optional.ofNullable(task.getDueDate())
                                    .map(d -> DateTimeFormatter.ISO_LOCAL_DATE.format(d))
                                    .orElse(null);
            this.tagsCsv = String.join(",", task.getTags());
        }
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
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new HashMap<>();
        }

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
            store.put(task.getId(), task);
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
        private int next;

        public IdGenerator() {
            this.next = 1;
        }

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
            return title.strip();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5 inclusive");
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
                throw new IllegalArgumentException("Due date must be in the format ISO yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null || tags.length == 0) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                           .map(tag -> tag.strip().toLowerCase(Locale.ROOT))
                           .filter(tag -> !tag.isEmpty())
                           .sorted()
                           .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normTag = tag.strip().toLowerCase(Locale.ROOT);
            return task -> task.getTags().contains(normTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(String before, String after) {
            var beforeOpt = Optional.ofNullable(before).map(Validator::new).flatMap(v -> v.parseDateOrNull(before));
            var afterOpt = Optional.ofNullable(after).map(Validator::new).flatMap(v -> v.parseDateOrNull(after));

            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean withinBound = true;
                if (beforeOpt.isPresent()) {
                    withinBound &= dueDate != null && !dueDate.isAfter(beforeOpt.get());
                }
                if (afterOpt.isPresent()) {
                    withinBound &= dueDate != null && !dueDate.isBefore(afterOpt.get());
                }
                return withinBound;
            };
        }

        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minP, Integer maxP, String dueBefore, String dueAfter) {
            return byCompleted(completed)
                      .and(byTag(tag))
                      .and(byPriorityRange(minP, maxP))
                      .and(byDueBounds(dueBefore, dueAfter));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                           .thenComparingInt(task -> -task.getPriority())
                           .thenComparingInt(Task::getId);
        }
    }
}