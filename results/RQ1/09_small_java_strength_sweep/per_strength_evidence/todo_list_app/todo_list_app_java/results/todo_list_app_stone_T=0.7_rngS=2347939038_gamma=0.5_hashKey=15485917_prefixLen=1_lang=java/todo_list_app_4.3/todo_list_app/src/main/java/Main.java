import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // No-op, runtime entry point initializes nothing and returns immediately
    }

    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API() {
            this.repository = new InMemoryRepository();
            this.idGenerator = new IdGenerator();
            this.validator = new Validator();
            this.filters = new Filters();
            this.sorters = new Sorters();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.createTask(
                idGenerator.nextId(), 
                title, 
                priority, 
                dueIso, 
                tags
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            Task updatedTask = validator.updateTask(
                id, 
                task.getTitle(), 
                newTitle, 
                task.getPriority(),
                newPriority, 
                task.getDueDate(), 
                newDueIso, 
                task.getTags(), 
                newTags
            );
            repository.update(updatedTask);
        }

        public void delete(int id) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            repository.delete(task.getId());
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            Task updatedTask = new Task(
                id, 
                task.getTitle(), 
                completed, 
                task.getPriority(),
                task.getDueDate(), 
                task.getTags()
            );
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            
            Predicate<Task> filter = tasks -> true;
            filter = filter.and(filters.byCompleted(completed));
            filter = filter.and(filters.byTag(tag));
            filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            filter = filter.and(filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> sorter = sortSpec != null ? Comparator.comparing((Task t) -> t) : sorters.defaultComparator();

            return repository.all()
                            .stream()
                            .filter(filter)
                            .sorted(sorter)
                            .map(task -> new TaskView(
                                task.getId(),
                                task.getTitle(),
                                task.isCompleted(),
                                task.getPriority(),
                                task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE),
                                String.join(",", task.getTags())
                            ))
                            .collect(Collectors.toList());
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

    public static class Task {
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

    public interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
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

    public static class IdGenerator {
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

    public static class Validator {
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date format must be yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                          .map(String::trim)
                          .map(String::toLowerCase)
                          .filter(s -> !s.isEmpty())
                          .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task createTask(int id, String title, int priority, String dueIso, String... tags) {
            String normTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate date = parseDateOrNull(dueIso);
            SortedSet<String> normTags = normalizeTags(tags);
            return new Task(id, normTitle, false, priority, date, normTags);
        }

        public Task updateTask(int id, String oldTitle, String newTitle, int oldPriority, Integer newPriority, LocalDate oldDueDate, String newDueIso, Set<String> oldTags, String... newTags) {
            String title = newTitle == null ? oldTitle : normalizeTitle(newTitle);
            int priority = newPriority == null ? oldPriority : newPriority;
            validatePriority(priority);
            LocalDate date = newDueIso == null ? oldDueDate : parseDateOrNull(newDueIso);
            SortedSet<String> tags = newTags == null ? oldTags : normalizeTags(newTags);
            return new Task(id, title, false, priority, date, tags);
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? (task -> true) : (task -> flag == task.isCompleted());
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String normTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(normTag);
        }

        public Predicate<Task> byPriorityRange(Integer min, Integer max) {
            return task -> {
                int prio = task.getPriority();
                boolean withinMin = min == null || prio >= min;
                boolean withinMax = max == null || prio <= max;
                return withinMin && withinMax;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate date = task.getDueDate();
                boolean onBefore = before == null || (date != null && !date.isAfter(before));
                boolean onAfter = after == null || (date != null && !date.isBefore(after));
                return onBefore && onAfter;
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator
                       .comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                       .thenComparingInt(t -> -t.getPriority())
                       .thenComparingInt(Task::getId);
        }
    }
}