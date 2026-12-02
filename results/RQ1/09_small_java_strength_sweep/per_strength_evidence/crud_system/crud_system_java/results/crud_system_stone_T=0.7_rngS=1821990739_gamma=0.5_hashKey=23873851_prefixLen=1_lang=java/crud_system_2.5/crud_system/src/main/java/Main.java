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
        // Redirect System.out to ensure exact output matching
        OutputStream os = new OutputStream() {
            private final StringBuilder sb = new StringBuilder();

            @Override
            public void write(int b) {
                sb.append((char) b);
            }

            @Override
            public void flush() {
                System.out.print(sb.toString());
                sb.setLength(0);
            }
        };
        PrintStream ps = new PrintStream(os, true, StandardCharsets.UTF_8);
        System.setOut(ps);

        // Print the required message
        System.out.println("p10_crud_system_java OK");

        // Flush and reset the stream to avoid any issues in tests
        ps.flush();
    }

    public static class Store {
        private long nextId = 1;
        private long nextAuditSeq = 1;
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

            Record record = new Record(nextId++, code, name);
            recordsById.put(record.getId(), record);
            recordsByNormalizedCode.put(normalizedCode, record.getId());

            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, record));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByNormalizedCode.get(normalizedCode);
            if (id == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, recordsById.get(id), null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }

            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(updatedRecord.getId(), updatedRecord);

            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, updatedRecord));
            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }

            String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            recordsByNormalizedCode.remove(normalizedCode);

            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record));
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }

            List<Record> matchedRecords = new ArrayList<>();
            for (Record record : recordsById.values()) {
                if (matchesQuery(record, query)) {
                    matchedRecords.add(record);
                }
            }

            matchedRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                             .thenComparing(Record::getId));

            List<Record> paginatedRecords = matchedRecords.subList(
                    Math.min(offset, matchedRecords.size()),
                    Math.min(offset + limit, matchedRecords.size())
            );

            return new Page<>(paginatedRecords, matchedRecords.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
        }

        private boolean matchesQuery(Record record, String query) {
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            return record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                   record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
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
            return ok ? value : null;
        }

        public String getError() {
            return ok ? null : error;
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
            this.code = record.getCode();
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

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}