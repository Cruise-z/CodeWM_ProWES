import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Intentionally empty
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
            Set<String> tagSet = validator.normalizeTags(tags);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    dueDate,
                    tagSet
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            repository.findById(id)
                    .ifPresent(task -> {
                        task.setTitle(validator.normalizeTitle(newTitle != null ? newTitle : task.getTitle()));
                        task.setCompleted(task.isCompleted());
                        task.setPriority(newPriority != null ? newPriority : task.getPriority());
                        task.setDueDate(newDueDate);
                        task.setTags(validator.normalizeTags(newTags));
                        repository.update(task);
                    });
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            repository.findById(id)
                    .ifPresent(task -> {
                        task.setCompleted(completed);
                        repository.update(task);
                    });
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = (completed == null) ? task -> true : filters.byCompleted(completed);
            Predicate<Task> byTag = (tag == null || tag.isEmpty()) ? task -> true : filters.byTag(tag);
            Predicate<Task> byPriorityRange = (minPriority == null && maxPriority == null) ?
                    task -> true : filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = (dueAfterIso == null && dueBeforeIso == null) ?
                    task -> true : filters.byDueBounds(
                    (dueAfterIso != null) ? LocalDate.parse(dueAfterIso) : null,
                    (dueBeforeIso != null) ? LocalDate.parse(dueBeforeIso) : null
            );

            Comparator<Task> sorter = (sortSpec == null) ?
                    sorters.defaultComparator() : Comparator.comparing((Function<Task, Comparable>) task -> null);

            return repository.all()
                    .stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriorityRange)
                    .filter(byDueBounds)
                    .sorted(sorter)
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            (task.getDueDate() != null) ? task.getDueDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) : null,
                            String.join(",", task.getTags())
                    )).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed,
                            taskView.tagsCsv))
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
            this.tags = Objects.requireNonNullElse(tags, Collections.emptySet());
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
            this.tags = Objects.requireNonNullElse(tags, Collections.emptySet());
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
        private int currentMaxId = 0;

        @Override
        public void reset() {
            store.clear();
            currentMaxId = 0;
        }

        @Override
        public int create(Task t) {
            store.put(t.getId(), t);
            if (t.getId() > currentMaxId) {
                currentMaxId = t.getId();
            }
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
            if (store.size() == 0) {
                currentMaxId = 0;
            } else {
                currentMaxId = store.values()
                        .stream()
                        .max(Comparator.comparingInt(Task::getId))
                        .map(Task::getId)
                        .orElse(1);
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
            String trimmed = title.trim();
            if (trimmed.isBlank()) {
                throw new IllegalArgumentException("Title cannot be blank or null");
            }
            return trimmed;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isBlank()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date", e);
            }
        }

        public Set<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(s -> !s.isBlank())
                    .distinct()
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int finalMinPriority = (minP == null) ? 1 : minP;
            int finalMaxPriority = (maxP == null) ? 5 : maxP;
            return task -> task.getPriority() >= finalMinPriority && task.getPriority() <= finalMaxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean beforeCondition = (before == null) || (dueDate != null && !dueDate.isAfter(before));
                boolean afterCondition = (after == null) || (dueDate != null && !dueDate.isBefore(after));
                return dueDate != null && beforeCondition && afterCondition;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparing(Task::getId);
        }
    }
}