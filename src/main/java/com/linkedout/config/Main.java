package com.linkedout;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.dao.*;
import com.linkedout.model.*;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        System.out.println("Starting LinkedOut Tracker end-to-end test...");

        // 0. Establish Connection
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) {
            System.out.println("Failed to connect to the database. Exiting...");
            return;
        }

        // Shared dates for testing
        Date currentDate = Date.valueOf("2026-06-21");
        Date futureDate = Date.valueOf("2026-07-01");

        try {
            // 1. Add Company
            System.out.println("\n--- Inserting Company ---");
            CompanyDAO companyDAO = new CompanyDAO();
            Company company = new Company("Amazon", "E-comm", "Bangalore", "amazon.in", "Great work culture");
            companyDAO.addCompany(company);
            companyDAO.getAllCompanies();
            companyDAO.getCompanyById(1);

            // 2. Add Role (Linked to Company ID 1)
            System.out.println("\n--- Inserting Role ---");
            RoleDAO roleDAO = new RoleDAO();
            Role role = new Role(1, "Product Manager", Role.RoleType.SDE, Role.WorkMode.hybrid, 60, 60);
            roleDAO.addRole(role);

            // 3. Add Application (Linked to Role ID 1)
            System.out.println("\n--- Inserting Application ---");
            ApplicationDAO applicationDAO = new ApplicationDAO();
            Application application = new Application(1, currentDate, Application.Source.LinkedIn);
            applicationDAO.addApplication(application);

            // 4. Add Stage (Linked to Application ID 1)
            System.out.println("\n--- Inserting Stage ---");
            StageDAO stageDAO = new StageDAO();
            Stage stage = new Stage(1, Stage.Type.HR, currentDate, "Scheduled first round");
            stageDAO.addStage(stage);

            // 5. Add Contact (Linked to Company ID 1)
            System.out.println("\n--- Inserting Contact ---");
            ContactDAO contactDAO = new ContactDAO();
            Contact contact = new Contact(1, "Jane Doe", "Senior SDE", "College Alumni", "linkedin.com/in/janedoe");
            contactDAO.addContact(contact);

            // 6. Add Referral (Links Application ID 1 and Contact ID 1)
            System.out.println("\n--- Inserting Referral ---");
            ReferralDAO referralDAO = new ReferralDAO();
            Referral referral = new Referral(1, 1);
            referralDAO.addReferral(referral);

            // 7. Add Reminder (Linked to Application ID 1)
            System.out.println("\n--- Inserting Reminder ---");
            ReminderDAO reminderDAO = new ReminderDAO();
            Reminder reminder = new Reminder(1, futureDate, "Follow up with HR about OA results");
            reminderDAO.addReminder(reminder);

            // 8. Add Offer (Linked to Application ID 1)
            System.out.println("\n--- Inserting Offer ---");
            OfferDAO offerDAO = new OfferDAO();
            Offer offer = new Offer(1, 6500000, futureDate, futureDate, "Sign-on bonus included");
            offerDAO.addOffer(offer);

            // 9. Add Document Tracking (Linked to Application ID 1)
            System.out.println("\n--- Inserting Document ---");
            DocumentDAO documentDAO = new DocumentDAO();
            Document document = new Document(1, "v2_PM_Resume", "Custom Amazon Cover Letter");
            documentDAO.addDocument(document);

            System.out.println("\n✅ All 9 tables tested successfully! Database layer is complete.");

        } catch (Exception e) {
            System.out.println("\n❌ An error occurred during database operations:");
            e.printStackTrace();
        }
    }
}