package com.ehs.app.utils;

import com.ehs.app.bo.Pagination;

/**
 * 
 * @author developer
 *
 */

public class Utils {
	
	/**
	 * Prepare the Pagination Object according to provided page count and limit
	 * 
	 * @param current_page
	 * @param count
	 * @param limit
	 * @return
	 */
	public static Pagination getPagination(int current_page, long count, int limit) {
		// get Page Count
		float pages = ((float) count / (float) limit);
		int page_count = (int) Math.ceil(pages);

		// check whether page have previous page
		boolean has_prev_page = true;
		if (current_page == 1) {
			has_prev_page = false;
		}

		// check whether page have next page
		boolean has_next_page = true;
		if (current_page >= page_count) {
			has_next_page = false;
		}

		// Set the Page Data
		Pagination pagination = new Pagination(page_count, current_page, has_next_page, has_prev_page, count,
				limit);

		return pagination;
	}

}


