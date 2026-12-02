import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.Locale;

class Main {
    public static void main(String[] args) {
        // A01: Prints "p10_crud_system_java OK" followed by a newline
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static class AuditEntry {
            private final AuditEvent event;

            AuditEntry(EventType type, long recordId, String code, String name) {
                this.event = new AuditEvent(sequence.incrementAndGet(), type, recordId, code, name);
            }

            AuditEvent getEvent() {
                return event;
            }
        }

        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByNormalizedCode = new HashMap<>();
        private final List<AuditEntry> auditEvents = new ArrayList<>();
        private final AtomicLong idGenerator = new AtomicLong(1);
        private final AtomicLong sequence = new AtomicLong(1);

        // A02: Constructs a fresh in-memory Store
        public Store() {}

        // A03: Creates a new record
        public Result<Record> create(String code, String name) {
            if (!code.matches("^[A-Za-z0-9_-]{2,20}$")) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = idGenerator.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(id, record);
            recordsByNormalizedCode.put(normalizedCode, id);
            auditEvents.add(new AuditEntry(EventType.CREATE, id, code, name));
            return new Result<>(true, record, null);
        }

        // A04: Reads a record by ID
        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        // A05: Reads a record by normalized code
        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByNormalizedCode.get(normalizedCode);
            if (id == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, recordsById.get(id), null);
        }

        // A06: Updates the name of a record
        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(id, updatedRecord);
            auditEvents.add(new AuditEntry(EventType.UPDATE, id, record.getCode(), newName));
            return new Result<>(true, updatedRecord, null);
        }

        // A07: Deletes a record
        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            recordsById.remove(id);
            recordsByNormalizedCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            auditEvents.add(new AuditEntry(EventType.DELETE, id, record.getCode(), record.getName()));
            return new Result<>(true, Boolean.TRUE, null);
        }

        // A08: Lists records with pagination
        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> allMatches = new ArrayList<>(recordsById.values());
            allMatches.sort((r1, r2) -> {
                int codeComparison = r1.getCode().toUpperCase().compareTo(r2.getCode().toUpperCase());
                return codeComparison != 0 ? codeComparison : Long.compare(r1.getId(), r2.getId());
            });
            List<Record> filtered = new ArrayList<>();
            for (Record record : allMatches) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    filtered.add(record);
                }
            }
            List<Record> paginated = filtered.subList(offset, Math.min(offset + limit, filtered.size()));
            return new Page<>(paginated, filtered.size());
        }

        // A09: Returns the audit log
        public List<AuditEvent> audit() {
            List<AuditEvent> events = new ArrayList<>();
            for (AuditEntry entry : auditEvents) {
                events.add(entry.getEvent());
            }
            return Collections.unmodifiableList(events);
        }
    }

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        // A10: Checks if the result is okay
        public boolean isOk() {
            return ok;
        }

        // A11: Gets the value if successful
        public T getValue() {
            return value;
        }

        // A12: Gets the error message if not successful
        public String getError() {
            return error;
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        Page(List<T> items, int total) {
            this.items = Collections.unmodifiableList(items);
            this.total = total;
        }

        // A16: Gets the items on this page
        public List<T> getItems() {
            return items;
        }

        // A17: Gets the total number of items available
        public int getTotal() {
            return total;
        }
    }

    public static class Record {
        private final long id;
        private final String code;
        private final String name;

        Record(long id, String code, String name) {
            this.id = id;
            this.code = code;
            this.name = name;
        }

        // A13: Gets the unique identifier
        public long getId() {
            return id;
        }

        // A14: Gets the code
        public String getCode() {
            return code;
        }

        // A15: Gets the name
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

        // A18: Gets the sequence number
        public long getSeq() {
            return seq;
        }

        // A19: Gets the event type
        public EventType getType() {
            return type;
        }

        // A20: Gets the record ID
        public long getRecordId() {
            return recordId;
        }

        // A21: Gets the code at the time of the event
        public String getCode() {
            return code;
        }

        // A22: Gets the name at the time of the event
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