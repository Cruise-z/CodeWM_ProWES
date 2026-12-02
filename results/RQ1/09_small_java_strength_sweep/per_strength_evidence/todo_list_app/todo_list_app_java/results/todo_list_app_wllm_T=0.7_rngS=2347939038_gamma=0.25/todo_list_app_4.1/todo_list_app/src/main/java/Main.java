
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Validator validator = new Validator();
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    dueDate,
                    normalizedTags
            );
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Validator validator = new Validator();
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            Task task = optionalTask.get();
            task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            task.setDueDate(validator.parseDateOrNull(newDueIso));
            task.setTags(validator.normalizeTags(newTags));
            repository.update(task);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Validator validator = new Validator();
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Set<Predicate<Task>> predicates = new HashSet<>();
            if (completed != null) predicates.add(Filters.byCompleted(completed));
            if (tag != null) predicates.add(Filters.byTag(tag));
            if (minPriority != null || maxPriority != null) predicates.add(Filters.byPriorityRange(minPriority, maxPriority));
            if (dueBefore != null || dueAfter != null) predicates.add(Filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> comparator;
            if (sortSpec != null && !sortSpec.isEmpty()) {
                // Implement sortSpec parsing here if needed
                comparator = Sorters.defaultComparator();
            } else {
                comparator = Sorters.defaultComparator();
            }

            return repository.all().stream()
                    .filter(predicates.stream().reduce(Predicate::and).orElse(x -> true))
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            StringBuilder summary = new StringBuilder();
            for (TaskView task : tasks) {
                summary.append(task.id).append("|")
                        .append(task.title).append("|")
                        .append(task.priority).append("|")
                        .append(task.dueIso != null ? task.dueIso : "").append("|")
                        .append(task.completed).append("|")
                        .append(task.tagsCsv).append("\n");
            }
            return summary.toString().stripTrailing();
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
            this.tags = tags;
        }

        public int getId() {
            return id;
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
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public static TaskView fromTask(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null;
            view.tagsCsv = String.join(",", task.getTags());
            return view;
        }
    }

    public static class Repository {
        abstract void reset();

        abstract int create(Task t);

        abstract Optional<Task> findById(int id);

        abstract void update(Task t);

        abstract void delete(int id);

        abstract List<Task> all();
    }

    public static class InMemoryRepository extends Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        void reset() {
            store.clear();
        }

        @Override
        int create(Task t) {
            store.put(t.getId(), t);
            return t.getId();
        }

        @Override
        Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        void update(Task t) {
            store.put(t.getId(), t);
        }

        @Override
        void delete(int id) {
            store.remove(id);
        }

        @Override
        List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return title.strip();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Invalid priority");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            try {
                return dueIso != null ? LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE) : null;
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalizedTag = tag.strip().toLowerCase(Locale.ENGLISH);
                if (!normalizedTag.isEmpty()) {
                    normalizedTags.add(normalizedTag);
                }
            }
            return normalizedTags;
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            Validator validator = new Validator();
            String normalizedTag = validator.normalizeTags(tag).first();
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Integer effectiveMinP = minP != null ? minP : Integer.MIN_VALUE;
            Integer effectiveMaxP = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= effectiveMinP && task.getPriority() <= effectiveMaxP;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            LocalDate effectiveBefore = before != null ? before : LocalDate.MAX;
            LocalDate effectiveAfter = after != null ? after : LocalDate.MIN;
            return task -> (task.getDueDate() == null || (task.getDueDate().isBefore(effectiveBefore) || task.getDueDate().isEqual(effectiveBefore))) &&
                          (task.getDueDate() == null || (task.getDueDate().isAfter(effectiveAfter) || task.getDueDate().isEqual(effectiveAfter)));
        }
    }

    public static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparingInt(task -> task.getId());
        }
    }

    public static void main(String[] args) {
        // Main entry point intentionally left blank to start normally and return immediately
    }
}