import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Redirect System.out to ensure UTF-8 encoding
        OutputStream originalStream = System.out;
        PrintStream out = new PrintStream(originalStream, true, StandardCharsets.UTF_8);
        out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId = 1;
        private long auditSeq = 1;
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>("invalid", null, null);
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>("duplicate", null, null);
            }
            Record record = new Record(nextId++, code, name);
            recordsById.put(nextId - 1, record);
            recordsByCode.put(normalizedCode, nextId - 1);
            auditEvents.add(new AuditEvent(auditSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            return new Result<>("ok", record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>("not_found", null, null);
            }
            return new Result<>("ok", record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id == null) {
                return new Result<>("not_found", null, null);
            }
            return new Result<>("ok", recordsById.get(id), null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>("not_found", null, null);
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(id, updatedRecord);
            auditEvents.add(new AuditEvent(auditSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
            return new Result<>("ok", updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return new Result<>("not_found", null, null);
            }
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            auditEvents.add(new AuditEvent(auditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
            return new Result<>("ok", Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> matches = new ArrayList<>();
            for (Record record : recordsById.values()) {
                if (matchesCriteria(record, query)) {
                    matches.add(record);
                }
            }
            matches.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                   .thenComparing(r -> r.getId()));
            List<Record> pagedResults = new ArrayList<>(matches.subList(offset, Math.min(offset + limit, matches.size())));
            return new Page<>(pagedResults, matches.size());
        }

        private boolean matchesCriteria(Record record, String query) {
            String lowerQuery = query.toLowerCase(Locale.ROOT);
            return record.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) ||
                   record.getName().toLowerCase(Locale.ROOT).contains(lowerQuery);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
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

    public static class Result<T> {
        private final String status;
        private final T value;
        private final String error;

        public Result(String status, T value, String error) {
            this.status = status;
            this.value = value;
            this.error = error;
        }

        public boolean isOk() {
            return "ok".equals(status);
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
            return new ArrayList<>(items);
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
}