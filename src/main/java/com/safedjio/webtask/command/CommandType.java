package com.safedjio.webtask.command;

import com.safedjio.webtask.command.impl.*;

public enum CommandType {
    LOGIN(new LoginCommand()),
    LOGOUT(new LogoutCommand()),
    REGISTER(new RegisterCommand()),
    DEFAULT(new DefaultCommand()),
    SHOW_ITEMS(new ShowItemsCommand()),
    SHOW_ITEM_DETAIL(new ShowItemDetailCommand()),
    SHOW_USER_ORDERS(new ShowUserOrdersCommand()),
    CREATE_ORDER(new CreateOrderCommand()),
    CANCEL_ORDER(new CancelOrderCommand());

    private final Command command;
    CommandType(Command command) { this.command = command; }
    public Command getCommand() { return command; }
}
