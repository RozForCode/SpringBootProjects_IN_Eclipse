package ca.sheridancollege.johnavro.beans;

import java.util.Objects;

public class Course {
	private long id;
	private String prefix;
	private String name;
	private int code;

	public long getId() {
		return id;
	}

	// setters and getters
	public void setId(long id) {
		this.id = id;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	@Override
	public int hashCode() {
		return Objects.hash(code, id, name, prefix);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return code == other.code && id == other.id && Objects.equals(name, other.name)
				&& Objects.equals(prefix, other.prefix);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	// to string
	@Override
	public String toString() {
		return "Course [id=" + id + ", prefix=" + prefix + ", name=" + name + ", code=" + code + "]";
	}

	public Course() {
		super();
	}

	public Course(long id, String prefix, String name, int code) {
		super();
		this.id = id;
		this.prefix = prefix;
		this.name = name;
		this.code = code;
	}

}
