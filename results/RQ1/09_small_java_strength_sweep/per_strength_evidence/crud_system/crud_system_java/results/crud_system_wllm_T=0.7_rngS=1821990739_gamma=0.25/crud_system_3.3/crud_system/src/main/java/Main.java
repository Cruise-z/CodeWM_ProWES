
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

        private static class CodeComparator implements Comparator<Record> {
            @Override
            public int compare(Record r1, Record r2) {
                int cmp = r1.getCode().toUpperCase(Locale.ROOT).compareTo(r2.getCode().toUpperCase(Locale.ROOT));
                if (cmp != 0) {
                    return cmp;
                }
                return Long.compare(r1.getId(), r2.getId());
            }
        }

        private static final CodeComparator CODE_COMPARATOR = new CodeComparator();

        private static class SearchKey {
            private static final int HASH_MAGIC_MULTIPLIER = 31;
            private final String normalizedCode;

            public SearchKey(String code) {
                this.normalizedCode = code.toUpperCase(Locale.ROOT);
            }

            public static SearchKey of(Record record) {
                return new SearchKey(record.getCode());
            }

            public static SearchKey of(String code) {
                return new SearchKey(code);
            }

            public String getNormalizedCode() {
                return normalizedCode;
            }

            @Override
            public int hashCode() {
                return normalizedCode.hashCode();
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchKey)) {
                    return false;
                }
                SearchKey other = (SearchKey) obj;
                return Objects.equals(normalizedCode, other.normalizedCode);
            }
        }

        private static class IdKey {
            private static final int HASH_MAGIC_MULTIPLIER = 31;
            private final long id;

            public IdKey(long id) {
                this.id = id;
            }

            public static IdKey of(Record record) {
                return new IdKey(record.getId());
            }

            public static IdKey of(long id) {
                return new IdKey(id);
            }

            public long getId() {
                return id;
            }

            @Override
            public int hashCode() {
                return Long.hashCode(id);
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof IdKey)) {
                    return false;
                }
                IdKey other = (IdKey) obj;
                return Objects.equals(id, other.id);
            }
        }

        private final Map<IdKey, RecordImpl> idIndex;
        private final Map<SearchKey, RecordImpl> codeIndex;
        private final List<AuditEventImpl> auditEvents;
        private long nextId;
        private long nextSeq;

        public Store() {
            this.idIndex = new HashMap<>();
            this.codeIndex = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.nextSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isCodeValid(code)) {
                return new ResultImpl<>("invalid");
            }
            SearchKey normalizedCode = SearchKey.of(code);
            if (codeIndex.containsKey(normalizedCode)) {
                return new ResultImpl<>("duplicate");
            }
            RecordImpl record = new RecordImpl(nextId++, code, name);
            idIndex.put(IdKey.of(record), record);
            codeIndex.put(normalizedCode, record);
            AuditEventImpl auditEvent = new AuditEventImpl(nextSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName());
            auditEvents.add(auditEvent);
            return new ResultImpl<>(record);
        }

        public Result<Record> readById(long id) {
            RecordImpl record = idIndex.get(IdKey.of(id));
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            return new ResultImpl<>(record);
        }

        public Result<Record> readByCode(String code) {
            SearchKey normalizedCode = SearchKey.of(code);
            RecordImpl record = codeIndex.get(normalizedCode);
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            return new ResultImpl<>(record);
        }

        public Result<Record> updateName(long id, String newName) {
            RecordImpl record = idIndex.get(IdKey.of(id));
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            record.setName(newName);
            AuditEventImpl auditEvent = new AuditEventImpl(nextSeq++, EventType.UPDATE, id, record.getCode(), record.getName());
            auditEvents.add(auditEvent);
            return new ResultImpl<>(record);
        }

        public Result<Boolean> delete(long id) {
            RecordImpl record = idIndex.remove(IdKey.of(id));
            if (record == null) {
                return new ResultImpl<>("not_found");
            }
            codeIndex.remove(SearchKey.of(record));
            AuditEventImpl auditEvent = new AuditEventImpl(nextSeq++, EventType.DELETE, id, record.getCode(), record.getName());
            auditEvents.add(auditEvent);
            return new ResultImpl<>(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> allRecords = new ArrayList<>(idIndex.values());
            allRecords.sort(CODE_COMPARATOR);
            String normalizedQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : allRecords) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(normalizedQuery) || 
                    record.getName().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    filteredRecords.add(record);
                }
            }
            int totalSize = filteredRecords.size();
            int end = Math.min(offset + limit, totalSize);
            List<Record> paginatedItems = filteredRecords.subList(offset, end);
            return new PageImpl<>(paginatedItems, totalSize);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(new ArrayList<>(auditEvents));
        }

        private boolean isCodeValid(String code) {
            return code.matches("^[A-Za-z0-9_-]{2,20}$");
        }
    }

    public static class Result<T> {
        public boolean isOk() {
            throw new UnsupportedOperationException();
        }

        public T getValue() {
            throw new UnsupportedOperationException();
        }

        public String getError() {
            throw new UnsupportedOperationException();
        }
    }

    public static class Page<T> {
        public List<T> getItems() {
            throw new UnsupportedOperationException();
        }

        public int getTotal() {
            throw new UnsupportedOperationException();
        }
    }

    public static class Record {
        public long getId() {
            throw new UnsupportedOperationException();
        }

        public String getCode() {
            throw new UnsupportedOperationException();
        }

        public String getName() {
            throw new UnsupportedOperationException();
        }
    }

    public static class AuditEvent {
        public long getSeq() {
            throw new UnsupportedOperationException();
        }

        public EventType getType() {
            throw new UnsupportedOperationException();
        }

        public long getRecordId() {
            throw new UnsupportedOperationException();
        }

        public String getCode() {
            throw new UnsupportedOperationException();
        }

        public String getName() {
            throw new UnsupportedOperationException();
        }
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}