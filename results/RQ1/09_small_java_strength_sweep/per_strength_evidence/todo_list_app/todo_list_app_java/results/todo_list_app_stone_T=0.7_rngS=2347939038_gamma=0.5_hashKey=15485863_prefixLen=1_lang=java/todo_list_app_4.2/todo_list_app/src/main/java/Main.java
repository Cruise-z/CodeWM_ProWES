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
            taskOpt.ifPresent(task -> {
                Task newTask = new Task(id, task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
                repository.update(newTask);
            });
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> completedFilter = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> tagFilter = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> priorityFilter = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> dueFilter = filters.byDueBounds(
                dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null
            );

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                                                .map(Comparator.comparing(this::customSortOrder))
                                                .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                             .filter(completedFilter.and(tagFilter).and(priorityFilter).and(dueFilter))
                             .sorted(comparator)
                             .map(this::convertToTaskView)
                             .collect(Collectors.toList());
        }

        private TaskView convertToTaskView(Task task) {
            return new TaskView(
                task.getId(),
                task.getTitle(),
                task.isCompleted(),
                task.getPriority(),
                Optional.ofNullable(task.getDueDate())
                        .map(Validator.DATE_FORMATTER::format)
                        .orElse(""),
                String.join(",", task.getTags())
            );
        }

        private String customSortOrder(Task task) {
            return String.format("%tF|%02d|%04d", task.getDueDate(), 99 - task.getPriority(), task.getId());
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
            return tags;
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
            this.reset();
        }

        public void reset() {
            this.next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        private static final Set<String> TAG_IGNORE_CASE_SET = new HashSet<>(Arrays.asList(".", ",", ";", ":"));

        public String normalizeTitle(String title) {
            String result = title.trim();
            if (result.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return result;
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
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in the format yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalized = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String tag : tags) {
                String normTag = tag.trim().toLowerCase();
                if (!normTag.isBlank() && !TAG_IGNORE_CASE_SET.contains(normTag)) {
                    normalized.add(normTag);
                }
            }
            return normalized;
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normTag = tag.trim().toLowerCase();
            return task -> task.getTags().stream()
                              .anyMatch(existingTag -> existingTag.equals(normTag));
        }

        public Predicate<Task> byPriorityRange(Integer min, Integer max) {
            return task -> (min == null || task.getPriority() >= min) &&
                           (max == null || task.getPriority() <= max);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || Optional.ofNullable(task.getDueDate()).map(before::isBefore).orElse(true)) &&
                           (after == null || Optional.ofNullable(task.getDueDate()).map(after::isAfter).orElse(true));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                           .thenComparingInt(task -> 99 - task.getPriority())
                           .thenComparingInt(Task::getId);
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
}