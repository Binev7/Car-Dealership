package com.company.oop.dealership.commands;

import com.company.oop.dealership.core.contracts.VehicleDealershipRepository;
import com.company.oop.dealership.models.contracts.User;
import com.company.oop.dealership.models.enums.UserRole;

import java.util.List;

public class ShowUsersCommand extends BaseCommand {

    public ShowUsersCommand(VehicleDealershipRepository repository) {
        super(repository);
    }

    @Override
    protected boolean requiresLogin() {
        return false;
    }

    @Override
    protected String executeCommand(List<String> parameters) {
        User loggedInUser = getVehicleDealershipRepository().getLoggedInUser();
        if (loggedInUser == null) {
            throw new IllegalArgumentException("No user is logged in.");
        }

        if (loggedInUser.getRole() != UserRole.ADMIN) {
            throw new IllegalArgumentException("Logged in user is not an admin.");
        }

        List<User> users = getVehicleDealershipRepository().getUsers();

        if (users.isEmpty()) {
            return "--USERS--" + System.lineSeparator() + "--NO USERS--";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("--USERS--").append(System.lineSeparator());

        int index = 1;
        for (User user : users) {
            String username = user.getUsername();
            String fullName = user.getFirstName() + " " + user.getLastName();

            UserRole role = user.getRole();
            String roleFormatted = role.name().charAt(0) + role.name().substring(1).toLowerCase();

            sb.append(String.format("%d. Username: %s, FullName: %s, Role: %s",
                            index++, username, fullName, roleFormatted))
                    .append(System.lineSeparator());
        }

        return sb.toString().trim();
    }
}
