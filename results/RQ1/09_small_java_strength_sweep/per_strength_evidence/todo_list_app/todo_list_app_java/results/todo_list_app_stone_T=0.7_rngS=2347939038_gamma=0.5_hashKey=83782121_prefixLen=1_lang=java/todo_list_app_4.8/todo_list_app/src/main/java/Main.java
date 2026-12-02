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
            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag != null ? tag : "");
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(
                    dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null,
                    dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null
            );

            Comparator<Task> sorter = sortSpec != null && !sortSpec.trim().isEmpty()
                    ? getComparatorFromSpec(sortSpec)
                    : sorters.defaultComparator();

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
                            Optional.ofNullable(task.getDueDate()).map(d -> d.toString()).orElse(null),
                            String.join(",", task.getTags()))
                    )
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%-10s|%5s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse("N/A"),
                            taskView.completed ? "done" : "open",
                            Optional.ofNullable(taskView.tagsCsv).orElse("")
                    ))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> getComparatorFromSpec(String sortSpec) {
            // For simplicity, assume the sortSpec is a comma-separated field names
            // with optional 'asc'/'desc' suffix, similar to SQL syntax.
            // Example: "dueDate desc,title asc"
            String[] specs = sortSpec.split(",");
            Comparator<Task> result = null;

            for (String spec : specs) {
                String trimmedSpec = spec.trim();
                boolean ascending = true;
                if (trimmedSpec.endsWith(" desc")) {
                    trimmedSpec = trimmedSpec.replace(" desc", "").trim();
                    ascending = false;
                } else if (trimmedSpec.endsWith(" asc")) {
                    trimmedSpec = trimmedSpec.replace(" asc", "").trim();
                }

                Comparator<Task> fieldComparator = getFieldComparatorByName(trimmedSpec);
                if (fieldComparator != null) {
                    if (!ascending) {
                        fieldComparator = fieldComparator.reversed();
                    }
                    result = result == null ? fieldComparator : result.thenComparing(fieldComparator);
                }
            }

            return result != null ? result : sorters.defaultComparator();
        }

        private Comparator<Task> getFieldComparatorByName(String field) {
            switch (field) {
                case "dueDate":
                    return Comparator.comparing((Task task) -> task.getDueDate()).thenComparing(Task::getId);
                case "priority":
                    return Comparator.comparingInt(Task::getPriority).reversed().thenComparing(Task::getId);
                case "title":
                    return Comparator.comparing(Task::getTitle).thenComparing(Task::getId);
                case "id":
                    return Comparator.comparingInt(Task::getId);
                default:
                    throw new IllegalArgumentException("Invalid sort field: " + field);
            }
        }
    }

    static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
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

    static class TaskView {
        final int id;
        final String title;
        final boolean completed;
        final int priority;
        final String dueIso;
        final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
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
            currentMaxId = Math.max(currentMaxId, t.getId()) + 1;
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

    static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        public String normalizeTitle(String title) {
            if (title == null || title.isBlank()) {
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
            if (dueIso == null || dueIso.isBlank()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid dueDate format. Expected ISO yyyy-MM-dd", e);
            }
        }

        public Set<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .distinct()
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return __ -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            Set<String> tagSet = new TreeSet<>(Set.of(tag));
            return task -> new TreeSet<>(task.getTags()).equals(tagSet);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return __ -> true;
            }
            return task -> {
                int prio = task.getPriority();
                return (minP == null || prio >= minP) && (maxP == null || prio <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return __ -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                return (after == null || (dueDate != null && !dueDate.isBefore(after)))
                        && (before == null || (dueDate != null && !dueDate.isAfter(before)));
            };
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()).orElse(LocalDate.MAX))
                             .thenComparing(task -> -task.getPriority())
                             .thenComparing(Task::getId);
        }
    }
}