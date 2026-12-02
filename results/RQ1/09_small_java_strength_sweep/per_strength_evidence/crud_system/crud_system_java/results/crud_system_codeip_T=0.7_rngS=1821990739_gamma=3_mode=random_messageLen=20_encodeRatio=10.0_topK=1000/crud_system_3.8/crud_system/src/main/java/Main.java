import java.util.*;
import java.util.stream.Collectors;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {

        private static final String DUPLICATE_ERROR = "duplicate";
        private static final String NOT_FOUND_ERROR = "not_found";
        private static final String INVALID_ERROR = "invalid";

        private static final String RECORD_PATTERN = "[A-Za-z0-9_-]{2,20}";

        private static class RecordWithNormalizedCode {
            Record record;
            String normalizedCode;

            RecordWithNormalizedCode(Record record) {
                this.record = record;
                this.normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            }
        }

        private static class AuditItem {
            AuditEvent auditEvent;
            String operationType;
            String operationRecordId;
            String operationCode;
            String operationName;

            AuditItem(AuditEvent auditEvent) {
                this.auditEvent = auditEvent;
                this.operationType = auditEvent.getType().toString();
                this.operationRecordId = Long.toString(auditEvent.getRecordId());
                this.operationCode = auditEvent.getCode();
                this.operationName = auditEvent.getName();
            }
        }

        private static long nextRecordId = 1L;
        private static long nextAuditSeq = 1L;
        private static Map<Long, RecordWithNormalizedCode> recordsById = new HashMap<>();
        private static Map<String, Long> recordsByNormalizedCode = new HashMap<>();
        private static List<AuditItem> audits = new ArrayList<>();

        public Store() {
            // Initialize store state
            recordsById.clear();
            recordsByNormalizedCode.clear();
            audits.clear();
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches(RECORD_PATTERN)) {
                return new Result<>(false, null, INVALID_ERROR);
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);

            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, DUPLICATE_ERROR);
            }

            Record newRecord = new Record(nextRecordId++, code, name);
            recordsById.put(newRecord.getId(), new RecordWithNormalizedCode(newRecord));
            recordsByNormalizedCode.put(normalizedCode, newRecord.getId());

            AuditEvent audit = new AuditEvent(
                    nextAuditSeq++,
                    EventType.CREATE,
                    newRecord.getId(),
                    normalizedCode,
                    name
            );
            audits.add(new AuditItem(audit));

            return new Result<>(true, newRecord, null);
        }

        public Result<Record> readById(long id) {
            RecordWithNormalizedCode rwnc = recordsById.get(id);
            if (rwnc != null) {
                return new Result<>(true, rwnc.record, null);
            }
            return new Result<>(false, null, NOT_FOUND_ERROR);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long recordId = recordsByNormalizedCode.get(normalizedCode);

            if (recordId != null) {
                return new Result<>(true, recordsById.get(recordId).record, null);
            }
            return new Result<>(false, null, NOT_FOUND_ERROR);
        }

        public Result<Record> updateName(long id, String newName) {
            RecordWithNormalizedCode rwnc = recordsById.get(id);
            if (rwnc == null) {
                return new Result<>(false, null, NOT_FOUND_ERROR);
            }

            Record updatedRecord = new Record(rwnc.record.id, rwnc.normalizedCode, newName);
            recordsById.put(updatedRecord.getId(), new RecordWithNormalizedCode(updatedRecord));

            AuditEvent audit = new AuditEvent(
                    nextAuditSeq++,
                    EventType.UPDATE,
                    updatedRecord.getId(),
                    rwnc.normalizedCode,
                    newName
            );
            audits.add(new AuditItem(audit));

            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            RecordWithNormalizedCode rwnc = recordsById.remove(id);
            if (rwnc == null) {
                return new Result<>(false, null, NOT_FOUND_ERROR);
            }

            recordsByNormalizedCode.remove(rwnc.normalizedCode);

            AuditEvent audit = new AuditEvent(
                    nextAuditSeq++,
                    EventType.DELETE,
                    id,
                    rwnc.normalizedCode,
                    rwnc.record.name
            );
            audits.add(new AuditItem(audit));

            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }

            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);

            List<Record> filteredList = recordsById.values().stream()
                    .map(item -> item.record)
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                            record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparing(Record::getId))
                    .collect(Collectors.toList());

            List<Record> paginatedList = filteredList.stream()
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());

            return new Page<>(paginatedList, filteredList.size());
        }

        public List<AuditEvent> audit() {
            return audits.stream().map(item -> item.auditEvent).collect(Collectors.toList());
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

    public static class Page<T> {

        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = Collections.unmodifiableList(new ArrayList<>(items));
            this.total = total;
        }

        public List<T> getItems() {
            return items;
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