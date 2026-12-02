import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {

        private long nextId;
        private long nextAuditSeq;
        private Map<String, Long> codeIndex;
        private Map<Long, Record> records;
        private List<AuditEvent> audits;

        public Store() {
            this.nextId = 1L;
            this.nextAuditSeq = 1L;
            this.codeIndex = new HashMap<>();
            this.records = new HashMap<>();
            this.audits = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>(false, null, "invalid");
            }
            if (codeIndex.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, code, name);
            records.put(record.getId(), record);
            codeIndex.put(normalizedCode, record.getId());
            appendAudit(EventType.CREATE, record);
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = records.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = codeIndex.get(normalizedCode);
            if (id != null) {
                return new Result<>(true, records.get(id), null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = records.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                records.put(id, updatedRecord);
                appendAudit(EventType.UPDATE, updatedRecord);
                return new Result<>(true, updatedRecord, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Boolean> delete(long id) {
            Record record = records.remove(id);
            if (record != null) {
                codeIndex.remove(record.getCode().toUpperCase(Locale.ROOT));
                appendAudit(EventType.DELETE, record);
                return new Result<>(true, Boolean.TRUE, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            List<Record> filtered = records.values().stream()
                    .filter(r -> r.getCode().toUpperCase(Locale.ROOT).contains(query.toUpperCase(Locale.ROOT)) ||
                            r.getName().toUpperCase(Locale.ROOT).contains(query.toUpperCase(Locale.ROOT)))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparing(Record::getId))
                    .collect(Collectors.toList());

            List<Record> paginated = filtered.subList(offset, Math.min(offset + limit, filtered.size()));
            return new Page<>(paginated, filtered.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(audits);
        }

        private void appendAudit(EventType type, Record record) {
            AuditEvent auditEvent = new AuditEvent(nextAuditSeq++, type, record.getId(), record.getCode(), record.getName());
            audits.add(auditEvent);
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