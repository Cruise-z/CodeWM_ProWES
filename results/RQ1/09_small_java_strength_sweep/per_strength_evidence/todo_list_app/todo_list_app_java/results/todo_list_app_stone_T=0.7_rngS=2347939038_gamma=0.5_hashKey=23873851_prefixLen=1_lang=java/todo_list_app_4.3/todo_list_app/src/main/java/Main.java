import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class Task {
        private final int id;
        private final String title;
        private boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = new HashSet<>(tags);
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
            return new HashSet<>(tags);
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = (task.getDueDate() != null) ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null;
            this.tagsCsv = String.join(",", task.getTags());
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

    public static class InMemoryRepository implements Repository {
        private final AtomicInteger nextId = new AtomicInteger(1);
        private final Map<Integer, Task> store = new java.util.concurrent.ConcurrentHashMap<>();

        @Override
        public void reset() {
            store.clear();
            nextId.set(1);
        }

        @Override
        public int create(Task task) {
            int id = nextId.getAndIncrement();
            task = new Task(id, task.getTitle(), task.isCompleted(), task.getPriority(), task.getDueDate(), task.getTags());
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

    public static class IdGenerator {
        private int next = 1;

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
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in YYYY-MM-DD format", e);
            }
        }

        public Set<String> normalizeTags(String... tags) {
            NavigableSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.toLowerCase().strip());
                }
            }
            return normalizedTags;
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return task -> task.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(normalizeTag(tag));
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            return task -> {
                int taskPriority = task.getPriority();
                return (minPriority == null || taskPriority >= minPriority) &&
                       (maxPriority == null || taskPriority <= maxPriority);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                return (before == null || dueDate == null || dueDate.isBefore(before.plusDays(1))) &&
                       (after == null || dueDate == null || dueDate.isAfter(after.minusDays(1)));
            };
        }

        private String normalizeTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                throw new IllegalArgumentException("Tag cannot be null or blank");
            }
            return tag.toLowerCase().strip();
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate())
                             .thenComparing(Comparator.comparing(Task::getPriority).reversed())
                             .thenComparing(Task::getId);
        }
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
            String validatedTitle = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> validatedTags = validator.normalizeTags(tags);

            Task task = new Task(-1, validatedTitle, false, priority, dueDate, validatedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> existingTask = repository.findById(id);
            if (existingTask.isPresent()) {
                Task task = existingTask.get();
                String validatedTitle = (newTitle != null) ? validator.normalizeTitle(newTitle) : task.getTitle();
                int validatedPriority = (newPriority != null) ? newPriority : task.getPriority();
                validator.validatePriority(validatedPriority);
                LocalDate dueDate = (newDueIso != null) ? validator.parseDateOrNull(newDueIso) : task.getDueDate();
                Set<String> validatedTags = (newTags != null) ? validator.normalizeTags(newTags) : task.getTags();

                repository.update(new Task(id, validatedTitle, task.isCompleted(), validatedPriority, dueDate, validatedTags));
            } else {
                throw new RuntimeException("Task not found");
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> existingTask = repository.findById(id);
            if (existingTask.isPresent()) {
                Task task = existingTask.get();
                repository.update(new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags()));
            } else {
                throw new RuntimeException("Task not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = (dueBeforeIso != null) ? validator.parseDateOrNull(dueBeforeIso) : null;
            LocalDate dueAfter = (dueAfterIso != null) ? validator.parseDateOrNull(dueAfterIso) : null;

            Predicate<Task> combinedPredicates = filters.byPriorityRange(minPriority, maxPriority)
                                                        .and(filters.byTag(tag))
                                                        .and(filters.byDueBounds(dueBefore, dueAfter));

            if (completed != null) {
                combinedPredicates = combinedPredicates.and(filters.byCompleted(completed));
            }

            Comparator<Task> sortComparator = (sortSpec != null) ? Comparator.comparing(Task::getTitle) : sorters.defaultComparator();

            return repository.all().stream()
                              .filter(combinedPredicates)
                              .sorted(sortComparator)
                              .map(TaskView::new)
                              .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                      .map(task -> String.format("%d|%s|%d|%s|%s|%s",
                              task.id,
                              task.title,
                              task.priority,
                              (task.dueIso != null) ? task.dueIso : "null",
                              task.completed,
                              task.tagsCsv.isEmpty() ? "null" : task.tagsCsv))
                      .collect(Collectors.joining("\n"));
        }
    }

    public static void main(String[] args) {
    }
}