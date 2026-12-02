
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;

public class Main {

    public static class API {

        private final Repository repository = new InMemoryRepository();
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();
        private final IdGenerator idGenerator = new IdGenerator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);
            int id = idGenerator.nextId();
            Task task = new Task(id, normalizedTitle, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }
            Task task = optionalTask.get();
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
            if (newTags != null) {
                task.tags = validator.normalizeTags(newTags);
            }
            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }
            Task task = optionalTask.get();
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompletedPred = Optional.ofNullable(completed).map(filters::byCompleted).orElse(x -> true);
            Predicate<Task> byTagPred = Optional.ofNullable(tag).map(validator::normalizeTitle).map(filters::byTag).orElse(x -> true);
            Predicate<Task> byPriorityPred = Optional.of(minPriority).flatMap(mp -> Optional.of(maxPriority).map(mp -> filters.byPriorityRange(mp, mp))).orElse(x -> true);
            Predicate<Task> byDueBeforePred = Optional.ofNullable(dueBeforeIso).map(validator::parseDateOrNull).map(filters::byDueBeforeInclusive).orElse(x -> true);
            Predicate<Task> byDueAfterPred = Optional.ofNullable(dueAfterIso).map(validator::parseDateOrNull).map(filters::byDueAfterInclusive).orElse(x -> true);

            Comparator<Task> sorter = Optional.ofNullable(sortSpec).map(sorters::customComparator).orElse(sorters.defaultComparator());

            List<Task> allTasks = repository.all();
            List<Task> filteredAndSortedTasks = allTasks.stream()
                    .filter(byCompletedPred.and(byTagPred).and(byPriorityPred).and(byDueBeforePred).and(byDueAfterPred))
                    .sorted(sorter)
                    .toList();

            return filteredAndSortedTasks.stream().map(TaskView::fromTask).toList();
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView taskView : tasks) {
                if (sb.length() > 0) sb.append('\n');
                sb.append(taskView.id)
                        .append("|").append(taskView.title)
                        .append("|").append(taskView.priority)
                        .append("|").append(Optional.ofNullable(taskView.dueIso).orElse(""))
                        .append("|").append(taskView.completed ? "true" : "false")
                        .append("|").append(String.join(",", Optional.ofNullable(taskView.tagsCsv).orElse("").split(",")));
            }
            return sb.toString();
        }
    }

    static class Task {

        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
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

        SortedSet<String> getTags() {
            return tags;
        }
    }

    static class TaskView {

        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() == null ? null : task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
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

        private final Map<Integer, Task> store = new HashMap<>();
        private int counter = 0;

        @Override
        public void reset() {
            store.clear();
            counter = 0;
        }

        @Override
        public int create(Task t) {
            int id = counter++;
            t.id = id;
            store.put(id, t);
            return id;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            if (store.containsKey(t.id)) {
                store.put(t.id, t);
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
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null");
            }
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty or blank");
            }
            return trimmedTitle;
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO 8601 date format", e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase());
                }
            }
            return normalizedTags;
        }
    }

    static class Filters {

        Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return x -> true;
            }
            return x -> x.completed == flag;
        }

        Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return x -> true;
            }
            tag = tag.toLowerCase();
            return x -> x.getTags().contains(tag);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return x -> true;
            }
            if (minP != null && maxP != null) {
                return x -> x.getPriority() >= minP && x.getPriority() <= maxP;
            }
            if (minP != null) {
                return x -> x.getPriority() >= minP;
            }
            if (maxP != null) {
                return x -> x.getPriority() <= maxP;
            }
            return x -> true;
        }

        Predicate<Task> byDueBeforeInclusive(LocalDate date) {
            if (date == null) {
                return x -> true;
            }
            return x -> Optional.ofNullable(x.getDueDate()).map(x.getDueDate().compareTo(date) <= 0).orElse(false);
        }

        Predicate<Task> byDueAfterInclusive(LocalDate date) {
            if (date == null) {
                return x -> true;
            }
            return x -> Optional.ofNullable(x.getDueDate()).map(x.getDueDate().compareTo(date) >= 0).orElse(false);
        }
    }

    static class Sorters {

        private static final Comparator<LocalDate> NULLS_LAST_COMPARATOR = Comparator.nullsLast(Comparator.naturalOrder());

        private static final Comparator<Task> COMPARATOR_DUE_ASC_NULLS_LAST = Comparator.comparing(Task::getDueDate, NULLS_LAST_COMPARATOR);

        private static final Comparator<Task> COMPARATOR_PRIORITY_DESC_ID_ASC = COMPARATOR_DUE_ASC_NULLS_LAST
                .thenComparing((Task x) -> -x.getPriority())  // reverse priority order
                .thenComparing(Task::getId);

        Comparator<Task> defaultComparator() {
            return COMPARATOR_PRIORITY_DESC_ID_ASC;
        }

        Comparator<Task> customComparator(String spec) {
            // For simplicity, assume the custom spec is in the form of 'due,asc|priority,desc|id,asc'
            // This would need to be expanded to support different formats as needed
            // Currently defaultComparator() is always used for simplicity in this task
            return defaultComparator();
        }
    }

    static void main(String[] args) {
        // Thin runtime bootstrap, does nothing except return
    }
}