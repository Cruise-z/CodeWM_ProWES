import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    private Main() {}

    public static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
        out.println("p10_crud_system_java OK");
    }

    public static final class Store {
        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextSeq = new AtomicLong(1);
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();

        public Result<Record> create(String code, String name) {
            if (code == null || !code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(null, false, "invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);

            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }

            long id = nextId.getAndIncrement();
            Record newRecord = new Record(id, code, name);
            recordsById.put(id, newRecord);
            recordsByCode.put(normalizedCode, id);
            addAuditEvent(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, normalizedCode, name));
            return new Result<>(newRecord, true, null);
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
            if (code == null) {
                return new Result<>(null, false, "invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return new Result<>(recordsById.get(id), true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                recordsById.put(id, updatedRecord);
                addAuditEvent(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, record.getCode().toUpperCase(Locale.ROOT), newName));
                return new Result<>(updatedRecord, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                addAuditEvent(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, record.getCode().toUpperCase(Locale.ROOT), record.getName()));
                return new Result<>(Boolean.TRUE, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (query == null) {
                return new Page<>(List.of(), 0);
            }

            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> matchedRecords = new ArrayList<>();

            for (Map.Entry<Long, Record> entry : recordsById.entrySet()) {
                Record record = entry.getValue();
                if (matchesQuery(record.getCode(), lowerCaseQuery) || matchesQuery(record.getName(), lowerCaseQuery)) {
                    matchedRecords.add(record);
                }
            }

            Collections.sort(matchedRecords, Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                    .thenComparing(r -> r.getId()));

            int total = matchedRecords.size();
            int end = Math.min(offset + limit, total);
            List<Record> pageItems = offset >= total ? List.of() : matchedRecords.subList(offset, end);

            return new Page<>(pageItems, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private void addAuditEvent(AuditEvent event) {
            auditEvents.add(event);
        }

        private boolean matchesQuery(String str, String lowerCaseQuery) {
            return str != null && str.toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
        }

    }

    public static final class Record {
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

    public static final class Result<T> {
        private final T value;
        private final boolean ok;
        private final String error;

        public Result(T value, boolean ok, String error) {
            this.value = value;
            this.ok = ok;
            this.error = error;
        }

        public T getValue() {
            return ok ? value : null;
        }

        public boolean isOk() {
            return ok;
        }

        public String getError() {
            return ok ? null : error;
        }

    }

    public static final class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public List<T> getItems() {
            return new ArrayList<>(items);
        }

        public int getTotal() {
            return total;
        }

    }

    public static final class AuditEvent {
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

    public static final enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }

}