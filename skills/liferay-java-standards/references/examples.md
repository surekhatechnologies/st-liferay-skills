# Before and after

## Logger and null checks

Avoid:

```java
public class OrderHelper {
    private OrderService _orderService;
    private static Log _log = LogFactoryUtil.getLog(OrderHelper.class);

    public String label(Order order) {
        if (order == null) return "none";
        System.out.println("order " + order.getId());
        return order.isOpen() ? "open" : "closed";
    }
}
```

Prefer:

```java
public class OrderHelper {

    private static final Log logger = LogFactoryUtil.getLog(OrderHelper.class);

    public String getLabel(Order order) {
        if (Validator.isNull(order)) {
            return "none";
        }

        if (logger.isDebugEnabled()) {
            logger.debug(StringBundler.concat("Order ", order.getId()));
        }

        if (order.isOpen()) {
            return "open";
        }

        return "closed";
    }
}
```

## Dependency injection

Avoid:

```java
@Component(service = OrderChecker.class)
public class OrderChecker {
    public void check(long orderId) {
        OrderLocalServiceUtil.getOrder(orderId);
    }
}
```

Prefer:

```java
@Component(service = OrderChecker.class)
public class OrderChecker {

    public void check(long orderId) throws PortalException {
        orderLocalService.getOrder(orderId);
    }

    @Reference
    private OrderLocalService orderLocalService;

}
```

## Permission check in the service layer

```java
public Order updateOrder(long orderId, String name) throws PortalException {
    orderModelResourcePermission.check(getPermissionChecker(), orderId, ActionKeys.UPDATE);

    return orderLocalService.updateOrder(orderId, name);
}
```

## Exceptions

Avoid `catch (Exception e) { }`. Catch the specific exception, log it with the exception as the last argument, and either rethrow or show a message with `SessionErrors`.
