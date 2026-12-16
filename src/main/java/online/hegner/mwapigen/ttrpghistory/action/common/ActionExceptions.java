package online.hegner.mwapigen.ttrpghistory.action.common;

import java.util.List;

import online.hegner.mwapigen.ttrpghistory.common.Exceptions;
import online.hegner.mwapigen.ttrpghistory.common.Exceptions.ApiException;

public class ActionExceptions {

	public static class MultipleExceptions extends ApiException {
		@SuppressWarnings("methodref.receiver.bound")
		public MultipleExceptions(List<ApiException> list) {
			super(list.size()+" errors occurred");
			list.forEach(this::addSuppressed);
		}
	}
}
