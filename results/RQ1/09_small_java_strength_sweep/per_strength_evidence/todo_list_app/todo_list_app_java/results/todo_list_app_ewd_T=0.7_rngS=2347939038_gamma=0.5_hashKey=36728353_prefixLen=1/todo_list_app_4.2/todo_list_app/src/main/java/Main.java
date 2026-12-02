import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private API api = new API();
    
    public static void main(String[] args) {}

    class API {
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
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags));
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updated = new Task(
                    id,
                    Objects.requireNonNullElseGet(newTitle, () -> validator.normalizeTitle(existing.getTitle())),
                    Objects.requireNonNullElseGet(newPriority, () -> validator.validatePriority(existing.getPriority())),
                    Objects.requireNonNullElseGet(newDueIso, () -> validator.parseDateOrNull(String.valueOf(existing.getDueDate()))),
                    Objects.requireNonNullElseGet(newTags, () -> validator.normalizeTags(existing.getTags().toArray(new String[0]))
            ));
            repository.update(updated);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updated = new Task(
                    id, existing.getTitle(), existing.getPriority(), existing.getDueDate(), existing.getTags(), completed);
            repository.update(updated);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            List<Predicate<Task>> predicates = new ArrayList<>();
            if (completed != null) {
                predicates.add(filters.byCompleted(completed));
            }
            if (!Objects.isNull(minPriority) || !Objects.isNull(maxPriority)) {
                predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (!Objects.isNull(tag)) {
                predicates.add(filters.byTag(tag));
            }
            if (!Objects.isNull(dueBeforeIso) || !Objects.isNull(dueAfterIso)) {
                predicates.add(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));
            }
            Comparator<Task> comparator = Objects.isNull(sortSpec) ? sorters.defaultComparator() : null;

            List<Task> filteredSortedTasks = tasks.stream()
                    .filter(predicates.stream().reduce(Predicate::and).orElse(task -> true))
                    .sorted(comparator)
                    .collect(Collectors.toList());

            return filteredSortedTasks.stream()
                    .map(task -> new TaskView(
                            task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView task : tasks) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(task.id).append("|").append(task.title).append("|").append(task.priority).append("|");
                if (!Objects.isNull(task.dueIso)) {
                    sb.append(task.dueIso);
                }
                sb.append('|').append(task.completed ? 1 : 0);
                if (!Objects.isNull(task.tagsCsv)) {
                    sb.append('|').append(task.tagsCsv.replace(' ', '_').toLowerCase());
                }
            }
            return sb.toString();
        }
    }

    class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, int priority, LocalDate dueDate, Set<String> tags, boolean completed) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        public Task(int id, String title, int priority, LocalDate dueDate, Set<String> tags) {
            this(id, title, priority, dueDate, tags, false);
        }

        public int getId() { return id; }

        public String getTitle() { return title; }

        public boolean isCompleted() { return completed; }

        public int getPriority() { return priority; }

        public LocalDate getDueDate() { return dueDate; }

        public Set<String> getTags() { return tags; }

        @Override
        public String toString() { return summarizeTask(); }

        private String summarizeTask() {
            StringBuilder sb = new StringBuilder()
                    .append(String.valueOf(id)).append("|").append(title).append("|").append(String.valueOf(priority));
            if (!Objects.isNull(dueDate)) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                sb.append('|').append(formatter.format(dueDate));
            } else {
                sb.append('|');
            }
            sb.append('|').append(completed ? 1 : 0);
            if (!tags.isEmpty()) {
                String normalizedTags = tags.stream()
                        .map(String::toLowerCase)
                        .sorted()
                        .collect(Collectors.joining(","));
                sb.append('|').append(normalizedTags);
            } else {
                sb.append('|');
            }
            return sb.toString();
        }
    }

    class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = Objects.isNull(dueDate) ? "" :
                DateTimeFormatter.ofPattern("yyyy-MM-dd").format(dueDate);
            this.tagsCsv = String.join(",", tags.stream().map(String::toLowerCase).sorted().distinct().collect(Collectors.toCollection(TreeSet::new)));
        }
    }

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() { store.clear(); }

        @Override
        public int create(Task t) { 
            store.put(t.getId(), t);
            return t.getId();
        }

        @Override
        public Optional<Task> findById(int id) { return Optional.ofNullable(store.get(id)); }

        @Override
        public void update(Task t) { store.put(t.getId(), t); }

        @Override
        public void delete(int id) { store.remove(id); }

        @Override
        public List<Task> all() { return new ArrayList<>(store.values()); }
    }

    class IdGenerator {
        private int next = 0;

        public void reset() { this.next = 0; }

        public int nextId() { return ++next; }
    }

    class Validator {

        public String normalizeTitle(String title) { return title.trim(); }

        public int validatePriority(int priority) { 
            if (priority < 1 || priority > 5) throw new IllegalArgumentException("Priority must be between 1 and 5.");
            return priority;
        }

        public LocalDate parseDateOrNull(String isoFormat) { 
            if (!Objects.isNull(isoFormat)) {
                try {
                    return LocalDate.parse(isoFormat, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                } catch (DateTimeParseException e) { throw new IllegalArgumentException("Invalid date format: must be ISO yyyy-MM-dd.");}
            } 
            return null;
        }        

        public Set<String> normalizeTags(String... tags) { 
            TreeSet<String> normalizedTags = new TreeSet<>();
            for(String tag : tags){
                if (!Objects.isNull(tag))
                {
                    tag = tag.trim().toLowerCase();
                    if (!tag.isBlank()){
                        normalizedTags.add(tag.toLowerCase());
                    }
                }
            }
            return normalizedTags;
        }            
    }    

    class Filters {     
        public Predicate<Task> byCompleted(Boolean flag) { return t -> t.isCompleted() == flag; }

        public Predicate<Task> byTag(String tag) { return t -> t.getTags().contains(tag.toLowerCase());}

        public Predicate<Task> byPriorityRange(Integer min, Integer max) { return t -> 
            ((min == null || min <= t.getPriority())) 
            && 
            ((max == null || max >= t.getPriority()));
        }  

        public Predicate<Task> byDueBounds(LocalDate dueBefore, LocalDate dueAfter) { return t -> 
            ((dueAfter == null || (Objects.nonNull(t.getDueDate()) && !t.getDueDate().isBefore(dueAfter)))) &&
            ((dueBefore == null || (Objects.nonNull(t.getDueDate()) && !t.getDueDate().isAfter(dueBefore)))); 
        }          
    }  

    class Sorters {
        public Comparator<Task> defaultComparator() { return Comparator
                .comparing((Task t) -> t.getDueDate(), 
                        Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingInt(Task::getPriority).reversed()
                .thenComparingInt(Task::getId); }  
    }  
}