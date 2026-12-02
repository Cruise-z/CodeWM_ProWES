import java.text.MessageFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<Long, Record> records = new LinkedHashMap<>();
        private final Map<String, Record> normalizedCodes = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final AtomicLong currentId = new AtomicLong(1);
        private final AtomicLong currentAuditSeq = new AtomicLong(1);

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>("invalid", null);
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (normalizedCodes.containsKey(normalizedCode)) {
                return new Result<>("duplicate", null);
            }
            long id = currentId.getAndIncrement();
            Record record = new Record(id, code, name);
            records.put(id, record);
            normalizedCodes.put(normalizedCode, record);
            addAuditEntry(EventType.CREATE, record);
            return new Result<>("ok", record);
        }

        public Result<Record> readById(long id) {
            Record record = records.get(id);
            if (record != null) {
                return new Result<>("ok", record);
            }
            return new Result<>("not_found", null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = normalizedCodes.get(normalizedCode);
            if (record != null) {
                return new Result<>("ok", record);
            }
            return new Result<>("not_found", null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = records.get(id);
            if (record != null) {
                String oldName = record.getName();
                if (!oldName.equals(newName)) {
                    record.setName(newName);
                    addAuditEntry(EventType.UPDATE, record);
                }
                return new Result<>("ok", record);
            }
            return new Result<>("not_found", null);
        }

        public Result<Boolean> delete(long id) {
            Record record = records.get(id);
            if (record != null) {
                String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
                records.remove(id);
                normalizedCodes.remove(normalizedCode);
                addAuditEntry(EventType.DELETE, record);
                return new Result<>("ok", true);
            }
            return new Result<>("not_found", null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> filteredRecords = records.values()
                .stream()
                .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                    || r.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Record::getId))
                .collect(Collectors.toList());
            List<Record> paginatedRecords = filteredRecords.subList(Math.min(offset, filteredRecords.size()), Math.min(offset + limit, filteredRecords.size()));
            return new Page<>(paginatedRecords, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isValidCode(String code) {
            return Pattern.matches("[A-Za-z0-9_-]{2,20}", code);
        }

        private void addAuditEntry(EventType type, Record record) {
            long seq = currentAuditSeq.incrementAndGet();
            auditEvents.add(new AuditEvent(seq, type, record.getId(), record.getCode(), record.getName()));
        }
    }

    public static class Result<T> {
        private final String result;
        private final T value;

        public Result(String result, T value) {
            this.result = result;
            this.value = value;
        }

        public boolean isOk() {
            return "ok".equalsIgnoreCase(result);
        }

        public T getValue() {
            return isOk() ? value : null;
        }

        public String getError() {
            return isOk() ? null : result;
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = Objects.requireNonNull(items, "Items cannot be null");
            this.total = total;
        }

        public List<T> getItems() {
            return Collections.unmodifiableList(items);
        }

        public int getTotal() {
            return total;
        }
    }

    public static class Record {
        private final long id;
        private final String code;
        private String name;

        public Record(long id, String code, String name) {
            this.id = id;
            this.code = Objects.requireNonNull(code, "Code cannot be null");
            this.name = Objects.requireNonNull(name, "Name cannot be null");
        }

        public long getId() {
            return id;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = Objects.requireNonNull(name, "Name cannot be null");
        }
    }

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType type, long recordId, String code, String name) {
            this.seq = seq;
            this.type = Objects.requireNonNull(type, "Event type cannot be null");
            this.recordId = recordId;
            this.code = Objects.requireNonNull(code, "Code cannot be null");
            this.name = Objects.requireNonNull(name, "Name cannot be null");
        }

        public long getSeq() {
            return seq;
        }

        public EventType getType() {
            return type;
        }

        public long getRecordId() {
            return recordId;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}