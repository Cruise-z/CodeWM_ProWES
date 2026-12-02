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
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newNormalizedTags = validator.normalizeTags(newTags);
            Task updatedTask = new Task(task.getId(), newTitle, task.isCompleted(), newPriority, newDueDate, newNormalizedTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> allFilters = 
                filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));
            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();
            return tasks.stream()
                        .filter(allFilters)
                        .sorted(comparator)
                        .map(TaskView::fromTask)
                        .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                                                      taskView.id,
                                                      taskView.title,
                                                      taskView.priority,
                                                      taskView.dueIso != null ? taskView.dueIso : "",
                                                      taskView.completed ? "true" : "false",
                                                      taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = Validator.normalizeTitle(title);
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = new TreeSet<>(tags);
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

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        public static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    private static class Repository {
        abstract void reset();
        abstract int create(Task t);
        abstract Optional<Task> findById(int id);
        abstract void update(Task t);
        abstract void delete(int id);
        abstract List<Task> all();
    }

    private static class InMemoryRepository extends Repository {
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
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        public static String normalizeTitle(String title) {
            Objects.requireNonNull(title, "Title cannot be null");
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return trimmedTitle;
        }

        public static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, must be ISO YYYY-MM-DD");
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
                if (!normalizedTag.isEmpty()) {
                    normalizedTags.add(normalizedTag);
                }
            }
            return normalizedTags;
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
            String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            int actualMinP = minP != null ? minP : Integer.MIN_VALUE;
            int actualMaxP = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= actualMinP && t.getPriority() <= actualMaxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> {
                LocalDate dueDate = t.getDueDate();
                if (dueDate == null) {
                    return false;
                }
                boolean beforeCondition = before == null || dueDate.isBefore(before) || dueDate.isEqual(before);
                boolean afterCondition = after == null || dueDate.isAfter(after) || dueDate.isEqual(after);
                return beforeCondition && afterCondition;
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                .comparing((Task t) -> Optional.ofNullable(t.getDueDate()))
                .thenComparingInt((Task t) -> -t.getPriority())
                .thenComparingInt(Task::getId);
        }

        public static Comparator<Task> parseSortSpec(String sortSpec) {
            // This method can be expanded to handle custom sort specs,
            // but since there's no specification, we return the default for now.
            return defaultComparator();
        }
    }

    public static void main(String[] args) {
        // Bootstrap the application.
    }
}