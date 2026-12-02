import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.Map.Entry;
import java.util.regex.Pattern;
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
            validator.validatePriority(priority);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newTitle != null) task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) task.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags.length > 0) task.setTags(validator.normalizeTags(newTags));

            repository.update(task);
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
            List<Predicate<Task>> predicates = new ArrayList<>();

            if (completed != null) predicates.add(filters.byCompleted(completed));
            if (tag != null) predicates.add(filters.byTag(tag));
            if (minPriority != null || maxPriority != null) predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            if (dueBeforeIso != null || dueAfterIso != null) predicates.add(filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            ));

            List<Task> filteredTasks = tasks.stream()
                    .filter(predicates.stream().reduce(Predicate::and).orElse(Predicate::alwaysTrue))
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream()
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().toString() : null,
                            TaskView.joinTags(task.getTags())
                    ))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task ->
                            "%d|%s|%d|%s|%s|%s".
                                    formatted(task.id(),
                                            task.title(),
                                            task.priority(),
                                            Optional.ofNullable(task.dueIso()).orElse(""),
                                            task.completed() ? "true" : "false",
                                            task.tagsCsv()))
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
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

        public int getId() { return id; }
        public String getTitle() { return title; }
        public boolean isCompleted() { return completed; }
        public int getPriority() { return priority; }
        public LocalDate getDueDate() { return dueDate; }
        public Set<String> getTags() { return tags; }

        public void setTitle(String title) { this.title = title; }
        public void setCompleted(boolean completed) { this.completed = completed; }
        public void setPriority(int priority) { this.priority = priority; }
        public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
        public void setTags(Set<String> tags) { this.tags = tags; }
    }

    public static class TaskView {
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

        public int id() { return id; }
        public String title() { return title; }
        public boolean completed() { return completed; }
        public int priority() { return priority; }
        public String dueIso() { return dueIso; }
        public String tagsCsv() { return tagsCsv; }

        public static String joinTags(Set<String> tags) {
            return Optional.ofNullable(tags)
                    .map(ts -> String.join(",", ts))
                    .orElse("");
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
            if (!store.containsKey(t.getId())) throw new IllegalArgumentException("Task not found");
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) throw new IllegalArgumentException("Task not found");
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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title cannot be null or blank");
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(t -> t.toLowerCase().trim())
                    .filter(t -> !t.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return t -> flag == null || t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            tag = tag.toLowerCase().trim();
            return t -> t.getTags().contains(tag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> (before == null || t.getDueDate() != null && t.getDueDate().isBefore(before.plusDays(1))) &&
                       (after == null || t.getDueDate() != null && t.getDueDate().isAfter(after.minusDays(1)));
        }
    }

    static class Sorters {
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public Comparator<Task> defaultComparator() {
            return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public Comparator<Task> parseSortSpec(String sortSpec) {
            if (sortSpec == null || sortSpec.isEmpty()) return defaultComparator();

            return Pattern.compile(",")
                    .splitAsStream(sortSpec)
                    .map(s -> s.split("\\|"))
                    .map(arr -> arr.length == 2 ? switch (arr[0].trim().toLowerCase()) {
                        case "title" -> Comparator.comparing(Task::getTitle, (a, b) -> arr[1].trim().equalsIgnoreCase("asc") ? a.compareTo(b) : b.compareTo(a));
                        case "completed" -> Comparator.comparing(Task::isCompleted, (a, b) -> arr[1].trim().equalsIgnoreCase("asc") ? Boolean.compare(a, b) : Boolean.compare(b, a));
                        case "priority" -> Comparator.comparing(Task::getPriority, (a, b) -> arr[1].trim().equalsIgnoreCase("asc") ? Integer.compare(a, b) : Integer.compare(b, a));
                        case "duedate" -> Comparator.comparing(Task::getDueDate, (a, b) -> arr[1].trim().equalsIgnoreCase("asc") ? Optional.ofNullable(a).orElse(LocalDate.EPOCH).compareTo(Optional.ofNullable(b).orElse(LocalDate.EPOCH)) : Optional.ofNullable(b).orElse(LocalDate.EPOCH).compareTo(Optional.ofNullable(a).orElse(LocalDate.EPOCH)));
                        case "id" -> Comparator.comparingInt(Task::getId);
                        default -> throw new IllegalArgumentException("Unknown sort field: " + arr[0]);
                    } : throw new IllegalArgumentException("Invalid sort specification"))
                    .reduce(Comparator::thenComparing)
                    .orElse(defaultComparator());
        }
    }

    public static void main(String[] args) {
        // Bootstrap code here if any, currently it's a no-op
    }
}