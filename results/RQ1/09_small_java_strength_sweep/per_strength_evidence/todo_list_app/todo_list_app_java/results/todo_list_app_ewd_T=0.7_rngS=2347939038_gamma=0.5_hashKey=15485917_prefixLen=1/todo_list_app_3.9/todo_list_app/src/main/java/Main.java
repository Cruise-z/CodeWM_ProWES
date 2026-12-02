import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateTask(
                    validator.normalizeTitle(title),
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags));
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(RuntimeException::new);
            Task updatedTask = validator.validateTask(
                    validator.normalizeTitle(newTitle != null ? newTitle : task.getTitle()),
                    newPriority != null ? validator.validatePriority(newPriority) : task.getPriority(),
                    newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate(),
                    newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags()
            );
            updatedTask.setId(task.getId());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(RuntimeException::new);
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> filter = Filters.defaultFilter();
            if (completed != null) filter = filter.and(Filters.byCompleted(completed));
            if (!Strings.isNullOrEmpty(tag)) filter = filter.and(Filters.byTag(tag));
            if (minPriority != null || maxPriority != null) filter = filter.and(Filters.byPriorityRange(minPriority, maxPriority));
            if (dueBefore != null || dueAfter != null) filter = filter.and(Filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> sorter = sortSpec != null ? parseSorter(sortSpec) : Sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filter)
                    .sorted(sorter)
                    .map(TaskView::from)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return Tasks.summarizer(tasks);
        }

        private Comparator<Task> parseSorter(String sortSpec) {
            // In a more robust solution, we would parse the sortSpec here.
            // Since we don't need this for the given requirements, we just return the default.
            return Sorters.defaultComparator();
        }
    }

    public static class Task {
        private int id;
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
            this.tags = Objects.requireNonNull(tags);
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

        @Override
        public String toString() {
            return "Task{" +
                    "id=" + id +
                    ", title='" + title + '\'' +
                    ", completed=" + completed +
                    ", priority=" + priority +
                    ", dueDate=" + dueDate +
                    ", tags=" + tags +
                    '}';
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate == null ? null : dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
            this.tagsCsv = String.join(",", tags);
        }

        static TaskView from(Task task) {
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), task.getDueDate(), task.getTags());
        }

        @Override
        public String toString() {
            return id + "|" + title + "|" + priority + "|" + dueIso + "|" + completed + "|" + tagsCsv;
        }
    }

    public interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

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
            store.replace(t.getId(), t);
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

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    public static class Validator {
        static DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        String normalizeTitle(String title) {
            String trimmedTitle = title == null ? "" : title.trim();
            if (trimmedTitle.isEmpty()) throw new IllegalArgumentException("Task title cannot be null or blank");
            return trimmedTitle;
        }

        int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Task priority must be between 1 and 5");
            }
            return priority;
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Task due date must be in ISO format yyyy-MM-dd");
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            TreeSet<String> normalizedTags = new TreeSet<>();
            Arrays.stream(tags).forEach(tag -> {
                String trimmedTag = tag.trim().toLowerCase(Locale.US);
                if (!trimmedTag.isBlank()) {
                    normalizedTags.add(trimmedTag);
                }
            });
            return normalizedTags;
        }
    }

    public static class Filters {
        static Predicate<Task> defaultFilter() {
            return task -> true; // No-op filter
        }

        static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return defaultFilter();
            }
            return task -> task.isCompleted() == flag;
        }

        static Predicate<Task> byTag(String tag) {
            String normalizedTag = Validators.INSTANCE.validate().normalizeTags(tag)[0];
            return task -> task.getTags().contains(normalizedTag);
        }

        static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return defaultFilter();
            }
            if (minP != null && maxP != null) {
                return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
            }
            if (minP != null) {
                return task -> task.getPriority() >= minP;
            }
            // else maxP != null
            return task -> task.getPriority() <= maxP;
        }

        static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return defaultFilter();
            }
            if (before != null && after != null) {
                return task -> {
                    LocalDate taskDue = task.getDueDate();
                    return taskDue != null && taskDue.isBefore(before.plusDays(1)) && taskDue.isAfter(after.minusDays(1));
                };
            }
            if (before != null) {
                return task -> {
                    LocalDate taskDue = task.getDueDate();
                    return taskDue != null && taskDue.isBefore(before.plusDays(1));
                };
            }
            // else after != null
            return task -> {
                LocalDate taskDue = task.getDueDate();
                return taskDue != null && taskDue.isAfter(after.minusDays(1));
            };
        }
    }

    public static class Sorters {
        static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }
    }

    public static class Tasks {
        static String summarizer(List<TaskView> tasks) {
            StringBuilder summaryBuilder = new StringBuilder();
            for (TaskView task : tasks) {
                summaryBuilder.append(task.toString()).append('\n');
            }
            if (!summaryBuilder.isEmpty() && summaryBuilder.charAt(summaryBuilder.length() - 1) == '\n') {
                summaryBuilder.deleteCharAt(summaryBuilder.length() - 1);
            }
            return summaryBuilder.toString();
        }
    }

    public static class Strings {
        static boolean isNullOrEmpty(String str) {
            return str == null || str.trim().isEmpty();
        }
    }

    public static class Validators {
        static Validator INSTANCE = new Validator();

        static Validator validate() {
            return INSTANCE;
        }
    }

    public static void main(String[] args) {
    }
}