import java.text.MessageFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<Long, Record> records = new HashMap<>();
        private final Map<String, Record> normalizedCodes = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final AtomicLong currentId = new AtomicLong(1);
        private final AtomicLong currentAuditSeq = new AtomicLong(1);

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>("invalid", null);
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (normalizedCodes.containsKey(normalizedCode)) {
                return new Result<>("duplicate", null);
            }
            long id = currentId.getAndIncrement();
            Record record = new Record(id, code, name);
            records.put(id, record);
            normalizedCodes.put(normalizedCode, record);
            addAuditEntry(EventType.CREATE, record);
            return new Result<>("ok", record);
        }

        public Result<Record> readById(long id) {
            Record record = records.get(id);
            if (record != null) {
                return new Result<>("ok", record);
            }
            return new Result<>("not_found", null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = normalizedCodes.get(normalizedCode);
            if (record != null) {
                return new Result<>("ok", record);
            }
            return new Result<>("not_found", null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = records.get(id);
            if (record != null) {
                String oldName = record.getName();
                String oldCode = record.getCode();
                if (!oldName.equals(newName)) {
                    Record updatedRecord = new Record(record.getId(), oldCode, newName);
                    records.put(id, updatedRecord);
                    normalizedCodes.remove(oldCode.toUpperCase(Locale.ROOT));
                    normalizedCodes.put(oldCode.toUpperCase(Locale.ROOT), updatedRecord);
                    addAuditEntry(EventType.UPDATE, updatedRecord, oldName, oldCode);
                }
                return new Result<>("ok", updatedRecord);
            }
            return new Result<>("not_found", null);
        }

        public Result<Boolean> delete(long id) {
            Record record = records.get(id);
            if (record != null) {
                String oldCode = record.getCode();
                String oldName = record.getName();
                records.remove(id);
                normalizedCodes.remove(oldCode.toUpperCase(Locale.ROOT));
                addAuditEntry(EventType.DELETE, record, oldName, oldCode);
                return new Result<>("ok", Boolean.TRUE);
            }
            return new Result<>("not_found", null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            List<Record> filteredRecords = records.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                            || r.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .collect(Collectors.toList());
            int totalCount = filteredRecords.size();
            List<Record> pagedRecords = filteredRecords.subList(Math.min(offset, totalCount), Math.min(offset + limit, totalCount));
            return new Page<>(pagedRecords, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private void addAuditEntry(EventType type, Record record) {
            addAuditEntry(type, record, record.getName(), record.getCode());
        }

        private void addAuditEntry(EventType type, Record record, String oldName, String oldCode) {
            long seq = currentAuditSeq.incrementAndGet();
            AuditEvent event = new AuditEvent(seq, type, record.getId(), oldCode, oldName, type == EventType.CREATE || type == EventType.UPDATE ? record.getName() : oldName, type == EventType.CREATE || type == EventType.UPDATE ? record.getCode() : oldCode);
            auditEvents.add(event);
        }

        private boolean isValidCode(String code) {
            Pattern codePattern = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");
            return codePattern.matcher(code).matches();
        }
    }

    public static class Result<T> {
        private final String error;
        private final T value;

        public Result(String error, T value) {
            this.error = error;
            this.value = value;
        }

        public boolean isOk() {
            return error == null || "".equals(error);
        }

        public T getValue() {
            return isOk() ? value : null;
        }

        public String getError() {
            return isOk() ? null : error;
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = Objects.requireNonNullElse(items, Collections.emptyList());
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
        private final String oldCode;
        private final String oldName;
        private final String newCode;
        private final String newName;

        public AuditEvent(long seq, EventType type, long recordId, String oldCode, String oldName, String newCode, String newName) {
            this.seq = seq;
            this.type = type;
            this.recordId = recordId;
            this.oldCode = oldCode;
            this.oldName = oldName;
            this.newCode = newCode;
            this.newName = newName;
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
            return newCode;
        }

        public String getName() {
            return newName;
        }

        @Override
        public String toString() {
            return MessageFormat.format("AuditEvent{{seq={0}, type={1}, recordId={2}, code={3}, name={4}, oldCode={5}, oldName={6}}}", 
                                       seq, type, recordId, newCode, newName, oldCode, oldName);
        }
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}