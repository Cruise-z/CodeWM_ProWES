import java.io.*;
import java.util.*;
import java.util.Map;
import java.util.function.Function;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private Map<String, Record> recordsById;
        private Map<String, Record> recordsByCode;
        private List<AuditEvent> auditEvents;
        private long currentId;
        private long currentAuditSequence;

        public Store() {
            this.recordsById = new HashMap<>();
            this.recordsByCode = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.currentId = 1;
            this.currentAuditSequence = 1;
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(false, null, "invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }

            Record record = new Record(currentId++, normalizedCode, name);
            recordsById.put(record.getId() + "", record);
            recordsByCode.put(record.getCode().toUpperCase(Locale.ROOT), record);
            appendToAudit(new AuditEvent(currentAuditSequence++, EventType.CREATE, record));

            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id + "");
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id + "");
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.remove(id + "");
            recordsById.put(id + "", updatedRecord);

            appendToAudit(new AuditEvent(currentAuditSequence++, EventType.UPDATE, updatedRecord));

            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id + "");
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            recordsByCode.values().removeIf(r -> r.getId() == id); // This assumes Java 9+ removeIf

            appendToAudit(new AuditEvent(currentAuditSequence++, EventType.DELETE, new Record(record.getId(), record.getCode(), record.getName())));

            return new Result<>(true, true, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }

            String q = query.toLowerCase(Locale.ROOT);
            Comparator<Record> sortByCodeOrId = Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                                      .thenComparing(Record::getId);
            
            List<Record> matchedItems = recordsById.values().stream()
                                                  .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(q) ||
                                                                    record.getName().toLowerCase(Locale.ROOT).contains(q))
                                                  .sorted(sortByCodeOrId)
                                                  .collect(Collectors.toList());

            List<Record> itemList = matchedItems.subList(Math.min(offset, matchedItems.size()), Math.min(offset + limit, matchedItems.size()));
            return new Page<>(itemList, matchedItems.size());
        }

        public List<AuditEvent> audit() {
            return auditEvents;
        }

        private void appendToAudit(AuditEvent event) {
            auditEvents.add(event);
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
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public List<T> getItems() {
            return items;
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
    }

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType type, Record record) {
            this.seq = seq;
            this.type = type;
            this.recordId = record.getId();
            this.code = record.getCode().toUpperCase(Locale.ROOT);
            this.name = record.getName();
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

    public enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}