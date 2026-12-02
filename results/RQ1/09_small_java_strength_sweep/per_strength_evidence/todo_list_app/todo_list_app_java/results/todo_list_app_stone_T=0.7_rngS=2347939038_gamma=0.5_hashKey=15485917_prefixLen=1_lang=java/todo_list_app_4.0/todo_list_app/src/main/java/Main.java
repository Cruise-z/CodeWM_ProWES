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
                                task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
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
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date format must be yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            if (tags != null) {
                for (String tag : tags) {
                    if (tag != null && !tag.trim().isEmpty()) {
                        normalizedTags.add(tag.trim().toLowerCase());
                    }
                }
            }
            return normalizedTags;
        }

        public Task createTask(int id, String title, int priority, String dueIso, String... tags) {
            String normTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normTags = normalizeTags(tags);
            return new Task(id, normTitle, false, priority, dueDate, normTags);
        }

        public Task updateTask(int id, String oldTitle, String newTitle, int oldPriority, Integer newPriority, LocalDate oldDueDate, String newDueIso, Set<String> oldTags, String... newTags) {
            String normTitle = newTitle != null ? normalizeTitle(newTitle) : oldTitle;
            int normPriority = newPriority != null ? newPriority : oldPriority;
            validatePriority(normPriority);
            LocalDate newDueDate = newDueIso != null ? parseDateOrNull(newDueIso) : oldDueDate;
            SortedSet<String> normTags = newTags != null ? normalizeTags(newTags) : oldTags;
            return new Task(id, normTitle, false, normPriority, newDueDate, normTags);
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? (t -> true) : (flag ? Task::isCompleted : t -> !t.isCompleted());
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return t -> true;
            }
            String normTag = tag.strip().toLowerCase();
            return t -> t.getTags().contains(normTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return t -> {
                int priority = t.getPriority();
                return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> {
                LocalDate due = t.getDueDate();
                return (before == null || due != null && !before.isBefore(due)) && (after == null || due != null && !after.isAfter(due));
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                             .thenComparingInt(t -> -t.getPriority())
                             .thenComparingInt(Task::getId);
        }
    }
}