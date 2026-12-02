import java.io.OutputStream;
import java.io.PrintStream;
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
        OutputStream outputStream = System.out;
        PrintStream out = new PrintStream(outputStream, true, StandardCharsets.UTF_8);
        out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextAuditSeq = new AtomicLong(1);
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByNormalizedCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(id, record);
            recordsByNormalizedCode.put(normalizedCode, id);
            addAuditEvent(EventType.CREATE, record);
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByNormalizedCode.get(normalizedCode);
            if (id != null) {
                return new Result<>(true, recordsById.get(id), null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(id, record.getCode(), newName);
                recordsById.put(id, updatedRecord);
                addAuditEvent(EventType.UPDATE, record);
                return new Result<>(true, updatedRecord, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByNormalizedCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                addAuditEvent(EventType.DELETE, record);
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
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
                                   .thenComparing(Record::getId));
            int end = Math.min(offset + limit, matches.size());
            List<Record> sliced = matches.subList(offset, end);
            return new Page<>(sliced, matches.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
        }

        private void addAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(nextAuditSeq.getAndIncrement(), type, record.getId(), record.getCode(), record.getName());
            auditEvents.add(event);
        }

        private boolean matchesCriteria(Record record, String query) {
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            return record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                   record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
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

    public enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}