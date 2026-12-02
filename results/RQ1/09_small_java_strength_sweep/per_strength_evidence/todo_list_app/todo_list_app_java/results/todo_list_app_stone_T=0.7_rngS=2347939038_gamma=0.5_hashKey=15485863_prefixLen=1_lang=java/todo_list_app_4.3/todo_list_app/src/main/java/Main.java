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
            Predicate<Task> combinedPredicate = filters.combine(
                Optional.ofNullable(completed).map(filters::byCompleted).orElse(t -> true),
                Optional.ofNullable(tag).filter(s -> !s.isEmpty()).map(validator::normalizeTitle)
                                             .map(filters::byTag).orElse(t -> true),
                Optional.ofNullable(minPriority).flatMap(p -> Optional.ofNullable(maxPriority)
                                                                   .map(mp -> filters.byPriorityRange(p, mp)))
                                                .orElse(t -> true),
                Optional.ofNullable(dueBeforeIso).flatMap(iso -> Optional.ofNullable(validator.parseDateOrNull(iso))
                                                                      .map(d -> filters.byDueBounds(d, null)))
                                                 .orElse(t -> true),
                Optional.ofNullable(dueAfterIso).flatMap(iso -> Optional.ofNullable(validator.parseDateOrNull(iso))
                                                                     .map(d -> filters.byDueBounds(null, d)))
                                                .orElse(t -> true)
            );
            tasks = tasks.filter(combinedPredicate);
            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                                               .flatMap(Sorters::byCustomSpec)
                                               .orElseGet(sorters::defaultComparator);
            tasks = tasks.sorted(comparator);
            return tasks.map(TaskView::new).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                       .map(taskView -> String.join("|", taskView.id, taskView.title, String.valueOf(taskView.priority),
                                                   Optional.ofNullable(taskView.dueIso).orElse(""),
                                                   String.valueOf(taskView.completed), taskView.tagsCsv))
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
            return tags;
        }
    }

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = Optional.ofNullable(task.getDueDate())
                                  .map(d -> d.format(DateTimeFormatter.ISO_LOCAL_DATE)).orElse("");
            this.tagsCsv = String.join(",", task.getTags());
        }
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
        private int next;

        public IdGenerator() {
            this.reset();
        }

        public void reset() {
            this.next = 1;
        }

        public int nextId() {
            return this.next++;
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
                throw new IllegalArgumentException("Priority must be in range [1..5]");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in ISO yyyy-MM-dd format");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return new TreeSet<>(Arrays.stream(tags)
                                     .map(String::strip)
                                     .map(String::toLowerCase)
                                     .filter(s -> !s.isEmpty())
                                     .collect(Collectors.toSet()));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate date = task.getDueDate();
                if (date == null) {
                    return false;
                }
                return (before == null || date.isBefore(before) || date.isEqual(before)) &&
                       (after == null || date.isAfter(after) || date.isEqual(after));
            };
        }

        public Predicate<Task> combine(Predicate<Task>... predicates) {
            return Arrays.stream(predicates).reduce(t -> true, Predicate::and);
        }
    }

    private static class Sorters {
        private static final Comparator<LocalDate> DATE_COMPARATOR = Comparator.nullsLast(Comparator.naturalOrder());

        public Comparator<Task> defaultComparator() {
            return Comparator.comparing(Task::getDueDate, DATE_COMPARATOR)
                             .thenComparingInt(task -> -task.getPriority())
                             .thenComparingInt(Task::getId);
        }

        public Optional<Comparator<Task>> byCustomSpec(String spec) {
            // Implement custom comparator logic here if needed
            return Optional.empty();
        }
    }

    private interface Repository {
        void reset();

        int create(Task t);

        Optional<Task> findById(int id);

        void update(Task t);

        void delete(int id);

        List<Task> all();
    }
}