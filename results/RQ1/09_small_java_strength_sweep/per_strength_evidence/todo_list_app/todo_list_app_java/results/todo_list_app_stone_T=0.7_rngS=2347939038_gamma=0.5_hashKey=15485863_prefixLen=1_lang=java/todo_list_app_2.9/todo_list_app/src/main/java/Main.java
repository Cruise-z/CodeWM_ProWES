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
            Task task = validator.validateAndNormalize(new Task(), title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
            Task task = optionalTask.get();
            task = validator.validateAndNormalize(task, newTitle != null ? newTitle : task.getTitle(),
                                                 newPriority != null ? newPriority : task.getPriority(),
                                                 newDueIso != null ? newDueIso : task.getDueIso(),
                                                 newTags.length > 0 ? newTags : task.getTags().toArray(new String[0]));
            repository.update(task);
        }

        public void delete(int id) {
            Optional<Task> task = repository.findById(id);
            if (!task.isPresent()) {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                    String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> combinedPredicate = filters.buildPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            tasks = tasks.stream()
                         .filter(combinedPredicate)
                         .sorted(sortSpec != null ? buildCustomComparator(sortSpec) : sorters.defaultComparator())
                         .collect(Collectors.toList());
            return tasks.stream()
                        .map(this::convertToTaskView)
                        .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                      taskView.id,
                                                      taskView.title,
                                                      taskView.priority,
                                                      taskView.dueIso != null ? taskView.dueIso : "",
                                                      taskView.completed,
                                                      taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }

        private TaskView convertToTaskView(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueIso();
            view.tagsCsv = String.join(",", task.getTags());
            return view;
        }

        private Comparator<Task> buildCustomComparator(String sortSpec) {
            // Implement custom comparator logic based on sortSpec
            // For simplicity, we are using defaultComparator as a fallback
            return sorters.defaultComparator();
        }
    }

    private static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags = new TreeSet<>();

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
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

        public String getDueIso() {
            return dueDate != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(dueDate) : null;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueIso(String dueIso) {
            this.dueDate = Validator.parseDateOrNull(dueIso);
        }

        public SortedSet<String> getTags() {
            return tags;
        }

        public void setTags(String... tags) {
            this.tags = Validator.normalizeTags(tags);
        }
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;
    }

    private interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            int id = task.getId();
            store.put(id, task);
            return id;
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
        public static String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO yyyy-MM-dd");
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase());
                }
            }
            return normalizedTags;
        }

        public static Task validateAndNormalize(Task task, String title, int priority, String dueIso, String... tags) {
            task.setTitle(normalizeTitle(title));
            validatePriority(priority);
            task.setPriority(priority);
            task.setDueIso(dueIso);
            task.setTags(tags);
            return task;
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
            if (tag == null || tag.trim().isEmpty()) {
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

        public Predicate<Task> byDueBounds(String before, String after) {
            LocalDate dateBefore = Validator.parseDateOrNull(before);
            LocalDate dateAfter = Validator.parseDateOrNull(after);
            if (dateBefore == null && dateAfter == null) {
                return task -> true;
            }
            return task -> (dateBefore == null || task.getDueDate() != null && !task.getDueDate().isAfter(dateBefore)) &&
                           (dateAfter == null || task.getDueDate() != null && !task.getDueDate().isBefore(dateAfter));
        }

        public Predicate<Task> buildPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                             String dueBefore, String dueAfter) {
            return byCompleted(completed)
                    .and(byTag(tag))
                    .and(byPriorityRange(minPriority, maxPriority))
                    .and(byDueBounds(dueBefore, dueAfter));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparingInt(Task::getId);
        }
    }
}