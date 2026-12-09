package com.example.order.web.portlet.action;

import com.example.order.constants.OrderPortletKeys;
import com.example.order.service.OrderLocalService;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * Template only: replace the order package, service and parameter names.
 */
@Component(
	property = {
		"javax.portlet.name=" + OrderPortletKeys.ORDER,
		"mvc.command.name=/order/save"
	},
	service = MVCActionCommand.class
)
public class SaveOrderMVCActionCommand extends BaseMVCActionCommand {

	private static final Log logger = LogFactoryUtil.getLog(
		SaveOrderMVCActionCommand.class);

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		long orderId = ParamUtil.getLong(actionRequest, "orderId");
		String name = ParamUtil.getString(actionRequest, "name");

		if (Validator.isNull(name)) {
			SessionErrors.add(actionRequest, "name-required");

			hideDefaultErrorMessage(actionRequest);

			return;
		}

		ServiceContext serviceContext = ServiceContextFactory.getInstance(
			SaveOrderMVCActionCommand.class.getName(), actionRequest);

		if (orderId > 0) {
			orderLocalService.updateOrder(orderId, name, serviceContext);
		}
		else {
			orderLocalService.addOrder(name, serviceContext);
		}

		SessionMessages.add(actionRequest, "order-saved-successfully");

		sendRedirect(actionRequest, actionResponse);
	}

	@Reference
	private OrderLocalService orderLocalService;

}
