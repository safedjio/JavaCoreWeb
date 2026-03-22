package com.safedjio.javacoreweb.command;

import com.safedjio.javacoreweb.command.impl.AddUserCommand;
import com.safedjio.javacoreweb.command.impl.DefaultCommand;
import com.safedjio.javacoreweb.command.impl.LogginCommand;
import com.safedjio.javacoreweb.command.impl.LogoutCommand;

public enum CommandType {
    ADD_USER(new AddUserCommand()),
    LOGIN(new LogginCommand()),
    LOGOUT(new LogoutCommand()),
    DEFAULT(new DefaultCommand());
    Command command;
    CommandType(Command command) {
        this.command = command;
    }

    public static Command define(String commandStr) {
        CommandType current = CommandType.valueOf(commandStr.toUpperCase());
        return current.command;
    }
}
