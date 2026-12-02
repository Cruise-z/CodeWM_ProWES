import java.util.*;
import java.util.stream.Collectors;

public class Main {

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

        public static <T> Result<T> ok(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(false, null, error);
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

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> audits;
        private long currentId;
        private long currentSeq;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.audits = new ArrayList<>();
            this.currentId = 1L;
            this.currentSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            long id = currentId++;
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            audits.add(new AuditEvent(currentSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            } else {
                return Result.ok(record);
            }
        }

        public Result<Record> readByCode(String code) {
            if (code == null) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record == null) {
                return Result.error("not_found");
            } else {
                return Result.ok(record);
            }
        }

        public Result<Record> updateName(long id, String newName) {
            if (newName == null) {
                return Result.error("invalid");
            }
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            } else {
                record.setName(newName);
                audits.add(new AuditEvent(currentSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(record);
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.error("not_found");
            } else {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                audits.add(new AuditEvent(currentSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(Boolean.TRUE);
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (query == null) {
                return Result.error("invalid").getValue();
            }
            List<Record> filteredRecords = recordsByCode.values().stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                            || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase()).thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            return new Page<>(filteredRecords, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(audits);
        }

        private boolean isValidCode(String code) {
            return code != null && code.matches("[A-Za-z0-9_-]{2,20}");
        }
    }

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }
}