import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private static final API api = new API();

    public static void main(String[] args) {
        // Bootstrap the application, can be used to initialize resources if needed
    }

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
            String normalizedTitle = validator.normalizeTitle(title);
            Set<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOpt = repository.findById(id);
            if (taskOpt.isEmpty()) {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }

            Task task = taskOpt.get();
            String updatedTitle = newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle();
            int updatedPriority = newPriority != null ? validator.validatePriority(newPriority) : task.getPriority();
            LocalDate updatedDueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate();
            Set<String> updatedTags = newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags();

            Task updatedTask = new Task(task.getId(), updatedTitle, task.isCompleted(), updatedPriority, updatedDueDate, updatedTags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> taskOpt = repository.findById(id);
            if (taskOpt.isEmpty()) {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }

            Task task = taskOpt.get();
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();

            Predicate<Task> completedPredicate = filters.byCompleted(completed);
            Predicate<Task> tagPredicate = filters.byTag(tag);
            Predicate<Task> priorityPredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> dueBoundsPredicate = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));

            List<Task> filteredTasks = tasks.stream()
                    .filter(completedPredicate)
                    .filter(tagPredicate)
                    .filter(priorityPredicate)
                    .filter(dueBoundsPredicate)
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? Comparator.comparing(Task::getId) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream()
                    .map(Main::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(tv -> String.format("%d|%s|%d|%s|%s|%s",
                            tv.id,
                            tv.title,
                            tv.priority,
                            tv.dueIso != null ? tv.dueIso : "",
                            tv.completed ? "true" : "false",
                            tv.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private static TaskView convertToTaskView(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                    String.join(",", task.getTags())
            );
        }
    }

    static class Task {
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
            this.tags = Collections.unmodifiableSet(tags);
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

    static class TaskView {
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

    interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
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
            } else {
                throw new IllegalArgumentException("Task not found with id: " + task.getId());
            }
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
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
                throw new IllegalArgumentException("Invalid ISO date format: " + dueIso);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(tag -> tag.toLowerCase(Locale.ROOT).trim())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // ASCII sort
        }
    }

    static class Filters {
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
            String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            if (minPriority == null && maxPriority == null) {
                return task -> true;
            }
            int effectiveMin = minPriority != null ? minPriority : Integer.MIN_VALUE;
            int effectiveMax = maxPriority != null ? maxPriority : Integer.MAX_VALUE;
            return task -> task.getPriority() >= effectiveMin && task.getPriority() <= effectiveMax;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            LocalDate effectiveBefore = before != null ? before : LocalDate.MAX;
            LocalDate effectiveAfter = after != null ? after : LocalDate.MIN;
            return task -> (task.getDueDate() == null || task.getDueDate().compareTo(effectiveBefore) <= 0)
                    && (task.getDueDate() == null || task.getDueDate().compareTo(effectiveAfter) >= 0);
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate)
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparing(Task::getId);
        }
    }
}