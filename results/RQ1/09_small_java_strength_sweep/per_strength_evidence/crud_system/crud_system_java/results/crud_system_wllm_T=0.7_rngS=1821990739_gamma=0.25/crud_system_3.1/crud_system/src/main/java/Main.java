
import java.util.*;
import java.util.Locale;

class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static class RecordImpl implements Record {
            private final long id;
            private final String code;
            private String name;

            public RecordImpl(long id, String code, String name) {
                this.id = id;
                this.code = code;
                this.name = name;
            }

            @Override
            public long getId() {
                return id;
            }

            @Override
            public String getCode() {
                return code;
            }

            @Override
            public String getName() {
                return name;
            }

            public void setName(String newName) {
                this.name = newName;
            }
        }

        private static class AuditEventImpl implements AuditEvent {
            private final long seq;
            private final EventType type;
            private final long recordId;
            private final String code;
            private final String name;

            public AuditEventImpl(long seq, EventType type, long recordId, String code, String name) {
                this.seq = seq;
                this.type = type;
                this.recordId = recordId;
                this.code = code;
                this.name = name;
            }

            @Override
            public long getSeq() {
                return seq;
            }

            @Override
            public EventType getType() {
                return type;
            }

            @Override
            public long getRecordId() {
                return recordId;
            }

            @Override
            public String getCode() {
                return code;
            }

            @Override
            public String getName() {
                return name;
            }
        }

        private static class ResultImpl<T> implements Result<T> {
            private final T value;
            private final String error;

            public ResultImpl(T value) {
                this.value = value;
                this.error = null;
            }

            public ResultImpl(String error) {
                this.value = null;
                this.error = error;
            }

            @Override
            public boolean isOk() {
                return error == null;
            }

            @Override
            public T getValue() {
                return value;
            }

            @Override
            public String getError() {
                return error;
            }
        }

        private static class PageImpl<T> implements Page<T> {
            private final List<T> items;
            private final int total;

            public PageImpl(List<T> items, int total) {
                this.items = items;
                this.total = total;
            }

            @Override
            public List<T> getItems() {
                return Collections.unmodifiableList(items);
            }

            @Override
            public int getTotal() {
                return total;
            }
        }

        private static final String CODE_PATTERN = "^[A-Za-z0-9_-]{2,20}$";
        private static final Comparator<Record> RECORD_COMPARATOR = Comparator
                .comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                .thenComparing(Record::getId);

        private final Map<String, RecordImpl> codeIndex = new HashMap<>();
        private final Map<Long, RecordImpl> idIndex = new HashMap<>();
        private final List<AuditEventImpl> auditEvents = new ArrayList<>();
        private long nextId = 1;
        private long nextSeq = 1;

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!code.matches(CODE_PATTERN)) {
                return new ResultImpl<>("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (codeIndex.containsKey(normalizedCode)) {
                return new ResultImpl<>("duplicate");
            }
            RecordImpl record = new RecordImpl(nextId++, code, name);
            codeIndex.put(normalizedCode, record);
            idIndex.put(record.getId(), record);
            logAuditEvent(EventType.CREATE, record);
            return new ResultImpl<>(record);
        }

        public Result<Record> readById(long id) {
            RecordImpl record = idIndex.get(id);
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            return new ResultImpl<>(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            RecordImpl record = codeIndex.get(normalizedCode);
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            return new ResultImpl<>(record);
        }

        public Result<Record> updateName(long id, String newName) {
            RecordImpl record = idIndex.get(id);
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            record.setName(newName);
            logAuditEvent(EventType.UPDATE, record);
            return new ResultImpl<>(record);
        }

        public Result<Boolean> delete(long id) {
            RecordImpl record = idIndex.remove(id);
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            codeIndex.remove(record.getCode().toUpperCase(Locale.ROOT));
            logAuditEvent(EventType.DELETE, record);
            return new ResultImpl<>(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> filteredRecords = new ArrayList<>();
            for (RecordImpl record : codeIndex.values()) {
                if (matchesQuery(record.getCode(), record.getName(), query)) {
                    filteredRecords.add(record);
                }
            }
            filteredRecords.sort(RECORD_COMPARATOR);
            int totalCount = filteredRecords.size();
            int end = Math.min(offset + limit, totalCount);
            List<Record> paginatedItems = filteredRecords.subList(offset, end);
            return new PageImpl<>(paginatedItems, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean matchesQuery(String code, String name, String query) {
            if (query == null || query.isEmpty()) {
                return true;
            }
            String lowerQuery = query.toLowerCase(Locale.ROOT);
            return code.toLowerCase(Locale.ROOT).contains(lowerQuery) || name.toLowerCase(Locale.ROOT).contains(lowerQuery);
        }

        private void logAuditEvent(EventType type, RecordImpl record) {
            AuditEventImpl auditEvent = new AuditEventImpl(
                    nextSeq++,
                    type,
                    record.getId(),
                    record.getCode(),
                    record.getName()
            );
            auditEvents.add(auditEvent);
        }
    }

    public static class Result<T> {
        public boolean isOk() {
            return false;
        }

        public T getValue() {
            return null;
        }

        public String getError() {
            return null;
        }
    }

    public static class Page<T> {
        public List<T> getItems() {
            return Collections.emptyList();
        }

        public int getTotal() {
            return 0;
        }
    }

    public static class Record {
        public long getId() {
            return 0;
        }

        public String getCode() {
            return null;
        }

        public String getName() {
            return null;
        }
    }

    public static class AuditEvent {
        public long getSeq() {
            return 0;
        }

        public EventType getType() {
            return null;
        }

        public long getRecordId() {
            return 0;
        }

        public String getCode() {
            return null;
        }

        public String getName() {
            return null;
        }
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}