import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> codeIndex;
        private final Map<Long, Record> idIndex;
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long nextSeq;

        public Store() {
            this.codeIndex = new HashMap<>();
            this.idIndex = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.nextSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (codeIndex.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, code, name);
            codeIndex.put(normalizedCode, record);
            idIndex.put(record.getId(), record);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = idIndex.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeIndex.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idIndex.get(id);
            if (record != null) {
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = idIndex.get(id);
            if (record != null) {
                String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
                codeIndex.remove(normalizedCode);
                idIndex.remove(id);
                auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> allRecords = new ArrayList<>(idIndex.values());
            String normalizedQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : allRecords) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(normalizedQuery) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    filteredRecords.add(record);
                }
            }
            filteredRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                          .thenComparingLong(Record::getId));
            int totalCount = filteredRecords.size();
            List<Record> paginatedItems = filteredRecords.subList(offset, Math.min(offset + limit, totalCount));
            return new Page<>(paginatedItems, totalCount);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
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

        public void setName(String name) {
            this.name = name;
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