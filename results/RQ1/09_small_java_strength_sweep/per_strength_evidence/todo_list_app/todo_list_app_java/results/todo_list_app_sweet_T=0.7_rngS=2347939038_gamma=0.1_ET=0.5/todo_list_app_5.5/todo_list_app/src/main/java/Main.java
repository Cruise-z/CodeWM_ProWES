import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

class Main {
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
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            String normalizedTitle = validator.normalizeTitle(title);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            String normalizedNewTitle = validator.normalizeTitle(newTitle);
            Set<String> normalizedNewTags = validator.normalizeTags(newTags);
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = new Task(existingTask.getId(), normalizedNewTitle, existingTask.isCompleted(),
                    newPriority != null ? newPriority : existingTask.getPriority(),
                    newDueDate != null ? newDueDate : existingTask.getDueDate(),
                    newTags.length > 0 ? normalizedNewTags : existingTask.getTags());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(existingTask.getId(), existingTask.getTitle(), completed,
                    existingTask.getPriority(), existingTask.getDueDate(), existingTask.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                 String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Predicate<Task> filter = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> comparator = sortSpec != null ? Sorters.compile(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filter)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(view -> String.format("%d|%s|%d|%s|%s|%s",
                            view.id, view.title, view.priority, view.dueIso != null ? view.dueIso : "",
                            view.completed ? "done" : "", view.tagsCsv))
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
            this.tags = new TreeSet<>(tags);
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
            return Collections.unmodifiableSet(tags);
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        public static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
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
            if (!store.containsKey(t.getId())) {
                throw new IllegalArgumentException("Task not found");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task not found");
            }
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
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected isoLocalDate. Provided: " + dueIso);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(s -> s.toLowerCase(Locale.ROOT).trim())
                    .filter(s -> !s.isEmpty())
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
            if (tag == null || tag.trim().isEmpty()) {
                return __ -> true;
            }
            String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) &&
                           (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || (task.getDueDate() != null && !task.getDueDate().isAfter(before))) &&
                           (after == null || (task.getDueDate() != null && !task.getDueDate().isBefore(after)));
        }
    }

    static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparing(Task::getId);
        }

        public static Comparator<Task> compile(String sortSpec) {
            // Implementing basic sort specs here, extending it further can be added according to needs.
            Map<String, Comparator<Task>> availableSorts = new HashMap<>();
            availableSorts.put("dueDate", Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())));
            availableSorts.put("priority", Comparator.comparingInt(task -> -task.getPriority()));
            availableSorts.put("id", Comparator.comparingInt(Task::getId));

            for (String sortKey : sortSpec.split(",")) {
                if (!availableSorts.containsKey(sortKey.trim())) {
                    throw new IllegalArgumentException("Unknown sort key in spec provided");
                }
            }

            Comparator<Task> finalComparator = Comparator.nilOrder();
            for (String sortKey : sortSpec.split(",")) {
                finalComparator = finalComparator.thenComparing(availableSorts.get(sortKey.trim()));
            }

            return finalComparator;
        }
    }

    public static void main(String[] args) {
        // Initialization goes here if necessary
    }
}