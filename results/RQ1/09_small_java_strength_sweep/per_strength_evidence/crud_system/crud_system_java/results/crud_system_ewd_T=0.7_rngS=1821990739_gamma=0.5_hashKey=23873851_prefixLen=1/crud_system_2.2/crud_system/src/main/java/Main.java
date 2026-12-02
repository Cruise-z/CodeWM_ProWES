import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    public static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
        out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextSeq = new AtomicLong(1);

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(id, record);
            recordsByCode.put(normalizedCode, id);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, code, name));
            return new Result<>(record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(record, null);
            } else {
                return new Result<>(null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return new Result<>(recordsById.get(id), null);
            } else {
                return new Result<>(null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(id, record.code, newName);
                recordsById.put(id, updatedRecord);
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, record.code, newName));
                return new Result<>(updatedRecord, null);
            } else {
                return new Result<>(null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                recordsById.remove(id);
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, record.code, record.name));
                return new Result<>(Boolean.TRUE, null);
            } else {
                return new Result<>(null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }

            List<Record> matches = new ArrayList<>();
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);

            for (Record record : recordsById.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)) {
                    matches.add(record);
                }
            }

            matches.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                   .thenComparingLong(Record::getId));

            int total = matches.size();
            List<Record> items = new ArrayList<>(matches.subList(Math.min(offset, total), Math.min(offset + limit, total)));
            return new Page<>(items, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
        }
    }

    public static class Result<T> {
        private final T value;
        private final String error;

        public Result(T value, String error) {
            this.value = value;
            this.error = error;
        }

        public boolean isOk() {
            return error == null;
        }

        public T getValue() {
            return isOk() ? value : null;
        }

        public String getError() {
            return !isOk() ? error : null;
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
            return new ArrayList<>(items);
        }

        public int getTotal() {
            return total;
        }
    }

    public static class Record {
        private final long id;
        private final String code;
        private final String name;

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
}