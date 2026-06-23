package com.webmethods.caf.dsa;

public class DisabilityCategoryAndTypeList {
	
	private int parentId;
	private int rowId;
	
	private String categoryName;
	private String typeName;
	private String notListedInfo;
	private int typeId;
	
	private boolean selected;

	public DisabilityCategoryAndTypeList() {
		this.parentId = 0;
		this.rowId = 0;
		this.categoryName = "";
		this.typeName = "";
		this.setNotListedInfo("");
		this.typeId = 0;
		this.selected = false;
	}

	public int getParentId() {
		return parentId;
	}

	public void setParentId(int parentId) {
		this.parentId = parentId;
	}

	public int getRowId() {
		return rowId;
	}

	public void setRowId(int rowId) {
		this.rowId = rowId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	/**
	 * @return the selected
	 */
	public boolean isSelected() {
		return selected;
	}

	/**
	 * @param selected the selected to set
	 */
	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	/**
	 * @return the typeId
	 */
	public int getTypeId() {
		return typeId;
	}

	/**
	 * @param typeId the typeId to set
	 */
	public void setTypeId(int typeId) {
		this.typeId = typeId;
	}

	/**
	 * @return the notListedInfo
	 */
	public String getNotListedInfo() {
		return notListedInfo;
	}

	/**
	 * @param notListedInfo the notListedInfo to set
	 */
	public void setNotListedInfo(String notListedInfo) {
		this.notListedInfo = notListedInfo;
	}
	
	
}
