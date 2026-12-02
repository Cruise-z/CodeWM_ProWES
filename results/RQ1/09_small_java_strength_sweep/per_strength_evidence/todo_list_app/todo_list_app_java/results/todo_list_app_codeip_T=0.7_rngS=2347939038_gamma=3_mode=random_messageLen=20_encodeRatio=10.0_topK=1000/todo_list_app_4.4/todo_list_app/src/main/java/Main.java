import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    // Runtime entry point that does nothing but initialize the application
    public static void main(String[] args) {}

    // Public static nested class that exposes the deterministic methods of the application
    public static class API {
        private static final API instance = new API();
        private final InMemoryRepository repository;
        private final Validator validator;
        private final Sorters sorters;
        private final Filters filters;
        private final IdGenerator idGenerator;

        // Constructor initializes all necessary components
        public API() {
            repository = new InMemoryRepository();
            validator = new Validator();
            sorters = new Sorters();
            filters = new Filters();
            idGenerator = new IdGenerator();
        }

        // Resets all state in the application
        public static void reset() {
            instance.repository.reset();
            instance.idGenerator.reset();
        }

        // Creates a task and assigns it an ID
        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = instance.validator.createAndValidateTask(title, priority, dueIso, tags);
            int id = instance.idGenerator.nextId();
            task.id = id;
            instance.repository.create(task);
            return id;
        }

        // Edits an existing task identified by its ID
        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = instance.repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = instance.validator.updateAndValidateTask(
                        task, newTitle, newPriority != null ? newPriority : task.priority, newDueIso, newTags
                );
                instance.repository.update(updatedTask);
            }
        }

        // Deletes a task identified by its ID
        public static void delete(int id) {
            instance.repository.delete(id);
        }

        // Sets the completed flag for a task identified by its ID
        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = instance.repository.findById(id);
            optionalTask.ifPresent(task -> {
                task.completed = completed;
                instance.repository.update(task);
            });
        }

        // Lists tasks based on various criteria and sorts them
        public static List<TaskView> list(
            Boolean completed, Integer minPriority, Integer maxPriority,
            String tag, String dueBeforeIso, String dueAfterIso, String sortSpec
        ) {
            Predicate<Task> filter = instance.filters.byCompleted(completed)
                    .and(instance.filters.byTag(tag))
                    .and(instance.filters.byPriorityRange(minPriority, maxPriority))
                    .and(instance.filters.byDueBounds(
                            instance.validator.parseDateOrNull(dueBeforeIso),
                            instance.validator.parseDateOrNull(dueAfterIso)
                    ));

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                    .map(Sorters::parseComparator)
                    .orElseGet(() -> instance.sorters.defaultComparator());

            return instance.repository.all().stream()
                    .filter(filter)
                    .sorted(comparator)
                    .map(toTaskView())
                    .collect(Collectors.toList());
        }

        // Provides a stable deterministic summary of a list of task views
        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(tv -> String.format("%s|%s|%s|%s|%s|%s",
                            tv.id, tv.title, tv.priority, tv.dueIso, tv.completed, tv.tagsCsv))
                    .collect(Collectors.joining(System.lineSeparator()));
        }

        // Converts Task to TaskView using Function
        private static Function<Task, TaskView> toTaskView() {
            return t -> {
                TaskView tv = new TaskView();
                tv.id = t.id;
                tv.title = t.title;
                tv.completed = t.completed;
                tv.priority = t.priority;
                tv.dueIso = Optional.ofNullable(t.dueDate).map(DateTimeFormatter.ISO_LOCAL_DATE::format).orElse("");
                tv.tagsCsv = String.join(",", t.tags);
                return tv;
            };
        }
    }

    // Domain Entity representing a task in the to-do list application
    private static class Task {
        int id;
        String title;
        boolean completed;
        int priority;
        LocalDate dueDate;
        SortedSet<String> tags;
    }

    // Data Transfer Object representing a task in viewable format
    private static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;
    }

    // Defines the behavior for storage operations
    private static interface Repository {
        void reset();
        void create(Task task);
        void delete(int id);
        void update(Task task);
        Optional<Task> findById(int id);
        List<Task> all();
    }

    // Concrete implementation of Repository using an in-memory storage structure
    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new HashMap<>();
        }

        @Override
        public synchronized void create(Task task) {
            if (task.id == 0) throw new IllegalArgumentException("Invalid Task ID");
            if (store.containsKey(task.id)) throw new RuntimeException("ID collision: already exists.");
            store.put(task.id, task);
        }

        @Override
        public synchronized void delete(int id) {
            if (!store.containsKey(id)) throw new RuntimeException("ID not found: cannot delete non-existing.");
            store.remove(id);
        }

        @Override
        public synchronized void update(Task task) {
            if (!store.containsKey(task.id)) throw new RuntimeException("ID not found: cannot update non-existing.");
            store.put(task.id, task);
        }

        @Override
        public synchronized void reset() {
            store.clear();
        }

        @Override
        public synchronized List<Task> all() {
            return new ArrayList<>(store.values()).stream().sorted(Comparator.comparing(t -> t.id)).toList();
        }

        @Override
        public synchronized Optional<Task> findById(int id) {
            Task task = store.get(id);
            if(task != null) task = new Task(){{
                this.id = id;
                this.title = task.title;
                this.completed = task.completed;
                this.priority = task.priority;
                this.dueDate = task.dueDate;
                this.tags = new TreeSet<>(task.tags);}};
            else task = new Task(){{
                this.id = id;}};  
            return Optional.of(task);       
        }
        
    }

    // Provides unique identifiers for Tasks, starting from 1
    private static class IdGenerator {
        private static int counter = 1;

        public static void reset() {
            counter = 1;
        }

        public static int nextId() {
            return counter++;
        }
    }

    // Validates and sanitizes data before creating or updating entities
    private static class Validator {
        public static Task createAndValidateTask(String title, int priority, String dueIso, String... tags) {
            validatePriority(priority);
            Task task = new Task();
            task.title = normalizeTitle(title);
            task.completed = false;
            task.priority = priority;
            task.dueDate = parseDateOrNull(dueIso);
            task.tags = normalizeTags(tags);
            return task;
        }

        public static Task updateAndValidateTask(Task task, String title, int priority, String dueIso, String... newTags) {
            validatePriority(priority);
            Task updatedTask = new Task(){{
                this.id = task.id;
            }};
            updatedTask.title = Optional.ofNullable(normalizeTitle(title)).orElse(task.title);
            updatedTask.completed = task.completed;
            updatedTask.priority = priority;
            updatedTask.dueDate = Optional.ofNullable(parseDateOrNull(dueIso)).orElse(task.dueDate);
            updatedTask.tags = Optional.of(newTags.length == 0 ? null : normalizeTags(newTags))
                                            .orElse(task.tags);
            
            return updatedTask;
        }

        public static LocalDate parseDateOrNull(String isoString) {
            if(isoString == null) return null;           
            DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;     
            LocalDate date = null;             
            try { date = LocalDate.from(formatter.parse(isoString));} catch(DateTimeParseException ex){}
            return date;
        }


        public static String normalizeTitle(String title) {
            if (title == null) throw new RuntimeException("Invalid title: null");
            String trimmed = title.trim();
            if (trimmed.isBlank()) throw new RuntimeException("Invalid title: blank");
            return trimmed;
        }

        public static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) throw new RuntimeException("Invalid priority: range [1, 5]");
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();

            if (tags.length == 0) return null;            

            for(String tag: tags){
                normalizedTags.add(Optional.of(tag)
                    .map(String::strip)
                    .map(String::toLowerCase)
                    .map(String::strip)
                    .orElseThrow(() -> new RuntimeException("Invalid tag: null")) 
                );
            }

            if(normalizedTags.isEmpty()) return null; 

            return normalizedTags;
        }
        
    }

    // Defines rules to filter Tasks from the list.
    private static class Filters {

        public static Predicate<Task> byCompleted(Boolean completed) {
            if (completed == null) return t -> true;
            else return t -> t.completed == completed.booleanValue();
        }

        public static Predicate<Task> byTag(String tag) {
            if(tag==null)return t -> true;
            String nrmTag = tag.trim().toLowerCase().strip();
            if(tag.isEmpty()) return t -> true;
            else return t -> t.tags.contains(nrmTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) return t -> true;
            if (minP != null && maxP != null) 
                return t -> t.priority >= minP && t.priority <= maxP;                        
            
            else return t -> (minP != null? minP <= t.priority: true) 
                                && (maxP != null? maxP >= t.priority: true);
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if(before==after)return t -> t!=null&&Objects.equals(before ,t.dueDate);
            
            if(before==null&&after==null)return t -> true;
            else return t -> (t != null && before != null? !t.dueDate.isAfter(before):true)
                            &&
                           (t != null && after != null? !t.dueDate.isBefore(after):true);           
                            
                               
           
        }

    }

    // Defines rules to compare and sort Tasks.
    private static class Sorters {

        public static Comparator<Task> defaultComparator(){
            Comparator<Task> comparator = Comparator.nullsLast(Comparator.comparing(t -> t.dueDate))
                                                .thenComparingInt(t -> -t.priority)
                                                .thenComparingInt(t -> t.id);

            Comparator<LocalDate> nullsLast = Comparator.nullsLast(Comparator.naturalOrder());            
           Comparator<Comparator<Task>> composeComparator = Comparator.comparing(t -> t.dueDate, nullsLast)
                                                                    .thenComparingInt((t) -> -t.priority)
                                                                    .thenComparingInt((t) -> t.id);

            Comparator<Task> composedTaskComp=Comparator.comparing((t) -> t.completed).thenComparing(composedComparator);  

            Comparator<Comparator<Task>> composeComparatorWithNullHandling=Comparator.comparing((t) -> t.completed).thenComparing( composedTaskComp.reversed());

          return composeComparatorWithNullHandling.compare(null ,comparator)<0?nullsLast:composedTaskComp;
          
           
        }


        public static Comparator<Task> parseComparator(String sortSpec){
                return defaultComparator();//currently parsing is trivial, sortspec is unused. Can enhance in future if required
        }


        
    }
}