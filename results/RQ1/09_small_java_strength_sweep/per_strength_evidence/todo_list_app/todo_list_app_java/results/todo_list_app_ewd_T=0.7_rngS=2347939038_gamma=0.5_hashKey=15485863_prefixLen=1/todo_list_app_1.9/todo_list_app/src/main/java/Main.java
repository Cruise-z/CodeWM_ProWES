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
            Task existingTask = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(newTitle, newPriority != null ? newPriority : existingTask.getPriority(),
                                                                newDueIso != null ? newDueIso : existingTask.getDueDateStr(), newTags);
            updatedTask.setId(id);
            updatedTask.setCompleted(existingTask.isCompleted());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> completedPredicate = filters.byCompleted(completed);
            Predicate<Task> tagPredicate = filters.byTag(tag);
            Predicate<Task> priorityPredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> comparator = sortSpec != null ? Comparator.comparing(Task::toString)
                                                           : sorters.defaultComparator();

            List<Task> filteredTasks = repository.all().stream()
                                                .filter(completedPredicate)
                                                .filter(tagPredicate)
                                                .filter(priorityPredicate)
                                                .filter(duePredicate)
                                                .sorted(comparator)
                                                .collect(Collectors.toList());

            return filteredTasks.stream()
                                .map(this::convertToTaskView)
                                .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                       taskView.id, taskView.title, taskView.priority,
                                                       taskView.dueIso != null ? taskView.dueIso : "", taskView.completed,
                                                       taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }

        private TaskView convertToTaskView(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueDateStr();
            view.tagsCsv = String.join(",", task.getTags());
            return view;
        }
    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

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

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }

        public String getDueDateStr() {
            return dueDate != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(dueDate) : null;
        }

        @Override
        public String toString() {
            return new StringBuilder()
                    .append(getDueDate()).append("|")
                    .append(priority).append("|")
                    .append(id)
                    .toString();
        }
    }

    static final class TaskView {
        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;
    }

    interface Repository {
        void reset();
        void create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static final class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task t) {
            store.put(t.getId(), t);
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            store.put(t.getId(), t);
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
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static final class Validator {
        private static final Set<String> EMPTY_TAGS = Collections.emptySet();

        public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            title = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            Set<String> normalizedTags = normalizeTags(tags);

            Task task = new Task();
            task.setTitle(title);
            task.setPriority(priority);
            task.setDueDate(dueDate);
            task.setTags(normalizedTags);
            task.setCompleted(false);
            return task;
        }

        public String normalizeTitle(String title) {
            title = title != null ? title.trim() : "";
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title;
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
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null || tags.length == 0) {
                return EMPTY_TAGS;
            }
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase(Locale.US));
                }
            }
            return normalizedTags;
        }
    }

    static final class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            tag = tag != null ? tag.trim().toLowerCase(Locale.US) : null;
            return tag == null ? t -> true : t.getTags().contains(tag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                return (before == null || dueDate != null && !dueDate.isAfter(before)) &&
                       (after == null || dueDate != null && !dueDate.isBefore(after));
            };
        }
    }

    static final class Sorters {
        private static final Comparator<Task> DUE_DATE_COMPARATOR = Comparator.nullsLast(Comparator.comparing(Task::getDueDate));
        private static final Comparator<Task> PRIORITY_COMPARATOR = Comparator.comparingInt(Task::getPriority).reversed();
        private static final Comparator<Task> ID_COMPARATOR = Comparator.comparingInt(Task::getId);

        public Comparator<Task> defaultComparator() {
            return DUE_DATE_COMPARATOR.thenComparing(PRIORITY_COMPARATOR).thenComparing(ID_COMPARATOR);
        }
    }
}