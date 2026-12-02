import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    public static void main(String[] args) {
        // Redirect System.out to ensure exact output formatting
        OutputStream outputStream = System.out;
        PrintStream printStream = new PrintStream(outputStream, true, StandardCharsets.UTF_8);
        printStream.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong nextId;
        private final AtomicLong nextSeq;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = new AtomicLong(1);
            this.nextSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, code, name));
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
            Record record = recordsByCode.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(id, record.getCode(), newName);
                recordsById.put(id, updatedRecord);
                recordsByCode.put(record.getCode().toUpperCase(Locale.ROOT), updatedRecord);
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, record.getCode(), newName));
                return new Result<>(true, updatedRecord, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, record.getCode(), record.getName()));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> matchedRecords = new ArrayList<>();
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            for (Record record : recordsById.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)) {
                    matchedRecords.add(record);
                }
            }
            matchedRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                        .thenComparing(Record::getId));
            int total = matchedRecords.size();
            List<Record> pagedItems = matchedRecords.subList(offset, Math.min(offset + limit, total));
            return new Page<>(pagedItems, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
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
            return !ok ? error : null;
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = Collections.unmodifiableList(items);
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