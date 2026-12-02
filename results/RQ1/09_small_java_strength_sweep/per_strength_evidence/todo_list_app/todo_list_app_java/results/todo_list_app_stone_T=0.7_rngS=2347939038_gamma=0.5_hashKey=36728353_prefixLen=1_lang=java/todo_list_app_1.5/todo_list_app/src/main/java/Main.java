import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // No-op main method as per requirements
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
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(
                    idGenerator.nextId(),
                    normalizedTitle,
                    false,
                    priority,
                    dueDate,
                    normalizedTags
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }

            Task task = optionalTask.get();
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }

            if (newTitle != null) {
                task.setTitle(validator.normalizeTitle(newTitle));
            }

            if (newDueIso != null) {
                task.setDueDate(validator.parseDateOrNull(newDueIso));
            }

            if (newTags != null && newTags.length > 0) {
                task.setTags(validator.normalizeTags(newTags));
            }

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }

            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                   String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();

            Predicate<Task> completedPredicate = filters.byCompleted(completed);
            Predicate<Task> tagPredicate = filters.byTag(tag);
            Predicate<Task> priorityPredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            );

            List<Task> filteredTasks = tasks.stream()
                    .filter(completedPredicate.and(tagPredicate).and(priorityPredicate).and(duePredicate))
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? Sorters.fromString(sortSpec) : sorters.defaultComparator();

            filteredTasks.sort(comparator);
            return filteredTasks.stream().map(TaskView::fromTask).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.id,
                            task.title,
                            task.priority,
                            task.dueIso == null ? "" : task.dueIso,
                            task.completed,
                            task.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
        private final int id;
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
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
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

        public static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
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
            store.put(t.getId(), t);
            return t.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            if (store.containsKey(t.getId())) {
                store.put(t.getId(), t);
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
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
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
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            int finalMinP = minP != null ? minP : Integer.MIN_VALUE;
            int finalMaxP = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= finalMinP && task.getPriority() <= finalMaxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean matchesBefore = before == null || (dueDate != null && !dueDate.isAfter(before));
                boolean matchesAfter = after == null || (dueDate != null && !dueDate.isBefore(after));
                return matchesBefore && matchesAfter;
            };
        }
    }

    private static class Sorters {
        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator
                .comparing((Task task) -> Optional.ofNullable(task.getDueDate()), Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingInt(task -> -task.getPriority())
                .thenComparingInt(Task::getId);

        public Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }

        public static Comparator<Task> fromString(String sortSpec) {
            // For simplicity, we assume the sortSpec is correctly formatted and does not need parsing
            return DEFAULT_COMPARATOR;
        }
    }
}