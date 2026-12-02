
import java.util.*;
import java.util.Locale;

class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static class Data {
            private static class RecordData {
                final long id;
                final String originalCode;
                String name;

                RecordData(long id, String originalCode, String name) {
                    this.id = id;
                    this.originalCode = originalCode;
                    this.name = name;
                }

                Record toRecord() {
                    return new Record(id, originalCode, name);
                }
            }

            Map<Long, RecordData> idIndex = new HashMap<>();
            Map<String, RecordData> codeIndex = new HashMap<>();
            List<AuditEvent> auditEvents = new LinkedList<>();
            long nextId = 1;
            long nextAuditSeq = 1;
        }

        private final Data data = new Data();

        public Store() {
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            synchronized (data) {
                if (data.codeIndex.containsKey(normalizedCode)) {
                    return Result.error("duplicate");
                }
                long id = data.nextId++;
                RecordData recordData = new RecordData(id, code, name);
                data.idIndex.put(id, recordData);
                data.codeIndex.put(normalizedCode, recordData);
                recordAuditEvent(EventType.CREATE, id, code, name);
                return Result.ok(recordData.toRecord());
            }
        }

        public Result<Record> readById(long id) {
            synchronized (data) {
                RecordData recordData = data.idIndex.get(id);
                if (recordData != null) {
                    return Result.ok(recordData.toRecord());
                } else {
                    return Result.error("not_found");
                }
            }
        }

        public Result<Record> readByCode(String code) {
            synchronized (data) {
                RecordData recordData = data.codeIndex.get(code.toUpperCase(Locale.ROOT));
                if (recordData != null) {
                    return Result.ok(recordData.toRecord());
                } else {
                    return Result.error("not_found");
                }
            }
        }

        public Result<Record> updateName(long id, String newName) {
            synchronized (data) {
                RecordData recordData = data.idIndex.get(id);
                if (recordData != null) {
                    String originalCode = recordData.originalCode;
                    String originalName = recordData.name;
                    recordData.name = newName;
                    recordAuditEvent(EventType.UPDATE, id, originalCode, originalName);
                    return Result.ok(recordData.toRecord());
                } else {
                    return Result.error("not_found");
                }
            }
        }

        public Result<Boolean> delete(long id) {
            synchronized (data) {
                RecordData recordData = data.idIndex.get(id);
                if (recordData != null) {
                    String originalCode = recordData.originalCode;
                    String originalName = recordData.name;
                    data.idIndex.remove(id);
                    data.codeIndex.remove(originalCode.toUpperCase(Locale.ROOT));
                    recordAuditEvent(EventType.DELETE, id, originalCode, originalName);
                    return Result.ok(Boolean.TRUE);
                } else {
                    return Result.error("not_found");
                }
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            synchronized (data) {
                query = query.toLowerCase(Locale.ROOT);
                List<Record> filteredRecords = new LinkedList<>();
                for (RecordData recordData : data.idIndex.values()) {
                    String normalizedCode = recordData.originalCode.toLowerCase(Locale.ROOT);
                    String nameLower = recordData.name.toLowerCase(Locale.ROOT);
                    if (normalizedCode.contains(query) || nameLower.contains(query)) {
                        filteredRecords.add(recordData.toRecord());
                    }
                }
                Collections.sort(filteredRecords, (r1, r2) -> {
                    int codeCompare = r1.getCode().toLowerCase(Locale.ROOT).compareTo(r2.getCode().toLowerCase(Locale.ROOT));
                    if (codeCompare == 0) {
                        return Long.compare(r1.getId(), r2.getId());
                    }
                    return codeCompare;
                });
                int totalCount = filteredRecords.size();
                List<Record> paginatedRecords;
                if (offset < 0 || limit < 0 || offset >= totalCount) {
                    paginatedRecords = Collections.emptyList();
                } else {
                    paginatedRecords = filteredRecords.subList(offset, Math.min(totalCount, offset + limit));
                }
                return new Page<>(paginatedRecords, totalCount);
            }
        }

        public List<AuditEvent> audit() {
            synchronized (data) {
                return Collections.unmodifiableList(new ArrayList<>(data.auditEvents));
            }
        }

        private boolean isValidCode(String code) {
            return code.matches("^[A-Za-z0-9_-]{2,20}$");
        }

        private void recordAuditEvent(EventType type, long recordId, String code, String name) {
            synchronized (data) {
                AuditEvent auditEvent = new AuditEvent(data.nextAuditSeq++, type, recordId, code, name);
                data.auditEvents.add(auditEvent);
            }
        }
    }

    public static class Result<T> {
        private final T value;
        private final String error;

        Result(T value, String error) {
            this.value = value;
            this.error = error;
        }

        public static <T> Result<T> ok(T value) {
            return new Result<>(value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(null, error);
        }

        public boolean isOk() {
            return error == null;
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

        Page(List<T> items, int total) {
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
        private final String originalCode;
        private final String name;

        Record(long id, String originalCode, String name) {
            this.id = id;
            this.originalCode = originalCode;
            this.name = name;
        }

        public long getId() {
            return id;
        }

        public String getCode() {
            return originalCode;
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

        AuditEvent(long seq, EventType type, long recordId, String code, String name) {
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

    public static class EventType {
        public static final EventType CREATE = new EventType();
        public static final EventType UPDATE = new EventType();
        public static final EventType DELETE = new EventType();
    }
}