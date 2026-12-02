import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    static class API {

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
            int id = idGenerator.nextId();
            Task task = new Task(id, validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isEmpty()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            if (newPriority != null) validator.validatePriority(newPriority);

            task.setTitle(validator.normalizeTitle(newTitle != null ? newTitle : task.getTitle()));
            task.setPriority(newPriority != null ? newPriority : task.getPriority());
            task.setDueDate(validator.parseDateOrNull(newDueIso));
            task.setTags(newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags());

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isEmpty()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Comparator<Task> sorter = Objects.requireNonNullElse(sortSpecToComparator(sortSpec), sorters.defaultComparator());
            Predicate<Task> filter = buildFilters(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            return repository.all().stream()
                    .filter(filter)
                    .sorted(sorter)
                    .map(toTaskView())
                    .collect(Collectors.toList());
        }

        private Comparator<Task> sortSpecToComparator(String sortSpec) {
            if (sortSpec == null) return null;
            // Assuming sortSpec is in the form of field1:asc,field2:desc,...
            Map<String, Function<Task, ?>> fields = Map.of(
                    "id", Task::getId,
                    "title", Task::getTitle,
                    "priority", Task::getPriority,
                    "dueDate", Task::getDueDate
            );

            Comparator<Task> comparator = null;
            for (String part : sortSpec.split(",")) {
                String[] split = part.split(":");
                if (split.length != 2) continue; // Invalid sort part
                String fieldName = split[0].trim();
                String direction = split[1].trim().toLowerCase();

                Function<Task, ?> fieldExtractor = fields.get(fieldName);
                if (fieldExtractor == null) continue; // Unknown field

                Comparator<Task> fieldComparator = Comparator.comparing((Function<Task, Comparable>) fieldExtractor);
                if ("desc".equals(direction)) fieldComparator = fieldComparator.reversed();

                if (comparator == null) comparator = fieldComparator;
                else comparator = comparator.thenComparing(fieldComparator);
            }
            return comparator;
        }

        private Predicate<Task> buildFilters(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso) {
            Predicate<Task> filter = t -> true;
            if (completed != null) filter = filter.and(filters.byCompleted(completed));
            if (minPriority != null && maxPriority != null) filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            if (tag != null) filter = filter.and(filters.byTag(tag));
            if (dueBeforeIso != null) filter = filter.and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), null));
            if (dueAfterIso != null) filter = filter.and(filters.byDueBounds(null, validator.parseDateOrNull(dueAfterIso)));
            return filter;
        }

        private Function<Task, TaskView> toTaskView() {
            return task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                    task.getPriority(), task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE),
                    String.join(",", task.getTags()));
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView ->
                        String.format("%d|%s|%d|%s|%s|%s",
                                taskView.id, taskView.title, taskView.priority, taskView.dueIso, taskView.completed, taskView.tagsCsv))
                    .collect(Collectors.joining(System.lineSeparator()));
        }
    }

    static class Task {

        private final int id;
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

        int getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        boolean isCompleted() {
            return completed;
        }

        int getPriority() {
            return priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        Set<String> getTags() {
            return tags;
        }

        void setTitle(String title) {
            this.title = title;
        }

        void setPriority(int priority) {
            this.priority = priority;
        }

        void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        void setTags(Set<String> tags) {
            this.tags = tags;
        }

        void setCompleted(boolean completed) {
            this.completed = completed;
        }
    }

    static class TaskView {

        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;
    }

    static interface Repository {

        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {

        private final Map<Integer, Task> store = new LinkedHashMap<>();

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

    static class IdGenerator {

        private int next = 1;

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    static class Validator {

        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        String normalizeTitle(String title) {
            if (title == null) throw new IllegalArgumentException("Title cannot be null.");
            title = title.trim();
            if (title.isBlank()) throw new IllegalArgumentException("Title cannot be blank.");
            return title;
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            if (tags != null) {
                for (String tag : tags) {
                    String norm = tag.trim().toLowerCase(Locale.US);
                    if (!norm.isEmpty()) normalizedTags.add(norm);
                }
            }
            return normalizedTags;
        }
    }

    static class Filters {

        Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) return t -> true;
            return t -> t.isCompleted() == flag;
        }

        Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            tag = tag.toLowerCase(Locale.US);
            return t -> t.getTags().stream().anyMatch(tag::equalsIgnoreCase);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP != null && maxP != null) {
                return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
            }
            if (minP != null) return t -> t.getPriority() >= minP;
            if (maxP != null) return t -> t.getPriority() <= maxP;
            return t -> true;
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before != null && after != null) {
                return t -> compareDateOrNull(t.getDueDate(), after) >= 0 && compareDateOrNull(t.getDueDate(), before) <= 0;
            }
            if (before != null) return t -> compareDateOrNull(t.getDueDate(), before) <= 0;
            if (after != null) return t -> compareDateOrNull(t.getDueDate(), after) >= 0;
            return t -> true;
        }

        private int compareDateOrNull(LocalDate date, LocalDate bound) {
            if (date == null) return bound != null ? 1 : 0;
            if (bound == null) return -1;
            return date.compareTo(bound);
        }
    }

    static class Sorters {

        Comparator<Task> defaultComparator() {
            Comparator<Task> dueDateComparator = Comparator.comparing((Task t) -> t.getDueDate(),
                    Comparator.nullsLast(Comparator.naturalOrder()));
            Comparator<Task> priorityComparator = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> idComparator = Comparator.comparingInt(Task::getId);
            return dueDateComparator.thenComparing(priorityComparator).thenComparing(idComparator);
        }
    }

    static void main(String[] args) {}

    static class MainTest {}  // Keep this empty as the entry point is defined above
}