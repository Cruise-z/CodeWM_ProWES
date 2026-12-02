import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, but do nothing else.
    }

    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = findAndValidateTask(id);

            if (newTitle != null) {
                task.setTitle(validator.normalizeTitle(newTitle));
            }
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) {
                task.setDueDate(validator.parseDateOrNull(newDueIso));
            }
            if (newTags != null) {
                task.setTags(validator.normalizeTags(newTags));
            }

            repository.update(task);
        }

        public void delete(int id) {
            Task task = findAndValidateTask(id);
            repository.delete(task.getId());
        }

        public void setCompleted(int id, boolean completed) {
            Task task = findAndValidateTask(id);
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> completedPredicate = Filters.byCompleted(completed);
            Predicate<Task> tagPredicate = Filters.byTag(tag);
            Predicate<Task> priorityPredicate = Filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = Filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            );

            Comparator<Task> comparator = Sorters.defaultComparator();
            if (sortSpec != null && !sortSpec.isEmpty()) {
                throw new UnsupportedOperationException("Custom sortSpec not implemented.");
            }

            return repository.all().stream()
                    .filter(completedPredicate.and(tagPredicate).and(priorityPredicate).and(duePredicate))
                    .sorted(comparator)
                    .map(this::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%s|%s",
                            task.id,
                            task.title,
                            task.priority,
                            task.dueIso == null ? "" : task.dueIso,
                            task.completed ? "true" : "false",
                            task.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private Task findAndValidateTask(int id) {
            return repository.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("Task with id " + id + " not found"));
        }

        private TaskView convertToTaskView(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() == null ? null : task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE),
                    String.join(",", task.getTags())
            );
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

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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

    private static class InMemoryRepository implements Repository {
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
                throw new NoSuchElementException("Task with id " + task.getId() + " not found");
            }
        }

        @Override
        public void delete(int id) {
            if (!store.remove(id, store.get(id))) {
                throw new NoSuchElementException("Task with id " + id + " not found");
            }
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
                throw new IllegalArgumentException("Title cannot be null or blank.");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in ISO format yyyy-MM-dd.", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                    .map(tag -> tag.toLowerCase(Locale.ROOT).trim())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // ASCII sort
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            int lowerBound = minP == null ? Integer.MIN_VALUE : minP;
            int upperBound = maxP == null ? Integer.MAX_VALUE : maxP;
            return task -> task.getPriority() >= lowerBound && task.getPriority() <= upperBound;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return false;
                }
                return (after == null || dueDate.compareTo(after) >= 0) && (before == null || dueDate.compareTo(before) <= 0);
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparing(Task::getId);
        }
    }
}