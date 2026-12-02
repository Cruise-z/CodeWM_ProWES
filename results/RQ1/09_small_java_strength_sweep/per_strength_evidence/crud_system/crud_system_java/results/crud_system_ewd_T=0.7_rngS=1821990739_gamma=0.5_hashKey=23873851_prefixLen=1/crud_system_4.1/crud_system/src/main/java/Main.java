import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

class Main {

    private static final Charset UTF_8 = StandardCharsets.UTF_8;

    public static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out);
        out.println("p10_crud_system_java OK");
        out.flush();
    }

    static class Store {

        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextSeq = new AtomicLong(1);
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();

        public Result<Record> create(String code, String name) {
            if (code == null || !code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(null, false, "invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);

            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }

            long id = nextId.getAndIncrement();

            Record record = new Record(id, normalizedCode, name);
            recordsById.put(id, record);
            recordsByCode.put(normalizedCode, id);
            auditEvents.add(new AuditEvent(
                    nextSeq.getAndIncrement(),
                    EventType.CREATE,
                    record.id,
                    record.code,
                    record.name));

            return new Result<>(record, true, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            if (code == null) {
                return new Result<>(null, false, "invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);

            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return new Result<>(recordsById.get(id), true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record existingRecord = recordsById.get(id);

            if (existingRecord == null) {
                return new Result<>(null, false, "not_found");
            }

            Record updatedRecord = new Record(existingRecord.getId(), existingRecord.code, newName);
            recordsById.put(existingRecord.getId(), updatedRecord);
            auditEvents.add(new AuditEvent(
                    nextSeq.getAndIncrement(),
                    EventType.UPDATE,
                    updatedRecord.getId(),
                    updatedRecord.code,
                    updatedRecord.getName()));

            return new Result<>(updatedRecord, true, null);
        }

        public Result<Boolean> delete(long id) {
            Record existingRecord = recordsById.remove(id);

            if (existingRecord == null) {
                return new Result<>(null, false, "not_found");
            }

            recordsByCode.remove(existingRecord.code);
            auditEvents.add(new AuditEvent(
                    nextSeq.getAndIncrement(),
                    EventType.DELETE,
                    existingRecord.getId(),
                    existingRecord.code,
                    existingRecord.getName()));

            return new Result<>(Boolean.TRUE, true, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (query == null) {
                throw new IllegalArgumentException("query cannot be null");
            }

            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);

            List<Record> matchedRecords = new ArrayList<>();

            for (Map.Entry<Long, Record> entry : recordsById.entrySet()) {
                Record record = entry.getValue();
                if (record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                        record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)) {
                    matchedRecords.add(entry.getValue());
                }
            }

            matchedRecords.sort(Comparator.comparing((Record r) -> r.getCode()).thenComparing(r -> r.getId()));

            int total = matchedRecords.size();
            List<Record> pagedResults = matchedRecords.subList(Math.min(offset, total), Math.min(offset + limit, total));

            return new Page<>(pagedResults, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(this.auditEvents);
        }

    }

    static class Record {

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

    static class Result<T> {

        private final T value;
        private final boolean ok;
        private final String error;

        public Result(T value, boolean ok, String error) {
            this.value = value;
            this.ok = ok;
            this.error = error;
        }

        public T getValue() {
            return ok ? value : null;
        }

        public boolean isOk() {
            return ok;
        }

        public String getError() {
            return ok ? null : error;
        }

    }

    static class Page<T> {

        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public int getTotal() {
            return total;
        }

        public List<T> getItems() {
            return new ArrayList<>(items);
        }

    }

    static class AuditEvent {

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

    static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }

}