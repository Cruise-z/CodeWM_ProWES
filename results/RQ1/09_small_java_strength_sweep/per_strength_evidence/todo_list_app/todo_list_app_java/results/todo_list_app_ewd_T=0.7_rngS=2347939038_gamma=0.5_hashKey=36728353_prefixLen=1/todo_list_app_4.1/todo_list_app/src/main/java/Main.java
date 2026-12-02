import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* Main class containing all logic */
class Main {
    private final API api;

    Main() {
        Repository repository = new InMemoryRepository();
        IdGenerator idGenerator = new IdGenerator();
        Validator validator = new Validator();
        Filters filters = new Filters();
        Sorters sorters = new Sorters();
        this.api = new API(repository, idGenerator, validator, filters, sorters);
    }

    public static void main(String[] args) {}

    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API(Repository repository, IdGenerator idGenerator, Validator validator, Filters filters, Sorters sorters) {
            this.repository = repository;
            this.idGenerator = idGenerator;
            this.validator = validator;
            this.filters = filters;
            this.sorters = sorters;
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) throw new NoSuchElementException("Task not found");
            Task existingTask = optionalTask.get();

            Task updatedTask = new Task(
                    id,
                    Objects.requireNonNullElseGet(newTitle, existingTask::getTitle),
                    Objects.requireNonNullElseGet(newPriority, existingTask::getPriority),
                    validator.parseDateOrNull(newDueIso == null ? "" : newDueIso),
                    validator.normalizeTags(newTags)
            );

            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) throw new NoSuchElementException("Task not found");
            Task existingTask = optionalTask.get();

            Task updatedTask = new Task(
                    id,
                    existingTask.getTitle(),
                    existingTask.getPriority(),
                    existingTask.getDueDate(),
                    existingTask.getTags()
            );
            updatedTask.setCompleted(completed);

            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Predicate<Task>> predicates = new ArrayList<>();
            if (completed != null) predicates.add(filters.byCompleted(completed));
            if (tag != null) predicates.add(filters.byTag(tag));
            if (minPriority != null || maxPriority != null) predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            if (dueBeforeIso != null || dueAfterIso != null)
                predicates.add(filters.byDueBounds(
                        validator.parseDateOrNull(dueBeforeIso == null ? "" : dueBeforeIso),
                        validator.parseDateOrNull(dueAfterIso == null ? "" : dueAfterIso)
                ));

            Comparator<Task> comparator = sortSpec == null ? sorters.defaultComparator() : sortSpecComparator(sortSpec);

            List<Task> tasks = repository.all().stream().filter(predicates.stream().reduce(Predicate::and)::orElseTrue).collect(Collectors.toList());
            tasks.sort(comparator);
            return tasks.stream().map(TaskView::new).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView task : tasks) {
                if (sb.length() > 0) sb.append('\n');
                sb.append(task.id).append('|').append(task.title).append('|').append(task.priority).append('|').
                        append(task.dueIso == null ? "" : task.dueIso).append('|').
                        append(task.completed ? "true" : "false").append('|').
                        append(String.join(",", task.tagsCsv));
            }
            return sb.toString();
        }

        private Comparator<Task> sortSpecComparator(String sortSpec) {
            // Implement sortSpec parsing logic if required in future enhancements
            throw new UnsupportedOperationException("sortSpec parsing not implemented");
        }
    }

    private static class Task {
        private final int id;
        private final String title;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;
        private boolean completed;

        public Task(int id, String title, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
            this.completed = false;
        }

        public int getId() { return id; }

        public String getTitle() { return title; }

        public int getPriority() { return priority; }

        public LocalDate getDueDate() { return dueDate; }

        public Set<String> getTags() { return tags; }

        public boolean isCompleted() { return completed; }

        public void setCompleted(boolean completed) { this.completed = completed; }

        @Override
        public String toString() { return id + ": " + title; }

        @Override
        public int hashCode() { return id; }

        @Override
        public boolean equals(Object obj) { return obj instanceof Task && id == ((Task)obj).id; }
    }

    private static class TaskView {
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
            this.dueIso = task.getDueDate() == null ? "" : task.getDueDate().toString();
            this.tagsCsv = String.join(",", task.getTags().stream().sorted().collect(Collectors.toList()));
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
        private final Map<Integer, Task> store = new TreeMap<>();

        @Override
        public void reset() { this.store.clear(); }

        @Override
        public int create(Task t) { this.store.put(t.getId(), t); return t.getId(); }

        @Override
        public Optional<Task> findById(int id) { return Optional.ofNullable(this.store.get(id)); }

        @Override
        public void update(Task t) { this.store.put(t.getId(), t); }

        @Override
        public void delete(int id) { this.store.remove(id); }

        @Override
        public List<Task> all() { return new ArrayList<>(store.values()); }
    }

    private static class IdGenerator {
        private int next = 1;

        public void reset() { this.next = 1; }

        public int nextId() { return next++; }
    }

    private static class Validator {
        public String normalizeTitle(String title) { return title.trim(); }

        public int validatePriority(int priority) { return priority; /* Additional validation as per spec */ }

        public LocalDate parseDateOrNull(String iso) {
            if (iso.isEmpty()) return null;
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;
                return LocalDate.parse(iso, formatter);
            } catch (DateTimeParseException e) { throw new IllegalArgumentException("Invalid date format", e); }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return Collections.emptySortedSet();
            TreeSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) normalizedTags.add(tag.toLowerCase().strip().replaceAll("\\s+", "_"));
            return normalizedTags;
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) { return t -> t.isCompleted() == flag; }

        public Predicate<Task> byTag(String tag) { return t -> t.getTags().contains(tag.toLowerCase()); }

        public Predicate<Task> byPriorityRange(Integer min, Integer max) {
            if (min == null) min = 0; /* Min priority assumed as lowest possible */
            if (max == null) max = 6; /* Max priority assumed as highest possible + 1*/
            final Integer finalMin = min;
            final Integer finalMax = max;
            return t -> t.getPriority() >= finalMin && t.getPriority() <= finalMax;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null) before = LocalDate.MAX;
            if (after == null) after = LocalDate.MIN;
            final LocalDate finalBefore = before;
            final LocalDate finalAfter = after;
            return t -> {
                if (t.getDueDate() == null) return true; /* Null dueDate considered to always be in bounds */
                return !t.getDueDate().isAfter(finalBefore) && !t.getDueDate().isBefore(finalAfter);
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() { return Comparator
                .comparing((Task t) -> Optional.ofNullable(t.getDueDate()), Comparator.naturalOrder().thenComparingInt(o -> o.isPresent() ? 0 : 1))
                .thenComparingInt(Task::getPriority).reversed()
                .thenComparingInt(Task::getId); }

    }
}