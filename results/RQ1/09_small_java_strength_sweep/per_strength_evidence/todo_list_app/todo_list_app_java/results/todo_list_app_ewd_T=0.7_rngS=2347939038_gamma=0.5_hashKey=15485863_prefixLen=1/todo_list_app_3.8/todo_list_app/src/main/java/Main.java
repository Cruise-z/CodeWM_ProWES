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
                Task updatedTask = validator.validateAndNormalizeTask(newTitle, newPriority != null ? newPriority : task.getPriority(),
                                                                     newDueIso, newTags.length == 0 ? task.getTagsAsArray() : newTags);
                updatedTask.setId(id);
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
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
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> combinedPredicate = filters.buildPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            List<Task> filteredTasks = tasks.stream().filter(combinedPredicate).collect(Collectors.toList());
            Comparator<Task> comparator = sortSpec != null ? parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream()
                                .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                                                            task.getDueIso(), task.getTagsAsString()))
                                .collect(Collectors.toList());
        }

        private Comparator<Task> parseSortSpec(String sortSpec) {
            Comparator<Task> comparator = sorters.defaultComparator();
            for (String spec : sortSpec.split(",")) {
                switch (spec.trim().toLowerCase()) {
                    case "dueasc":
                        comparator = comparator.thenComparing(sorters.byDueAscending()).thenComparing(sorters.byPriorityDescending()).thenComparing(sorters.byIdAscending());
                        break;
                    case "priodesc":
                        comparator = comparator.thenComparing(sorters.byPriorityDescending()).thenComparing(sorters.byDueAscending()).thenComparing(sorters.byIdAscending());
                        break;
                    case "idasc":
                        comparator = comparator.thenComparing(sorters.byIdAscending()).thenComparing(sorters.byDueAscending()).thenComparing(sorters.byPriorityDescending());
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown sort specifier: " + spec);
                }
            }
            return comparator;
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                      taskView.id, taskView.title, taskView.priority, taskView.dueIso,
                                                      taskView.completed, taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }

    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

        private Task() {}

        private Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        private Task setId(int id) {
            this.id = id;
            return this;
        }

        private int getId() {
            return id;
        }

        private Task setTitle(String title) {
            this.title = title;
            return this;
        }

        private String getTitle() {
            return title;
        }

        private Task setCompleted(boolean completed) {
            this.completed = completed;
            return this;
        }

        private boolean isCompleted() {
            return completed;
        }

        private Task setPriority(int priority) {
            this.priority = priority;
            return this;
        }

        private int getPriority() {
            return priority;
        }

        private Task setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        private LocalDate getDueDate() {
            return dueDate;
        }

        private Task setTags(SortedSet<String> tags) {
            this.tags = tags;
            return this;
        }

        private SortedSet<String> getTags() {
            return tags;
        }

        private String[] getTagsAsArray() {
            return getTags().toArray(new String[0]);
        }

        private String getDueIso() {
            return getDueDate() != null ? getDueDate().toString() : "";
        }

    }

    static final class TaskView {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, SortedSet<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = String.join(",", tags);
        }

    }

    interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static final class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();
        private int currentMaxId = 0;

        @Override
        public void reset() {
            store.clear();
            currentMaxId = 0;
        }

        @Override
        public int create(Task task) {
            task.setId(++currentMaxId);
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

    static final class IdGenerator {
        private int next = 0;

        private void reset() {
            next = 0;
        }

        private int nextId() {
            return ++next;
        }

    }

    static final class Validator {

        private Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            title = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task().setTitle(title).setPriority(priority).setDueDate(dueDate).setTags(normalizedTags);
        }

        private String normalizeTitle(String title) {
            title = title.trim();
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Task title must not be blank");
            }
            return title;
        }

        private void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Task priority must be between 1 and 5");
            }
        }

        private LocalDate parseDateOrNull(String dueIso) {
            try {
                return dueIso == null || dueIso.trim().isEmpty() ? null : LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in the format ISO yyyy-MM-dd");
            }
        }

        private SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalized = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            for (String tag : tags) {
                String normTag = tag.trim().toLowerCase();
                if (!normTag.isEmpty()) {
                    normalized.add(normTag);
                }
            }
            return normalized;
        }

    }

    static final class Filters {

        private Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true; // no filter
            } else {
                return task -> task.isCompleted() == flag;
            }
        }

        private Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true; // no filter
            } else {
                String normTag = tag.trim().toLowerCase();
                return task -> task.getTags().stream().anyMatch(existingTag -> existingTag.equals(normTag));
            }
        }

        private Predicate<Task> byPriorityRange(Integer min, Integer max) {
            if (min == null && max == null) {
                return task -> true; // no filter
            } else if (min == null) {
                return task -> task.getPriority() <= max;
            } else if (max == null) {
                return task -> task.getPriority() >= min;
            } else {
                return task -> task.getPriority() >= min && task.getPriority() <= max;
            }
        }

        private Predicate<Task> byDueBounds(String before, String after) {
            LocalDate beforeDate = Validator.parseDateOrNull(before);
            LocalDate afterDate = Validator.parseDateOrNull(after);
            if (beforeDate == null && afterDate == null) {
                return task -> true; // no filter
            } else if (beforeDate == null) {
                return task -> compareDueDates(task.getDueDate(), afterDate) >= 0;
            } else if (afterDate == null) {
                return task -> compareDueDates(task.getDueDate(), beforeDate) <= 0;
            } else {
                return task -> compareDueDates(task.getDueDate(), afterDate) >= 0 && compareDueDates(task.getDueDate(), beforeDate) <= 0;
            }
        }

        private int compareDueDates(LocalDate date1, LocalDate date2) {
            if (date1 == null) {
                return 1;
            } else if (date2 == null) {
                return -1;
            } else {
                return date1.compareTo(date2);
            }
        }

        private Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBefore, String dueAfter) {
            Predicate<Task> byCompletedPredicate = byCompleted(completed);
            Predicate<Task> byTagPredicate = byTag(tag);
            Predicate<Task> byPriorityRangePredicate = byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBoundsPredicate = byDueBounds(dueBefore, dueAfter);
            return task -> byCompletedPredicate.test(task) && byTagPredicate.test(task) && byPriorityRangePredicate.test(task) && byDueBoundsPredicate.test(task);
        }

    }

    static final class Sorters {

        private Comparator<Task> defaultComparator() {
            return comparingDue().thenComparing(compareByPriorityDesc()).thenComparing(compareByIdAsc());
        }

        private Comparator<Task> byDueAscending() {
            return comparingDue();
        }

        private Comparator<Task> byPriorityDescending() {
            return compareByPriorityDesc();
        }

        private Comparator<Task> byIdAscending() {
            return compareByIdAsc();
        }

        private Comparator<Task> comparingDue() {
            Comparator<LocalDate> localDateComparator = Comparator.nullsLast(LocalDate::compareTo);
            return Comparator.comparing(Task::getDueDate, localDateComparator);
        }

        private Comparator<Task> compareByPriorityDesc() {
            return Comparator.comparingInt(Task::getPriority).reversed();
        }

        private Comparator<Task> compareByIdAsc() {
            return Comparator.comparingInt(Task::getId);
        }

    }

}