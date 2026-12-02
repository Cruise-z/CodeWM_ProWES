import java.io.*;
import java.util.*;
import java.util.stream.*;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Record {
        private final long id;
        private final String code;
        private String name;

        public Record(long id, String code, String name) {
            this.id = id;
            this.code = code;
            this.name = name;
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

        public void setName(String newName) {
            this.name = newName;
        }
    }

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        public Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public boolean isOk() {
            return ok;
        }

        public T getValue() {
            return value;
        }

        public String getError() {
            return error;
        }

        public static <T> Result<T> success(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> failure(String error) {
            return new Result<>(false, null, error);
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = Objects.requireNonNullElseGet(items, Collections::emptyList);
            this.total = total;
        }

        public List<T> getItems() {
            return items;
        }

        public int getTotal() {
            return total;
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
            this.type = type;
            this.recordId = recordId;
            this.code = code;
            this.name = name;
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

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> auditEvents;
        private long currentId;
        private long currentAuditSequence;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.currentId = 1;
            this.currentAuditSequence = 1;
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return Result.failure("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.failure("duplicate");
            }
            Record record = new Record(currentId++, normalizedCode, name);
            recordsById.put(record.getId(), record);
            recordsByCode.put(record.getCode(), record);
            logAuditEvent(EventType.CREATE, record);
            return Result.success(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            return Result.success(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record == null) {
                return Result.failure("not_found");
            }
            return Result.success(record);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            record.setName(newName);
            logAuditEvent(EventType.UPDATE, record);
            return Result.success(record);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            recordsByCode.remove(record.getCode());
            logAuditEvent(EventType.DELETE, record);
            return Result.success(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            Comparator<Record> byNormalizedNameThenId = Comparator.comparing((Record r) -> r.getCode().toLowerCase(Locale.ROOT))
                                                                .thenComparing(Record::getId);
            
            List<Record> matchedRecords = recordsById.values().stream()
                .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                                    record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                .sorted(byNormalizedNameThenId)
                .toList();
            int total = matchedRecords.size();

            List<Record> pageItems = matchedRecords.subList(Math.min(offset, total),
                                                           Math.min(offset + limit, total));

            return new Page<>(pageItems, total);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(this.auditEvents);
        }

        private void logAuditEvent(EventType type, Record record) {
            if (type == null || record == null) {
                throw new IllegalArgumentException("AuditEvent parameters cannot be null");
            }
            long currentSequence = currentAuditSequence++;
            AuditEvent event = new AuditEvent(
                currentSequence,
                type,
                record.getId(),
                record.getCode(),
                record.getName());
            auditEvents.add(event);
        }
    }
}