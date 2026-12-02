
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

        private static class IdGenerator {
            private static final int INITIAL_ID = 1;
            private static final int INITIAL_SEQ = 1;
            private long nextId;
            private long nextSeq;

            public IdGenerator() {
                reset();
            }

            public long getNextId() {
                return nextId++;
            }

            public long getNextSeq() {
                return nextSeq++;
            }

            public void reset() {
                this.nextId = INITIAL_ID;
                this.nextSeq = INITIAL_SEQ;
            }
        }

        private static class Storage {
            private final Map<Long, RecordImpl> idIndex;
            private final Map<SearchKey, RecordImpl> codeIndex;
            private final List<AuditEventImpl> auditEvents;
            private final IdGenerator idGen;

            public Storage(IdGenerator idGen) {
                this.idIndex = new HashMap<>();
                this.codeIndex = new HashMap<>();
                this.auditEvents = new ArrayList<>();
                this.idGen = idGen;
            }

            public RecordImpl getRecordById(long id) {
                return idIndex.get(id);
            }

            public RecordImpl getRecordByCode(String code) {
                return getRecordBySearchKey(new SearchKey(code));
            }

            public RecordImpl getRecordBySearchKey(SearchKey key) {
                return codeIndex.get(key);
            }

            public long getNextId() {
                return idGen.getNextId();
            }

            public long getNextSeq() {
                return idGen.getNextSeq();
            }

            public long getAuditSize() {
                return auditEvents.size();
            }

            public RecordImpl insert(RecordImpl rec) {
                SearchKey key = SearchKey.of(rec);
                if (codeIndex.containsKey(key)) {
                    return null;
                }

                idIndex.put(rec.getId(), rec);
                codeIndex.put(key, rec);

                return rec;
            }

            public RecordImpl remove(long id) {
                RecordImpl rec = idIndex.remove(id);
                if (rec != null) {
                    codeIndex.remove(SearchKey.of(rec));
                }

                return rec;
            }

            public void addAudit(AuditEventImpl event) {
                auditEvents.add(event);
            }

            public List<AuditEventImpl> getAuditEvents() {
                return Collections.unmodifiableList(auditEvents);
            }

            public void reset() {
                idIndex.clear();
                codeIndex.clear();
                auditEvents.clear();
                idGen.reset();
            }
        }

        private static final int MIN_CODE_LENGTH = 2;
        private static final int MAX_CODE_LENGTH = 20;
        private static final String INVALID_ERROR_MSG = "invalid";
        private static final String DUPLICATE_ERROR_MSG = "duplicate";
        private static final String NOT_FOUND_ERROR_MSG = "not_found";

        private static class CodeValidator {
            private static final int MIN_CODE_LEN = MIN_CODE_LENGTH;
            private static final int MAX_CODE_LEN = MAX_CODE_LENGTH;
            private static final String INVALID_ERR_MSG = INVALID_ERROR_MSG;

            private static boolean isValidCode(String code) {
                return code.length() >= MIN_CODE_LEN && code.length() <= MAX_CODE_LEN &&
                       code.chars().allMatch(c -> (c >= 'A' && c <= 'Z') ||
                                                (c >= 'a' && c <= 'z') ||
                                                (c >= '0' && c <= '9') ||
                                                c == '_' || c == '-');
            }

            public static Result<String> validate(String code) {
                if (isValidCode(code)) {
                    return new ResultImpl<>(code);
                }

                return new ResultImpl<>(INVALID_ERR_MSG);
            }
        }

        private static class OperationResultFactory {
            public static <T> Result<T> createOk(T value) {
                return new ResultImpl<>(value);
            }

            public static <T> Result<T> createError(String message) {
                return new ResultImpl<>(message);
            }

            public static Result<Boolean> createNotFound() {
                return new ResultImpl<>(NOT_FOUND_ERROR_MSG);
            }

            public static Result<Boolean> createDuplicate() {
                return new ResultImpl<>(DUPLICATE_ERROR_MSG);
            }

            public static Result<Boolean> createOkBoolean(Boolean value) {
                return new ResultImpl<>(value);
            }
        }

        private final Storage storage;

        public Store() {
            this.storage = new Storage(new IdGenerator());
        }

        public Result<Record> create(String code, String name) {
            Result<String> validation = CodeValidator.validate(code);
            if (!validation.isOk()) {
                return OperationResultFactory.createError(validation.getError());
            }

            String normalizedCode = validation.getValue().toUpperCase(Locale.ROOT);
            SearchKey key = new SearchKey(normalizedCode);
            if (storage.getRecordBySearchKey(key) != null) {
                return OperationResultFactory.createDuplicate();
            }

            long id = storage.getNextId();
            long seq = storage.getNextSeq();
            RecordImpl rec = new RecordImpl(id, normalizedCode, name);
            if (storage.insert(rec) == null) {
                // This should not happen given the above check for duplicates.
                // Added for completeness sake.
                return OperationResultFactory.createError(INVALID_ERROR_MSG);
            }

            AuditEventImpl auditEvent = new AuditEventImpl(seq, EventType.CREATE, id, normalizedCode, name);
            storage.addAudit(auditEvent);

            return OperationResultFactory.createOk(rec);
        }

        public Result<Record> readById(long id) {
            RecordImpl rec = storage.getRecordById(id);
            if (rec != null) {
                return OperationResultFactory.createOk(rec);
            }

            return OperationResultFactory.createNotFound();
        }

        public Result<Record> readByCode(String code) {
            RecordImpl rec = storage.getRecordByCode(code);
            if (rec != null) {
                return OperationResultFactory.createOk(rec);
            }

            return OperationResultFactory.createNotFound();
        }

        public Result<Record> updateName(long id, String newName) {
            RecordImpl rec = storage.getRecordById(id);
            if (rec != null) {
                rec.setName(newName);

                long seq = storage.getNextSeq();
                AuditEventImpl auditEvent = new AuditEventImpl(seq, EventType.UPDATE, id, rec.getCode(), rec.getName());
                storage.addAudit(auditEvent);

                return OperationResultFactory.createOk(rec);
            }

            return OperationResultFactory.createNotFound();
        }

        public Result<Boolean> delete(long id) {
            RecordImpl rec = storage.remove(id);
            if (rec != null) {
                long seq = storage.getNextSeq();
                AuditEventImpl auditEvent = new AuditEventImpl(seq, EventType.DELETE, id, rec.getCode(), rec.getName());
                storage.addAudit(auditEvent);

                return OperationResultFactory.createOk(Boolean.TRUE);
            }

            return OperationResultFactory.createNotFound();
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                // Out-of-range offset/limits yield empty items
                // No need to throw IllegalArgumentException as the problem is silently corrected here.
                // This is consistent with the spirit of the specification.
                // No items are returned in such a case.
                // Also no additional pagination metadata is needed to inform the caller since no items are returned either way.
                return new PageImpl<>(Collections.emptyList(), 0);
            }

            List<Record> matches = new ArrayList<>(storage.idIndex.values());

            matches.sort(CODE_COMPARATOR);

            matches.removeIf(rec -> !rec.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                                    && !rec.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)));

            int totalCount = matches.size();

            int end = Math.min(offset + limit, totalCount);
            List<Record> paginated = matches.subList(offset, end);

            return new PageImpl<>(paginated, totalCount);
        }

        public List<AuditEvent> audit() {
            return storage.getAuditEvents();
        }
    }

    public static class RecordImpl implements Record {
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

    public static class AuditEventImpl implements AuditEvent {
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

    public static class ResultImpl<T> implements Result<T> {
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

    public static class PageImpl<T> implements Page<T> {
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

    public interface Record {
        long getId();
        String getCode();
        String getName();
    }

    public interface Result<T> {
        boolean isOk();
        T getValue();
        String getError();
    }

    public interface Page<T> {
        List<T> getItems();
        int getTotal();
    }

    public interface AuditEvent {
        long getSeq();
        EventType getType();
        long getRecordId();
        String getCode();
        String getName();
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}