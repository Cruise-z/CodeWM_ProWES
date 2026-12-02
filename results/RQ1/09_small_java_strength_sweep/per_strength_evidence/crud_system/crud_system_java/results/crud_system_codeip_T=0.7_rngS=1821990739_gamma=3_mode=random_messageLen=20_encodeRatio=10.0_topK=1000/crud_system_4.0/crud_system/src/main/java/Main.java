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

        private static final Comparator<Record> RECORD_COMPARATOR =
            Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                      .thenComparing(Record::getId);

        private static long nextId = 1L;
        private static long nextAuditSeq = 1L;

        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByNormalizedCode = new HashMap<>();
        private final List<AuditEvent> audits = new ArrayList<>();

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error(INVALID_ERROR);
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return Result.error(DUPLICATE_ERROR);
            }
            Record newRecord = new Record(nextId++, code, name);
            recordsById.put(newRecord.getId(), newRecord);
            recordsByNormalizedCode.put(normalizedCode, newRecord.getId());
            addAudit(AuditEvent.create(nextAuditSeq++, newRecord, EventType.CREATE));
            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            Record foundRecord = recordsById.get(id);
            if (foundRecord != null) {
                return Result.ok(foundRecord);
            }
            return Result.error(NOT_FOUND_ERROR);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long recordId = recordsByNormalizedCode.get(normalizedCode);
            if (recordId != null) {
                return Result.ok(recordsById.get(recordId));
            }
            return Result.error(NOT_FOUND_ERROR);
        }

        public Result<Record> updateName(long id, String newName) {
            Record foundRecord = recordsById.get(id);
            if (foundRecord != null) {
                foundRecord.name = newName;
                addAudit(AuditEvent.create(nextAuditSeq++, foundRecord, EventType.UPDATE));
                return Result.ok(foundRecord);
            }
            return Result.error(NOT_FOUND_ERROR);
        }

        public Result<Boolean> delete(long id) {
            Record foundRecord = recordsById.remove(id);
            if (foundRecord != null) {
                recordsByNormalizedCode.remove(foundRecord.getCode().toUpperCase(Locale.ROOT));
                addAudit(AuditEvent.create(nextAuditSeq++, foundRecord, EventType.DELETE));
                return Result.ok(Boolean.TRUE);
            }
            return Result.error(NOT_FOUND_ERROR);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredList = recordsById.values().stream()
                .filter(r -> r.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                       || r.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                .sorted(RECORD_COMPARATOR)
                .collect(Collectors.toList());

            int totalCount = filteredList.size();
            List<Record> paginatedList = filteredList.subList(offset, Math.min(offset + limit, totalCount));

            return new Page<>(paginatedList, totalCount);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(audits);
        }

        private void addAudit(AuditEvent auditEvent) {
            audits.add(auditEvent);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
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

        public static AuditEvent create(long seq, Record record, EventType type) {
            return new AuditEvent(seq, type, record.getId(), record.getCode(), record.getName());
        }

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
        DELETE;
    }

    public static class Result<T> {

        public static <T> Result<T> ok(T value) {
            return new Result<>(value, null, true);
        }

        public static <T> Result<T> error(String errorMessage) {
            return new Result<>(null, errorMessage, false);
        }

        private final T value;
        private final String error;
        private final boolean okay;

        public Result(T value, String error, boolean okay) {
            this.value = value;
            this.error = error;
            this.okay = okay;
        }

        public boolean isOk() {
            return okay;
        }

        public T getValue() {
            return value;
        }

        public String getError() {
            return error;
        }
    }

    public static class Page<T> {

        public Page(List<T> items, int total) {
            this.items = Collections.unmodifiableList(items);
            this.total = total;
        }

        private final List<T> items;
        private final int total;

        public List<T> getItems() {
            return items;
        }

        public int getTotal() {
            return total;
        }
    }
}