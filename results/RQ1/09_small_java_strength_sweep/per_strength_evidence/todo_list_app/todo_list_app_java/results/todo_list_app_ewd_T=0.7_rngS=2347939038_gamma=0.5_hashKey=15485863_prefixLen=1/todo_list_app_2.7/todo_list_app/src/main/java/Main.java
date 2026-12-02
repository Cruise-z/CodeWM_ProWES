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
                Task updatedTask = validator.validateAndNormalizeTask(
                        newTitle != null ? newTitle : task.getTitle(),
                        newPriority != null ? newPriority : task.getPriority(),
                        newDueIso != null ? newDueIso : task.getDueDateString(),
                        newTags.length > 0 ? newTags : task.getTagsArray()
                );
                updatedTask.setId(id);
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
            Predicate<Task> byCompleted = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> byMinPriority = minPriority != null ? filters.byPriorityRange(minPriority, Integer.MAX_VALUE) : task -> true;
            Predicate<Task> byMaxPriority = maxPriority != null ? filters.byPriorityRange(Integer.MIN_VALUE, maxPriority) : task -> true;
            Predicate<Task> byTag = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> byDueBounds = (dueAfterIso != null || dueBeforeIso != null) 
                ? filters.byDueBounds(
                        validator.parseDateOrNull(dueBeforeIso),
                        validator.parseDateOrNull(dueAfterIso)
                      )
                : task -> true;

            Comparator<Task> comparator = sortSpec != null 
                ? Comparator.comparing(sortSpec)
                : sorters.defaultComparator();

            return repository.all().stream()
                .filter(byCompleted.and(byMinPriority).and(byMaxPriority).and(byTag).and(byDueBounds))
                .sorted(comparator)
                .map(task -> new TaskView(
                        task.getId(),
                        task.getTitle(),
                        task.isCompleted(),
                        task.getPriority(),
                        task.getDueDateString(),
                        task.getTagsAsString()
                ))
                .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                        taskView.id,
                        taskView.title,
                        taskView.priority,
                        taskView.dueIso == null ? "" : taskView.dueIso,
                        taskView.completed,
                        taskView.tagsCsv
                ))
                .collect(Collectors.joining("\n"));
        }
    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public Task(String title, int priority, LocalDate dueDate, Set<String> tags) {
            setTitle(title);
            setPriority(priority);
            setDueDate(dueDate);
            setTags(tags);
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

        private void setTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            this.title = title;
        }

        public boolean isCompleted() {
            return completed;
        }

        private void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public int getPriority() {
            return priority;
        }

        private void setPriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        private void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        private String getDueDateString() {
            return dueDate != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(dueDate) : null;
        }

        public Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        private void setTags(Set<String> tags) {
            this.tags = tags;
        }

        private String[] getTagsArray() {
            return getTags().toArray(new String[0]);
        }

        private String getTagsAsString() {
            return String.join(",", getTags());
        }
    }

    static final class TaskView {
        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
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
        private Map<Integer, Task> store = new HashMap<>();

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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title;
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            try {
                return dueIso != null ? LocalDate.parse(dueIso, DATE_FORMATTER) : null;
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in ISO yyyy-MM-dd format", e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase(Locale.ROOT));
                }
            }
            return normalizedTags;
        }

        Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate parsedDueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task(normalizedTitle, priority, parsedDueDate, normalizedTags);
        }
    }

    static final class Filters {
        private static final Comparator<LocalDate> DATE_COMPARATOR = Comparator.nullsLast(LocalDate::compareTo);

        Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag.toLowerCase(Locale.ROOT).trim());
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            Predicate<LocalDate> byBefore = date -> before == null || DATE_COMPARATOR.compare(date, before) <= 0;
            Predicate<LocalDate> byAfter = date -> after == null || DATE_COMPARATOR.compare(date, after) >= 0;
            return task -> byBefore.test(task.getDueDate()) && byAfter.test(task.getDueDate());
        }
    }

    static final class Sorters {
        private static final Comparator<LocalDate> DATE_COMPARATOR = Comparator.nullsLast(LocalDate::compareTo);

        Comparator<Task> defaultComparator() {
            return Comparator
                .comparing(Task::getDueDate, DATE_COMPARATOR)
                .thenComparingInt(task -> -task.getPriority())
                .thenComparingInt(Task::getId);
        }
    }
}