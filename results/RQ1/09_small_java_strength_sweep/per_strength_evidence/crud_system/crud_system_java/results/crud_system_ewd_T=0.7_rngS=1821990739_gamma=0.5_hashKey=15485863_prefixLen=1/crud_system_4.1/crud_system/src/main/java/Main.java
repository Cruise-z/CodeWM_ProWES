// src/main/java/Main.java

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong currentId;
        private final AtomicLong currentAuditSeq;
        private static final int MIN_CODE_LENGTH = 2;
        private static final int MAX_CODE_LENGTH = 20;
        private static final String CODE_PATTERN = "[A-Za-z0-9_-]";

        public Store() {
            recordsByCode = new HashMap<>();
            recordsById = new HashMap<>();
            auditEvents = new ArrayList<>();
            currentId = new AtomicLong(1);
            currentAuditSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(null, false, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }
            long id = currentId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            addAuditEvent(EventType.CREATE, id, code, name);
            return new Result<>(record, true, null);
        }

        private boolean isValidCode(String code) {
            return code.length() >= MIN_CODE_LENGTH &&
                   code.length() <= MAX_CODE_LENGTH &&
                   code.matches(CODE_PATTERN);
        }

        private void addAuditEvent(EventType type, long id, String code, String name) {
            long seq = currentAuditSeq.incrementAndGet();
            auditEvents.add(new AuditEvent(seq, type, id, code, name));
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            Record record = recordsByCode.get(code.toUpperCase(Locale.ROOT));
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                String oldCode = record.getCode();
                String oldName = record.getName();
                record.setName(newName);
                addAuditEvent(EventType.UPDATE, id, oldCode, oldName + " -> " + newName);
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                String oldCode = record.getCode();
                String oldName = record.getName();
                recordsByCode.remove(oldCode.toUpperCase(Locale.ROOT));
                recordsById.remove(id);
                addAuditEvent(EventType.DELETE, id, oldCode, oldName);
                return new Result<>(true, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : recordsById.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    filteredRecords.add(record);
                }
            }
            Collections.sort(filteredRecords, (r1, r2) -> {
                String normCode1 = r1.getCode().toUpperCase(Locale.ROOT);
                String normCode2 = r2.getCode().toUpperCase(Locale.ROOT);
                if (normCode1.equals(normCode2)) {
                    return Long.compare(r1.getId(), r2.getId());
                }
                return normCode1.compareTo(normCode2);
            });
            int totalCount = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.subList(
                Math.min(offset, totalCount),
                Math.min(offset + limit, totalCount));
            return new Page<>(paginatedRecords, totalCount);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }
    }

    public static class Result<T> {
        private final T value;
        private final boolean ok;
        private final String error;

        public Result(T value, boolean ok, String error) {
            this.value = value;
            this.ok = ok;
            this.error = error;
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
        DELETE;
    }
}