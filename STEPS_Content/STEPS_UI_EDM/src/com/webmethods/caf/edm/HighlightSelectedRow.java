package com.webmethods.caf.edm;

import org.apache.commons.collections.buffer.CircularFifoBuffer;

import com.webmethods.caf.faces.bean.BaseFacesSessionBean;

public class HighlightSelectedRow extends BaseFacesSessionBean {

	private CircularFifoBuffer selectedRowsQueueCache;
	private java.lang.Boolean isRender = false;

	public CircularFifoBuffer getSelectedRowsQueueCache() {
		if(selectedRowsQueueCache == null){
			selectedRowsQueueCache = new CircularFifoBuffer();
		}
		return selectedRowsQueueCache;
	}

	public void setSelectedRowsQueueCache(CircularFifoBuffer selectedRowsQueueCache) {
		this.selectedRowsQueueCache = selectedRowsQueueCache;
	}
	
	
	
	public java.lang.Boolean getIsRender() {
		return isRender;
	}

	public void setIsRender(java.lang.Boolean isRender) {
		this.isRender = isRender;
	}

	@Override
	protected void release() {
		// TODO Auto-generated method stub
		
	}
}
