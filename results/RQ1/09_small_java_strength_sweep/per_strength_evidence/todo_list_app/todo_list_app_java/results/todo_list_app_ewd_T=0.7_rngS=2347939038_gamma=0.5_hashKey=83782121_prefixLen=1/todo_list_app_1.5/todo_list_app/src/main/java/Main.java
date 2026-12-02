import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Intentionally empty, just to fulfill the runtime entry point requirement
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
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.priority = newPriority;
            }

            if (newTitle != null) {
                task.title = validator.normalizeTitle(newTitle);
            }

            if (newDueIso != null) {
                task.dueDate = validator.parseDateOrNull(newDueIso);
            }

            if (newTags != null && newTags.length > 0) {
                task.tags = validator.normalizeTags(newTags);
            }

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> sorter = sortSpec != null ? TaskView.parseSortSpec(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filter)
                    .sorted(sorter)
                    .map(TaskView::new)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(TaskView::toSummary)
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

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            this.tagsCsv = String.join(",", task.getTags());
        }

        public String toSummary() {
            return String.format("%d|%s|%d|%s|%b|%s", id, title, priority, dueIso, completed, tagsCsv);
        }

        public static Comparator<Task> parseSortSpec(String sortSpec) {
            // For simplicity, assume sortSpec is a comma-separated list of fields with optional direction
            // e.g., "dueDate,desc,priority,asc,id,asc"
            return Arrays.stream(sortSpec.split(","))
                    .reduce(Comparator.<Task>naturalOrder(), TaskView::addSortField, Comparator::thenComparing);
        }

        private static Comparator<Task> addSortField(Comparator<Task> comparator, String fieldWithDirection) {
            boolean descending = fieldWithDirection.endsWith(":desc");
            String field = descending ? fieldWithDirection.substring(0, fieldWithDirection.length() - 5) : fieldWithDirection;
            Comparator<Task> fieldComparator = switch (field) {
                case "dueDate" -> Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX));
                case "priority" -> Comparator.comparingInt(Task::getPriority);
                case "id" -> Comparator.comparingInt(Task::getId);
                default -> throw new IllegalArgumentException("Invalid sort field: " + field);
            };
            return descending ? comparator.thenComparing(fieldComparator.reversed()) : comparator.thenComparing(fieldComparator);
        }
    }

    private static class Repository {
        public void reset() {
            throw new UnsupportedOperationException("Subclass responsibility");
        }

        public int create(Task task) {
            throw new UnsupportedOperationException("Subclass responsibility");
        }

        public Optional<Task> findById(int id) {
            throw new UnsupportedOperationException("Subclass responsibility");
        }

        public void update(Task task) {
            throw new UnsupportedOperationException("Subclass responsibility");
        }

        public void delete(int id) {
            throw new UnsupportedOperationException("Subclass responsibility");
        }

        public List<Task> all() {
            throw new UnsupportedOperationException("Subclass responsibility");
        }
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
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(s -> !s.isEmpty())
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
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> (before == null || task.getDueDate() != null && !task.getDueDate().isAfter(before)) &&
                           (after == null || task.getDueDate() != null && !task.getDueDate().isBefore(after));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX))
                    .thenComparing(Comparator.comparingInt(Task::getPriority).reversed())
                    .thenComparingInt(Task::getId);
        }
    }
}