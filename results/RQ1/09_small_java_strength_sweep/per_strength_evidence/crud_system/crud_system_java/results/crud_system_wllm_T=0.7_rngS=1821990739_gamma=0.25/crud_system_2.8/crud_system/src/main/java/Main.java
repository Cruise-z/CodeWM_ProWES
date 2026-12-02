
import java.util.*;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static class IdGenerator {
            private long current = 0;
            public long nextId() {
                return ++current;
            }
        }

        private static class SeqGenerator {
            private long current = 0;
            public long nextSeq() {
                return ++current;
            }
        }

        private final Map<String, Record> codeIndex = new HashMap<>();
        private final Map<Long, Record> idIndex = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final IdGenerator idGen = new IdGenerator();
        private final SeqGenerator seqGen = new SeqGenerator();

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>(false, null, "invalid");
            }
            if (codeIndex.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = idGen.nextId();
            Record record = new Record(id, code, name);
            codeIndex.put(normalizedCode, record);
            idIndex.put(id, record);
            logAuditEvent(EventType.CREATE, record);
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = idIndex.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeIndex.get(normalizedCode);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idIndex.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            idIndex.put(id, updatedRecord);
            codeIndex.put(updatedRecord.getCode().toUpperCase(Locale.ROOT), updatedRecord);
            logAuditEvent(EventType.UPDATE, updatedRecord);
            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = idIndex.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            idIndex.remove(id);
            codeIndex.remove(record.getCode().toUpperCase(Locale.ROOT));
            logAuditEvent(EventType.DELETE, record);
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> allRecords = new ArrayList<>(idIndex.values());
            allRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : allRecords) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    filteredRecords.add(record);
                }
            }
            int totalCount = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, totalCount));
            return new Page<>(paginatedRecords, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("^[A-Za-z0-9_-]{2,20}$");
        }

        private void logAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(seqGen.nextSeq(), type, record.getId(), record.getCode(), record.getName());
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