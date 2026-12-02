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
                        newDueIso != null ? newDueIso : task.getDueDate() != null ? task.getDueDate().toString() : null,
                        newTags.length > 0 ? newTags : task.getTags().toArray(new String[0])
                );
                updatedTask.setId(task.getId());
                updatedTask.setCompleted(task.isCompleted());
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found");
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
                throw new IllegalArgumentException("Task not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag);
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> comparator = sortSpec != null ? createCustomComparator(sortSpec) : sorters.defaultComparator();

            List<Task> filteredTasks = repository.all().stream()
                    .filter(byCompleted.and(byTag).and(byPriorityRange).and(byDueBounds))
                    .sorted(comparator)
                    .collect(Collectors.toList());

            return filteredTasks.stream()
                    .map(this::convertToTaskView)
                    .collect(Collectors.toList());
        }

        private Comparator<Task> createCustomComparator(String sortSpec) {
            // Implement custom comparator logic based on sortSpec
            throw new UnsupportedOperationException("Custom sorting not yet implemented");
        }

        private TaskView convertToTaskView(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().toString() : null,
                    String.join(",", task.getTags())
            );
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            taskView.dueIso,
                            taskView.completed,
                            taskView.tagsCsv
                    ))
                    .collect(Collectors.joining("\n"));
        }

        private static final class Task {
            private int id;
            private String title;
            private boolean completed;
            private int priority;
            private LocalDate dueDate;
            private SortedSet<String> tags;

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

            public SortedSet<String> getTags() {
                return tags;
            }

            public void setTags(SortedSet<String> tags) {
                this.tags = tags;
            }
        }

        private static final class TaskView {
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

        private interface Repository {
            void reset();
            int create(Task t);
            Optional<Task> findById(int id);
            void update(Task t);
            void delete(int id);
            List<Task> all();
        }

        private static final class InMemoryRepository implements Repository {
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

        private static final class IdGenerator {
            private int next = 1;

            public void reset() {
                next = 1;
            }

            public int nextId() {
                return next++;
            }
        }

        private static final class Validator {
            private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
                String normalizedTitle = normalizeTitle(title);
                validatePriority(priority);
                LocalDate dueDate = parseDateOrNull(dueIso);
                SortedSet<String> normalizedTags = normalizeTags(tags);

                Task task = new Task();
                task.setTitle(normalizedTitle);
                task.setPriority(priority);
                task.setDueDate(dueDate);
                task.setTags(normalizedTags);

                return task;
            }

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
                    return LocalDate.parse(dueIso.trim(), dateFormatter);
                } catch (DateTimeParseException e) {
                    throw new IllegalArgumentException("Invalid date format", e);
                }
            }

            public SortedSet<String> normalizeTags(String... tags) {
                return Arrays.stream(tags)
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toCollection(TreeSet::new));
            }
        }

        private static final class Filters {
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
                String normalizedTag = tag.trim().toLowerCase();
                return task -> task.getTags().contains(normalizedTag);
            }

            public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
                if (minP == null && maxP == null) {
                    return task -> true;
                }
                return task -> {
                    int priority = task.getPriority();
                    return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
                };
            }

            public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
                if (before == null && after == null) {
                    return task -> true;
                }
                return task -> {
                    LocalDate dueDate = task.getDueDate();
                    if (dueDate == null) {
                        return false;
                    }
                    return (before == null || dueDate.isBefore(before.plusDays(1))) && (after == null || dueDate.isAfter(after.minusDays(1)));
                };
            }
        }

        private static final class Sorters {
            public Comparator<Task> defaultComparator() {
                return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparingInt(task -> -task.getPriority())
                        .thenComparingInt(Task::getId);
            }
        }
    }
}