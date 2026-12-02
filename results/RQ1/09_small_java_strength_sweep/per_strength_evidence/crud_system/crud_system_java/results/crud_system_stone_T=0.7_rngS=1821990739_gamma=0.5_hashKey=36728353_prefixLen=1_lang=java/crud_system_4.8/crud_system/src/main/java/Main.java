import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

  public static void main(String[] args) {
    System.out.println("p10_crud_system_java OK");
  }

  public static class Store {
    private long currentId = 0;
    private long currentAuditSeq = 0;
    private final Map<String, Record> normalizedCodeIndex = new HashMap<>();
    private final Map<Long, Record> idIndex = new HashMap<>();
    private final List<AuditEvent> auditEvents = new ArrayList<>();

    public Store() {}

    public Result<Record> create(String code, String name) {
      String normalizedCode = code.toUpperCase(Locale.ROOT);
      if (!isValidCode(normalizedCode)) {
        return new Result<>("invalid");
      }
      if (normalizedCodeIndex.containsKey(normalizedCode)) {
        return new Result<>("duplicate");
      }
      currentId++;
      Record record = new Record(currentId, code, name);
      normalizedCodeIndex.put(normalizedCode, record);
      idIndex.put(record.getId(), record);
      addAuditEvent(EventType.CREATE, record);
      return new Result<>(record);
    }

    public Result<Record> readById(long id) {
      Record record = idIndex.get(id);
      if (record == null) {
        return new Result<>("not_found");
      }
      return new Result<>(record);
    }

    public Result<Record> readByCode(String code) {
      String normalizedCode = code.toUpperCase(Locale.ROOT);
      Record record = normalizedCodeIndex.get(normalizedCode);
      if (record == null) {
        return new Result<>("not_found");
      }
      return new Result<>(record);
    }

    public Result<Record> updateName(long id, String newName) {
      Record record = idIndex.get(id);
      if (record == null) {
        return new Result<>("not_found");
      }
      record.setName(newName);
      addAuditEvent(EventType.UPDATE, record);
      return new Result<>(record);
    }

    public Result<Boolean> delete(long id) {
      Record record = idIndex.get(id);
      if (record == null) {
        return new Result<>("not_found");
      }
      String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
      normalizedCodeIndex.remove(normalizedCode);
      idIndex.remove(id);
      addAuditEvent(EventType.DELETE, record);
      return new Result<>(true);
    }

    public Page<Record> list(String query, int offset, int limit) {
      List<Record> allRecords = new ArrayList<>(idIndex.values());
      allRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
      query = query.toLowerCase(Locale.ROOT);
      List<Record> filteredRecords = new ArrayList<>();
      for (Record record : allRecords) {
        if (record.getCode().toLowerCase(Locale.ROOT).contains(query) || record.getName().toLowerCase(Locale.ROOT).contains(query)) {
          filteredRecords.add(record);
        }
      }
      int totalCount = filteredRecords.size();
      List<Record> paginatedItems = filteredRecords.subList(offset, Math.min(offset + limit, totalCount));
      return new Page<>(paginatedItems, totalCount);
    }

    public java.util.List<AuditEvent> audit() {
      return new ArrayList<>(auditEvents);
    }

    private void addAuditEvent(EventType eventType, Record record) {
      currentAuditSeq++;
      AuditEvent event = new AuditEvent(
          currentAuditSeq,
          eventType,
          record.getId(),
          record.getCode(),
          record.getName()
      );
      auditEvents.add(event);
    }

    private boolean isValidCode(String code) {
      return code.matches("[A-Za-z0-9_-]{2,20}");
    }
  }

  public static class Result<T> {
    private final boolean ok;
    private final T value;
    private final String error;

    public Result(T value) {
      this.ok = true;
      this.value = value;
      this.error = null;
    }

    public Result(String error) {
      this.ok = false;
      this.value = null;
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
  }

  public static class Page<T> {
    private final java.util.List<T> items;
    private final int total;

    public Page(java.util.List<T> items, int total) {
      this.items = items;
      this.total = total;
    }

    public java.util.List<T> getItems() {
      return new ArrayList<>(items);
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
    DELETE
  }
}