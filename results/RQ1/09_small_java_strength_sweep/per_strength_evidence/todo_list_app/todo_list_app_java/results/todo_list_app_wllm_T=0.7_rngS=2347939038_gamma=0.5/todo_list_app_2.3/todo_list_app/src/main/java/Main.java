import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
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
            Task task = validator.validateAndNormalize(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = validator.validateAndNormalize(
                    Optional.ofNullable(newTitle).orElse(task.getTitle()),
                    Optional.ofNullable(newPriority).orElse(task.getPriority()),
                    Optional.ofNullable(newDueIso),
                    Optional.ofNullable(newTags).orElseGet(task.getTags()::toArray));

            updatedTask.setId(id);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> predicate = filters.buildPredicate(completed, tag, minPriority, maxPriority, dueBeforeIso, dueAfterIso);
            List<Task> filteredTasks = tasks.stream()
                    .filter(predicate)
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream()
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> task.getId() + "|" + task.getTitle() + "|" + task.getPriority() +
                            "|" + Optional.ofNullable(task.getDueIso()).orElse("") + "|" + task.isCompleted() +
                            "|" + task.getTagsCsv())
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        // Getters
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
            return Collections.unmodifiableSet(tags);
        }

        // Setters
        public void setId(int id) {
            this.id = id;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = tags.stream().sorted().collect(Collectors.joining(","));
        }

        // Getters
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

        public String getDueIso() {
            return dueIso;
        }

        public String getTagsCsv() {
            return tagsCsv;
        }
    }

    public static interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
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
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalize(String title, int priority, String dueIso, String... tags) {
            validatePriority(priority);
            Task task = new Task();
            task.setTitle(normalizeTitle(title));
            task.setPriority(priority);
            task.setDueDate(parseDateOrNull(dueIso));
            task.setTags(normalizeTags(tags));
            return task;
        }

        private String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty");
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
                return LocalDate.parse(dueIso.trim(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso);
            }
        }

        private Set<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // SortedSet
        }
    }

    public static class Filters {
        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minPriority, Integer maxPriority, String dueBeforeIso, String dueAfterIso) {
            return byCompleted(completed)
                    .and(byTag(tag))
                    .and(byPriorityRange(minPriority, maxPriority))
                    .and(byDueBounds(parseDateOrNull(dueBeforeIso), parseDateOrNull(dueAfterIso)));
        }

        private Predicate<Task> byCompleted(Boolean completed) {
            if (completed == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == completed;
        }

        private Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            String normalizedTag = tag.toLowerCase().trim();
            return t -> t.getTags().contains(normalizedTag);
        }

        private Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            if (minPriority == null && maxPriority == null) {
                return t -> true;
            }
            return t -> (minPriority == null || t.getPriority() >= minPriority) &&
                          (maxPriority == null || t.getPriority() <= maxPriority);
        }

        private Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> (before == null || t.getDueDate() != null && !t.getDueDate().isAfter(before)) &&
                          (after == null || t.getDueDate() != null && !t.getDueDate().isBefore(after));
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso);
            }
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Function<Task, LocalDate>) Task::getDueDate)
                    .thenComparing((Function<Task, Integer>) Task::getPriority, Comparator.reverseOrder())
                    .thenComparingInt(Task::getId);
        }

        public Comparator<Task> parseSortSpec(String sortSpec) {
            // Simple parsing for now, assuming sortSpec is well-formed
            String[] parts = sortSpec.split(",");
            Comparator<Task> comparator = null;

            for (String part : parts) {
                boolean ascending = !part.startsWith("-");
                String field = part.strip().replace("-", "");

                Comparator<Task> fieldComparator;
                switch (field) {
                    case "id":
                        fieldComparator = Comparator.comparingInt(Task::getId);
                        break;
                    case "title":
                        fieldComparator = Comparator.comparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER);
                        break;
                    case "completed":
                        fieldComparator = Comparator.comparing(Task::isCompleted);
                        break;
                    case "priority":
                        fieldComparator = Comparator.comparingInt(Task::getPriority);
                        break;
                    case "dueDate":
                        fieldComparator = Comparator.comparing((Function<Task, LocalDate>) Task::getDueDate);
                        break;
                    case "tags":
                        fieldComparator = Comparator.comparing(Task::getTags);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown sort field: " + field);
                }

                if (!ascending) {
                    fieldComparator = fieldComparator.reversed();
                }

                comparator = comparator == null ? fieldComparator : comparator.thenComparing(fieldComparator);
            }

            return comparator;
        }
    }

    public static void main(String[] args) {
        // No-op, intended to be a no-side-effect runtime entry point
    }
}