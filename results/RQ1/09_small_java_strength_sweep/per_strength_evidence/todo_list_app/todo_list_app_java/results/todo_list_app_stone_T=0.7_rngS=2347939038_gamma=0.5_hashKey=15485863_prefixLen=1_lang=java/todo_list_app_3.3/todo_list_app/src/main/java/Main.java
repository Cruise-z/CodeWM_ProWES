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

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public String getDueIso() {
            return dueDate != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(dueDate) : null;
        }

        public SortedSet<String> getTags() {
            return tags;
        }

        public void setTags(SortedSet<String> tags) {
            this.tags = tags;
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
        private int next = 0;

        public void reset() {
            next = 0;
        }

        public int nextId() {
            return ++next;
        }
    }

    private static class Validator {
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalize(Task task, String title, int priority, String dueIso, String... tags) {
            task.setTitle(normalizeTitle(title));
            task.setPriority(validatePriority(priority));
            task.setDueDate(parseDateOrNull(dueIso));
            task.setTags(normalizeTags(tags));
            return task;
        }

        public String normalizeTitle(String title) {
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return trimmedTitle;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, ISO_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in ISO yyyy-MM-dd format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String trimmedTag = tag.trim().toLowerCase(Locale.ROOT);
                if (!trimmedTag.isEmpty()) {
                    normalizedTags.add(trimmedTag);
                }
            }
            return normalizedTags;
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
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            return task -> {
                int priority = task.getPriority();
                if (minP != null && priority < minP) {
                    return false;
                }
                if (maxP != null && priority > maxP) {
                    return false;
                }
                return true;
            };
        }

        public Predicate<Task> byDueBounds(String before, String after) {
            LocalDate dueBefore = before != null ? LocalDate.parse(before) : null;
            LocalDate dueAfter = after != null ? LocalDate.parse(after) : null;
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return true;
                }
                if (dueBefore != null && dueDate.isAfter(dueBefore)) {
                    return false;
                }
                if (dueAfter != null && dueDate.isBefore(dueAfter)) {
                    return false;
                }
                return true;
            };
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
                           .thenComparing(Task::getId);
        }
    }
}