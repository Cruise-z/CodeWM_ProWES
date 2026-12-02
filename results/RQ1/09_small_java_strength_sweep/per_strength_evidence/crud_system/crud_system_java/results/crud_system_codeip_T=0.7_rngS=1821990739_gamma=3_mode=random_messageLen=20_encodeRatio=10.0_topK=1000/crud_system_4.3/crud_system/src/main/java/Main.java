// src/main/java/Main.java

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    // ID: A01
    // Owner: Main
    // Declaration: public static void main(String[] args)
    // Behavior: Prints "p10_crud_system_java OK" followed by a newline to stdout and returns.
    //           No side effects, no input, no exit calls.
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    // ID: A02
    // Owner: Main.Store
    // Declaration: public Store()
    // Behavior: Constructs a fresh in-memory Store with empty state;
    //           next assigned id starts at 1; audit seq starts at 1.
    public static class Store {

        private static class RecordInternal {
            private final long id;
            private final String code;
            private String name;

            RecordInternal(long id, String code, String name) {
                this.id = id;
                this.code = code;
                this.name = name;
            }

            RecordInternal copyWithName(String newName) {
                return new RecordInternal(this.id, this.code, newName);
            }
        }

        private static class AuditEventInternal {
            private static long seqCounter = 0;

            private final long seq;
            private final EventType type;
            private final long recordId;
            private final String code;
            private final String name;

            AuditEventInternal(EventType type, long recordId, String code, String name) {
                this.seq = ++seqCounter;
                this.type = type;
                this.recordId = recordId;
                this.code = code;
                this.name = name;
            }
        }

        private final Map<Long, RecordInternal> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCodeNormalized = new HashMap<>();
        private final List<AuditEventInternal> audits = new ArrayList<>();
        private long nextRecordId = 1;

        public Store() {}

        // ID: A03
        // Owner: Main.Store
        // Declaration: public Main.Result<Main.Record> create(String code, String name)
        // Behavior: Validates code against [A-Za-z0-9_-]{2,20}; normalization uses code.toUpperCase(Locale.ROOT).
        //           On duplicate normalized code, returns error("duplicate").
        //           On success, assigns next id, stores immutable code and name,
        //           appends CREATE audit event, and returns ok(record).
        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>(false, null, "invalid");
            }
            if (recordsByCodeNormalized.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            RecordInternal record = new RecordInternal(nextRecordId++, code, name);
            recordsById.put(record.id, record);
            recordsByCodeNormalized.put(normalizedCode, record.id);
            audits.add(new AuditEventInternal(EventType.CREATE, record.id, code, name));
            return new Result<>(true, toRecord(record), null);
        }

        // ID: A04
        // Owner: Main.Store
        // Declaration: public Main.Result<Main.Record> readById(long id)
        // Behavior: Returns ok(record) if present, else error("not_found").
        public Result<Record> readById(long id) {
            RecordInternal record = recordsById.get(id);
            if (record != null) {
                return new Result<>(true, toRecord(record), null);
            }
            return new Result<>(false, null, "not_found");
        }

        // ID: A05
        // Owner: Main.Store
        // Declaration: public Main.Result<Main.Record> readByCode(String code)
        // Behavior: Normalizes input code;
        //           returns ok(record) if present, else error("not_found").
        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCodeNormalized.get(normalizedCode);
            if (id != null) {
                return new Result<>(true, toRecord(recordsById.get(id)), null);
            }
            return new Result<>(false, null, "not_found");
        }

        // ID: A06
        // Owner: Main.Store
        // Declaration: public Main.Result<Main.Record> updateName(long id, String newName)
        // Behavior: If id exists, updates only the name (code immutable),
        //           appends UPDATE audit,
        //           returns ok(updatedRecord).
        //           Else error("not_found").
        public Result<Record> updateName(long id, String newName) {
            RecordInternal record = recordsById.get(id);
            if (record != null) {
                RecordInternal updatedRecord = record.copyWithName(newName);
                recordsById.put(updatedRecord.id, updatedRecord);
                audits.add(new AuditEventInternal(EventType.UPDATE, updatedRecord.id, updatedRecord.code, updatedRecord.name));
                return new Result<>(true, toRecord(updatedRecord), null);
            }
            return new Result<>(false, null, "not_found");
        }

        // ID: A07
        // Owner: Main.Store
        // Declaration: public Main.Result<Boolean> delete(long id)
        // Behavior: If id exists, removes record and its normalized-code index,
        //           appends DELETE audit,
        //           returns ok(Boolean.TRUE).
        //           Else error("not_found").
        public Result<Boolean> delete(long id) {
            RecordInternal record = recordsById.remove(id);
            if (record != null) {
                recordsByCodeNormalized.remove(record.code.toUpperCase(Locale.ROOT));
                audits.add(new AuditEventInternal(EventType.DELETE, record.id, record.code, record.name));
                return new Result<>(true, Boolean.TRUE, null);
            }
            return new Result<>(false, null, "not_found");
        }

        // ID: A08
        // Owner: Main.Store
        // Declaration: public Main.Page<Main.Record> list(String query, int offset, int limit)
        // Behavior: Case-insensitive substring match on code or name;
        //           results sorted by normalized code asc then id asc;
        //           returns Page with total count and items for [offset, offset+limit).
        //           Non-negative offset/limit; out-of-range yields empty items.
        public Page<Record> list(String query, int offset, int limit) {
            String lowerQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .map(this::toRecord)
                    .filter(r -> r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery) ||
                            r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparing(Record::getId))
                    .collect(Collectors.toList());

            int totalCount = filteredRecords.size();
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), totalCount);
            }
            if (offset >= totalCount || limit == 0) {
                return new Page<>(Collections.emptyList(), totalCount);
            }
            int endIdx = Math.min(offset + limit, totalCount);
            List<Record> paginatedResults = filteredRecords.subList(offset, endIdx);

            return new Page<>(paginatedResults, totalCount);
        }

        // ID: A09
        // Owner: Main.Store
        // Declaration: public List<Main.AuditEvent> audit()
        // Behavior: Returns the audit event list in append order
        //           with seq starting at 1.
        //           Events reflect CREATE, UPDATE, DELETE
        //           with recorded id, code, name at operation time.
        public List<AuditEvent> audit() {
            return audits.stream().map(ae ->
                    new AuditEvent(ae.seq, ae.type, ae.recordId, ae.code, ae.name)
            ).collect(Collectors.toList());
        }

        // Helper function to check if the code is valid.
        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
        }

        // Helper function to convert internal RecordInternal to public facing Record.
        private Record toRecord(RecordInternal record) {
            if (record != null) {
                return new Record(record.id, record.code, record.name);
            }
            return null;
        }
    }

    // ID: A10, A11, A12
    // Owner: Main.Result
    // Declarations:
    //     public boolean isOk()
    //     public T getValue()
    //     public String getError()
    // Behaviors:
    //     True iff the operation succeeded; The value when isOk()==true; The error tag when isOk()==false
    public static class Result<T> {

        private final boolean ok;
        private final T value;
        private final String error;

        Result(boolean isOk, T value, String error) {
            if (isOk) {
                this.ok = true;
                this.value = value;
                this.error = null;
            } else {
                this.ok = false;
                this.value = null;
                this.error = error;
            }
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
    }

    // ID: A13, A14, A15
    // Owner: Main.Record
    // Declarations:
    //     public long getId()
    //     public String getCode()
    //     public String getName()
    // Behaviors:
    //     Stable identifier assigned at creation;
    //     Immutable business code;
    //     Mutable name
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

    // ID: A16, A17
    // Owner: Main.Page
    // Declarations:
    //     public List<T> getItems()
    //     public int getTotal()
    // Behaviors:
    //     The page slice items in defined sort order;
    //     Total count of matching items before pagination
    public static class Page<T> {

        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            if (items != null) {
                this.items = Collections.unmodifiableList(new ArrayList<>(items));
            } else {
                this.items = Collections.emptyList();
            }
            this.total = total;
        }

        public List<T> getItems() {
            return items;
        }

        public int getTotal() {
            return total;
        }
    }

    // ID: A18, A19, A20, A21, A22
    // Owner: Main.AuditEvent
    // Declarations:
    //     public long getSeq()
    //     public EventType getType()
    //     public long getRecordId()
    //     public String getCode()
    //     public String getName()
    // Behaviors:
    //     Monotonic sequence number starting at 1, incremented per operation;
    //     Event type: CREATE, UPDATE, DELETE;
    //     The affected record id, code, name at event time.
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

    // ID: A23
    // Owner: Main.EventType
    // Declarations and enum:
    //     public enum EventType
    //     Constants CREATE, UPDATE, DELETE
    // Used in:
    //     Main.AuditEvent.getType()
    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}