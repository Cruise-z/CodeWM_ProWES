import java.util.*;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static final Pattern CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");
        private static final int INITIAL_ID = 1;
        private static final int INITIAL_AUDIT_SEQ = 1;

        private long nextId;
        private long nextAuditSeq;
        private final Map<String, Record> codeToRecord;
        private final Map<Long, Record> idToRecord;
        private final List<AuditEvent> auditEvents;

        public Store() {
            this.nextId = INITIAL_ID;
            this.nextAuditSeq = INITIAL_AUDIT_SEQ;
            this.codeToRecord = new HashMap<>();
            this.idToRecord = new HashMap<>();
            this.auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!CODE_PATTERN.matcher(normalizedCode).matches()) {
                return new Result<>(false, null, "invalid");
            }
            if (codeToRecord.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, normalizedCode, name);
            codeToRecord.put(normalizedCode, record);
            idToRecord.put(record.getId(), record);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeToRecord.get(normalizedCode);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            idToRecord.put(updatedRecord.getId(), updatedRecord);
            codeToRecord.put(updatedRecord.getCode(), updatedRecord);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, updatedRecord.getId(), updatedRecord.getCode(), updatedRecord.getName()));
            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.remove(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            codeToRecord.remove(record.getCode());
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            List<Record> allRecords = new ArrayList<>(idToRecord.values());
            allRecords.sort(Comparator.comparing((Record r) -> r.getCode()).thenComparingLong(Record::getId));
            allRecords = new ArrayList<>(allRecords); // shallow copy, to sort and slice without affecting original lists

            allRecords.removeIf(record ->
                    !record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) &&
                    !record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
            );

            int total = allRecords.size();
            List<Record> paginated = allRecords.subList(offset, Math.min(offset + limit, total));

            return new Page<>(paginated, total);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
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
            this.items = new ArrayList<>(items); // prevent modifications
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