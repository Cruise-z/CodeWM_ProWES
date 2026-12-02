import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final Comparator<Task> DEFAULT_COMPARATOR = 
        Comparator.comparing((Task t) -> t.dueDate().orElse(LocalDate.MAX)).thenComparingInt(t -> -t.priority()).thenComparingInt(Task::id);

    static API API = new API(new InMemoryRepository(), new IdGenerator(), new Validator(), new Filters(), new Sorters());

    public static void main(String[] args) {
    }

    static class API {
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
            Task task = new Task(idGenerator.nextId(), validator.normalizeTitle(title), priority, validator.parseDateOrNull(dueIso),
                               validator.normalizeTags(tags));
            validator.validateTask(task);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOpt = repository.findById(id);
            if (taskOpt.isEmpty()) {
                throw new NoSuchElementException("Task not found");
            }

            Task task = taskOpt.get();
            Task updatedTask = new Task(task.id(), validator.normalizeTitle(newTitle), newPriority != null ? newPriority : task.priority(),
                                      validator.parseDateOrNull(newDueIso), validator.normalizeTags(newTags));
            validator.validateTask(updatedTask);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            Optional<Task> taskOpt = repository.findById(id);
            if (taskOpt.isEmpty()) {
                throw new NoSuchElementException("Task not found");
            }

            repository.delete(taskOpt.get().id());
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> taskOpt = repository.findById(id);
            if (taskOpt.isEmpty()) {
                throw new NoSuchElementException("Task not found");
            }

            Task task = taskOpt.get();
            Task updatedTask = new Task(task.id(), task.title(), task.priority(), task.dueDate().orElse(null),
                                      task.tags(), completed);
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                   String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> predicate = filters.buildPredicate(completed, tag, minPriority, maxPriority,
                                                             validator.parseDateOrNull(dueBeforeIso),
                                                             validator.parseDateOrNull(dueAfterIso));
            Comparator<Task> comparator = sortSpec != null ? Comparator.comparing(Task::title) : sorters.defaultComparator();
            return repository.all().stream()
                           .filter(predicate)
                           .sorted(comparator)
                           .map(Main::convertToTaskView)
                           .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                      .map(tv -> String.format("%d|%s|%d|%s|%s|%s", tv.id(), tv.title(), tv.priority(), tv.dueIso(),
                                             Boolean.toString(tv.completed()), tv.tagsCsv()))
                      .collect(Collectors.joining("\n"));
        }

        private static TaskView convertToTaskView(Task task) {
            return new TaskView(
                task.id(), task.title(), task.isCompleted(), task.priority(),
                task.dueDate().map(DATE_FORMATTER::format).orElse(""), String.join(",", task.tags()));
        }
    }

    static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final Optional<LocalDate> dueDate;
        private final Set<String> tags;

        public Task(int id, String title, int priority, LocalDate dueDate, Set<String> tags) {
            this(id, title, priority, Optional.ofNullable(dueDate), tags, false);
        }

        public Task(int id, String title, int priority, Optional<LocalDate> dueDate, Set<String> tags, boolean completed) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = Collections.unmodifiableSet(tags);
        }

        public int id() {
            return id;
        }

        public String title() {
            return title;
        }

        public int priority() {
            return priority;
        }

        public Optional<LocalDate> dueDate() {
            return dueDate;
        }

        public Set<String> tags() {
            return tags;
        }

        public boolean isCompleted() {
            return completed;
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, completed, priority, dueDate, tags);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Task task = (Task) obj;
            return completed == task.completed &&
                   priority == task.priority &&
                   Objects.equals(title, task.title) &&
                   Objects.equals(dueDate, task.dueDate) &&
                   Objects.equals(tags, task.tags);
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

    static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, title, completed, priority, dueIso, tagsCsv);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            TaskView taskView = (TaskView) obj;
            return id == taskView.id &&
                   completed == taskView.completed &&
                   priority == taskView.priority &&
                   Objects.equals(title, taskView.title) &&
                   Objects.equals(dueIso, taskView.dueIso) &&
                   Objects.equals(tagsCsv, taskView.tagsCsv);
        }

        @Override
        public String toString() {
            return "TaskView{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", completed=" + completed +
                ", priority=" + priority +
                ", dueIso='" + dueIso + '\'' +
                ", tagsCsv='" + tagsCsv + '\'' +
                '}';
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

    static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        public void reset() {
            store.clear();
        }

        public int create(Task task) {
            int id = task.id();
            if (store.containsKey(id)) {
                throw new RuntimeException("Task ID already exists");
            }
            store.put(task.id(), task);
            return task.id();
        }

        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        public void update(Task task) {
            if (!store.containsKey(task.id())) {
                throw new NoSuchElementException("Task not found");
            }
            store.put(task.id(), task);
        }

        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new NoSuchElementException("Task not found");
            }
            store.remove(id);
        }

        public List<Task> all() {
            return new ArrayList<>(store.values());
        }

        public int nextId() {
            return store.size() + 1;
        }

        @Override
        public int hashCode() {
            return Objects.hash(store);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            InMemoryRepository repository = (InMemoryRepository) obj;
            return Objects.equals(store, repository.store);
        }

        @Override
        public String toString() {
            return "InMemoryRepository{" +
                "store=" + store +
                '}';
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

        @Override
        public int hashCode() {
            return Objects.hash(next);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            IdGenerator that = (IdGenerator) obj;
            return next == that.next;
        }

        @Override
        public String toString() {
            return "IdGenerator{" +
                "next=" + next +
                '}';
        }
    }

    static class Validator {
        public String normalizeTitle(String title) {
            String trimmed = title.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return trimmed;
        }

        public void validateTask(Task task) {
            if (task.priority() < 1 || task.priority() > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dateStr) {
            if (dateStr == null) {
                return null;
            }
            try {
                return LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date must be in format yyyy-MM-dd");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                         .map(t -> t.trim().toLowerCase())
                         .filter(s -> !s.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new)); 
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(this.getClass().getSimpleName());
        }

        @Override
        public boolean equals(Object obj) {
            return obj != null && obj.getClass() == this.getClass();
        }

        @Override
        public String toString() {
            return "Validator";
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return tag == null ? t -> true : t.tags().contains(normalizeTag(tag));
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            return (minPriority == null && maxPriority == null) ?
                   t -> true :
                   t -> (minPriority == null || t.priority() >= minPriority) &&
                       (maxPriority == null || t.priority() <= maxPriority);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return (before == null && after == null) ?
                   t -> true :
                   t -> (before == null || !t.dueDate().orElse(LocalDate.MAX).isAfter(before)) &&
                       (after == null || !t.dueDate().orElse(LocalDate.MIN).isBefore(after));
        }

        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minPriority,
                                             Integer maxPriority, LocalDate dueBefore, LocalDate dueAfter) {
            return byCompleted(completed)
                .and(byTag(tag))
                .and(byPriorityRange(minPriority, maxPriority))
                .and(byDueBounds(dueBefore, dueAfter));
        }

        private static String normalizeTag(String tag) {
            return tag.toLowerCase();
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(this.getClass().getSimpleName());
        }

        @Override
        public boolean equals(Object obj) {
            return obj != null && obj.getClass() == this.getClass();
        }

        @Override
        public String toString() {
            return "Filters";
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(this.getClass().getSimpleName());
        }

        @Override
        public boolean equals(Object obj) {
            return obj != null && obj.getClass() == this.getClass();
        }

        @Override
        public String toString() {
            return "Sorters";
        }
    }
}