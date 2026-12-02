import java.io.PrintStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId;
        private long nextAuditSeq;
        private Map<Long, Record> recordsById;
        private Map<String, Long> recordsByCode;
        private List<AuditEvent> auditEvents;

        public Store() {
            this.nextId = 1;
            this.nextAuditSeq = 1;
            this.recordsById = new HashMap<>();
            this.recordsByCode = new HashMap<>();
            this.auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }

            Record record = new Record(nextId++, code, name);
            recordsById.put(record.getId(), record);
            recordsByCode.put(normalizedCode, record.getId());

            AuditEvent event = new AuditEvent(nextAuditSeq++, EventType.CREATE, record);
            auditEvents.add(event);

            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            return Result.ok(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id == null) {
                return Result.error("not_found");
            }
            return Result.ok(recordsById.get(id));
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            }

            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(id, updatedRecord);

            AuditEvent event = new AuditEvent(nextAuditSeq++, EventType.UPDATE, updatedRecord);
            auditEvents.add(event);

            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.error("not_found");
            }

            String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            recordsByCode.remove(normalizedCode);

            AuditEvent event = new AuditEvent(nextAuditSeq++, EventType.DELETE, record);
            auditEvents.add(event);

            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            String normalizedQuery = query.toLowerCase(Locale.ROOT);
            List<Record> matchedRecords = new ArrayList<>();

            for (Record record : recordsById.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(normalizedQuery) ||
                        record.getName().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    matchedRecords.add(record);
                }
            }

            matchedRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                    .thenComparing(r -> r.getId()));

            int total = matchedRecords.size();
            List<Record> pagedItems = new ArrayList<>();

            if (offset >= 0 && limit >= 0 && offset < total) {
                int end = Math.min(offset + limit, total);
                pagedItems = matchedRecords.subList(offset, end);
            }

            return new Page<>(total, pagedItems);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return Pattern.matches("[A-Za-z0-9_-]{2,20}", code);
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
        private final boolean ok;
        private final T value;
        private final String error;

        private Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public static <T> Result<T> ok(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(false, null, error);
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
        private final int total;
        private final List<T> items;

        public Page(int total, List<T> items) {
            this.total = total;
            this.items = items;
        }

        public int getTotal() {
            return total;
        }

        public List<T> getItems() {
            return new ArrayList<>(items);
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