package ru.omstu.fitprogwork.lab3.dto;

public class ExtractRequest {
    private String type;
    private String data;
    private String path;

   @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ExtractRequest that = (ExtractRequest) o;
    return java.util.Objects.equals(type, that.type) && 
           java.util.Objects.equals(data, that.data) && 
           java.util.Objects.equals(path, that.path);
}

@Override
public int hashCode() {
    return java.util.Objects.hash(type, data, path);
}

@Override
public String toString() {
    return "[type=" + type + ", path=" + path + "]";
}
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
}
