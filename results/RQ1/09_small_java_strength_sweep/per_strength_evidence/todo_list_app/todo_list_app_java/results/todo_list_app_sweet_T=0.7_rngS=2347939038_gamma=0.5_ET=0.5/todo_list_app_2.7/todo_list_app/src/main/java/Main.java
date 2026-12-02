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
                updatedTask.setId(task.getId());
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
            Predicate<Task> predicate = filters.buildPredicate(completed, tag, minPriority, maxPriority, dueBeforeIso, dueAfterIso);
            List<Task> filteredTasks = tasks.stream().filter(predicate).collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream().map(task -> new TaskView(task)).collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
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

    public static void main(String[] args) {
        // Bootstrap code here, if needed in future enhancements
    }

    private static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public Task(String title, int priority, LocalDate dueDate, Set<String> tags) {
            this.title = title;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
            this.completed = false;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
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

        public LocalDate getDueDate() {
            return dueDate;
        }

        public Set<String> getTags() {
            return tags;
        }
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            this.tagsCsv = String.join(",", task.getTags());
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

    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task t) {
            int id = idGenerator.nextId();
            t.setId(id);
            store.put(id, t);
            return id;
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
        private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalize(String title, int priority, String dueIso, String... tags) {
            validatePriority(priority);
            Set<String> normalizedTags = normalizeTags(tags);
            LocalDate dueDate = parseDateOrNull(dueIso);
            return new Task(normalizeTitle(title), priority, dueDate, normalizedTags);
        }

        private String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        private void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO format (yyyy-MM-dd)");
            }
        }

        private SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(tag -> tag.toLowerCase(Locale.ROOT).trim())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minP, Integer maxP, String dueBeforeIso, String dueAfterIso) {
            return byCompleted(completed)
                    .and(byTag(tag))
                    .and(byPriorityRange(minP, maxP))
                    .and(byDueBounds(parseDateOrNull(dueBeforeIso), parseDateOrNull(dueAfterIso)));
        }

        private Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t -> t.isCompleted() == flag;
        }

        private Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
            return t -> t.getTags().contains(normalizedTag);
        }

        private Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            return t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        private Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> (after == null || !t.getDueDate().isBefore(after)) && (before == null || !t.getDueDate().isAfter(before));
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO format (yyyy-MM-dd)");
            }
        }
    }

    private static class Sorters {
        private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()))
                    .thenComparing((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public Comparator<Task> parseSortSpec(String sortSpec) {
            // Implement custom sort parsing if needed in future enhancements
            return defaultComparator();
        }
    }
}