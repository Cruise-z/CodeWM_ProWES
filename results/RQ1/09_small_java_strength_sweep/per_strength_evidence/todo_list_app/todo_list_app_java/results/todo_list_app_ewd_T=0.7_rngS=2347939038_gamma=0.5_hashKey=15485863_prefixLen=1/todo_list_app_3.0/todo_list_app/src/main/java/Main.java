import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, no side effects
    }

    public static final class API {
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
            Task task = validator.validateAndNormalizeTask(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = validator.validateAndNormalizeTask(newTitle, newPriority != null ? newPriority : task.getPriority(),
                        newDueIso, newTags.length == 0 ? task.getTags().toArray(new String[0]) : newTags);
                updatedTask.setId(task.getId());
                updatedTask.setCompleted(task.isCompleted());
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setCompleted(completed);
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> combinedPredicate = filters.buildPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);

            List<Task> filteredTasks = tasks.stream()
                    .filter(combinedPredicate)
                    .sorted(sorters.getComparator(sortSpec))
                    .collect(Collectors.toList());

            return filteredTasks.stream()
                    .map(this::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id, taskView.title, taskView.priority,
                            taskView.dueIso == null ? "" : taskView.dueIso,
                            taskView.completed,
                            taskView.tagsCsv == null ? "" : taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private TaskView convertToTaskView(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueDate() != null ? task.getDueDate().toString() : null;
            view.tagsCsv = String.join(",", task.getTags());
            return view;
        }
    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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

        @Override
        public String toString() {
            return "Task{" +
                    "id=" + id +
                    ", title='" + title + '\'' +
                    ", completed=" + completed +
                    ", priority=" + priority +
                    ", dueDate=" + dueDate +
                    ", tags=" + tags +
                    '}';
        }
    }

    static final class TaskView {
        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;
    }

    static interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static final class InMemoryRepository implements Repository {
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

    static final class IdGenerator {
        private int next = 1;

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    static final class Validator {
        private static final DateTimeFormatter ISO_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            title = Objects.requireNonNullElse(title, "").strip();
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }

            validatePriority(priority);

            LocalDate dueDate = parseDateOrNull(dueIso);

            SortedSet<String> normalizedTags = normalizeTags(tags);

            Task task = new Task();
            task.setTitle(title);
            task.setPriority(priority);
            task.setDueDate(dueDate);
            task.setTags(normalizedTags);

            return task;
        }

        void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException(String.format("Priority must be between %d and %d", MIN_PRIORITY, MAX_PRIORITY));
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            try {
                return dueIso == null ? null : LocalDate.parse(dueIso, ISO_DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in the format yyyy-MM-dd", e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String tag : tags) {
                String trimmedTag = tag.strip().toLowerCase(Locale.ROOT);
                if (!trimmedTag.isEmpty()) {
                    normalizedTags.add(trimmedTag);
                }
            }
            return normalizedTags;
        }
    }

    static final class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag == null || task.isCompleted() == flag;
        }

        Predicate<Task> byTag(String tag) {
            SortedSet<String> normalizedTag = Validator.normalizeTags(tag);
            return task -> !normalizedTag.isEmpty() && task.getTags().stream()
                    .anyMatch(normalizedTag::contains);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        Predicate<Task> byDueBounds(String before, String after) {
            LocalDate dueBefore = Validator.parseDateOrNull(before);
            LocalDate dueAfter = Validator.parseDateOrNull(after);
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate != null) {
                    return (dueBefore == null || dueDate.isEqual(dueBefore) || dueDate.isBefore(dueBefore)) &&
                           (dueAfter == null || dueDate.isEqual(dueAfter) || dueDate.isAfter(dueAfter));
                }
                return dueBefore == null && dueAfter == null;
            };
        }

        Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBefore, String dueAfter) {
            Predicate<Task> combinedPredicate = Predicates.alwaysTrue();
            combinedPredicate = combinedPredicate.and(byCompleted(completed))
                    .and(byTag(tag))
                    .and(byPriorityRange(minPriority, maxPriority))
                    .and(byDueBounds(dueBefore, dueAfter));
            return combinedPredicate;
        }

        private static final class Predicates {
            static <T> Predicate<T> alwaysTrue() {
                return t -> true;
            }
        }
    }

    static final class Sorters {
        Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }

        Comparator<Task> getComparator(String sortSpec) {
            if (sortSpec == null || sortSpec.trim().isEmpty()) {
                return defaultComparator();
            } else {
                throw new IllegalArgumentException("Custom sortSpec is not yet supported");
            }
        }
    }
}