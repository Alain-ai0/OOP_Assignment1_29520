package com.auca.main;

import com.auca.abstracts.*;
import com.auca.corporatetaxpayer.CorporateTaxpayer;
import com.auca.exceptions.*;
import com.auca.individualtaxpayer.IndividualTaxpayer;
import com.auca.interfaces.Identifiable;
import com.auca.penalty.Penalty;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxassessment.TaxAssessment;
import com.auca.taxclearance.TaxClearance;
import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.taxobligation.TaxObligation;
import com.auca.taxpayment.TaxPayment;
import com.auca.taxrefund.TaxRefund;
import com.auca.taxtype.TaxType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    private static final IndividualTaxpayer[] INDIVIDUALS = new IndividualTaxpayer[100];
    private static int individualCount = 0;

    private static final CorporateTaxpayer[] CORPORATES = new CorporateTaxpayer[100];
    private static int corporateCount = 0;

    private static final RevenueOfficer[] OFFICERS = new RevenueOfficer[100];
    private static int officerCount = 0;

    private static final TaxType[] TAX_TYPES = new TaxType[100];
    private static int taxTypeCount = 0;

    private static final TaxObligation[] OBLIGATIONS = new TaxObligation[200];
    private static int obligationCount = 0;

    private static final TaxDeclaration[] DECLARATIONS = new TaxDeclaration[200];
    private static int declarationCount = 0;

    private static final TaxAssessment[] ASSESSMENTS = new TaxAssessment[200];
    private static int assessmentCount = 0;

    private static final TaxPayment[] PAYMENTS = new TaxPayment[300];
    private static int paymentCount = 0;

    private static final Penalty[] PENALTIES = new Penalty[200];
    private static int penaltyCount = 0;

    private static final TaxRefund[] REFUNDS = new TaxRefund[200];
    private static int refundCount = 0;

    private static final TaxClearance[] CLEARANCES = new TaxClearance[200];
    private static int clearanceCount = 0;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1": registerIndividual(); break;
                case "2": registerCorporate(); break;
                case "3": registerOfficer(); break;
                case "4": registerTaxType(); break;
                case "5": createObligation(); break;
                case "6": fileDeclaration(); break;
                case "7": assessDeclaration(); break;
                case "8": confirmAssessment(); break;
                case "9": viewAllRecords(); break;
                case "10": viewDeclarationHistory(); break;
                case "11": viewAssessmentHistory(); break;
                case "12": recordPayment(); break;
                case "13": calculatePenalty(); break;
                case "14": handleRefund(); break;
                case "15": handleClearance(); break;
                case "16": searchByIdOrTin(); break;
                case "17": updateEligibleRecord(); break;
                case "18": viewTaxpayerStatement(); break;
                case "19": viewOutstandingBalances(); break;
                case "20": viewTaxReports(); break;
                case "21": demonstratePolymorphism(); break;
                case "0": running = false; System.out.println("Exiting TAMS. Goodbye."); break;
                default: System.out.println("Invalid option. Choose 0-21.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== TAX ADMINISTRATION MANAGEMENT SYSTEM ===");
        System.out.println("1. Register Individual Taxpayer      12. Record Tax Payment");
        System.out.println("2. Register Corporate Taxpayer       13. Calculate / Record Penalty");
        System.out.println("3. Register Revenue Officer          14. Request / Approve Refund");
        System.out.println("4. Register Tax Type                 15. Request / Issue Tax Clearance");
        System.out.println("5. Create Tax Obligation             16. Search Record by ID / TIN");
        System.out.println("6. File Tax Declaration              17. Update Eligible Record");
        System.out.println("7. Assess Declaration                18. View Taxpayer Statement");
        System.out.println("8. Confirm Assessment                19. View Outstanding Balances");
        System.out.println("9. View All Records                  20. View Tax Reports");
        System.out.println("10. View Declaration History         21. Demonstrate Polymorphism");
        System.out.println("11. View Assessment History          0. Exit");
        System.out.print("Select option: ");
    }

    private static String promptString(String label) {
        while (true) {
            System.out.print(label + ": ");
            String line = SCANNER.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("Input cannot be blank.");
        }
    }

    private static LocalDate promptDate(String label) {
        while (true) {
            System.out.print(label + " [YYYY-MM-DD]: ");
            String s = SCANNER.nextLine().trim();
            try {
                return LocalDate.parse(s);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use strict YYYY-MM-DD format.");
            }
        }
    }

    private static BigDecimal promptMoney(String label) {
        while (true) {
            System.out.print(label + " [amount]: ");
            String s = SCANNER.nextLine().trim();
            try {
                BigDecimal val = new BigDecimal(s);
                if (val.scale() > 2) {
                    System.out.println("At most 2 decimal places allowed.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    private static boolean promptYesNo(String label) {
        while (true) {
            System.out.print(label + " [YES/NO]: ");
            String s = SCANNER.nextLine().trim().toUpperCase();
            if ("YES".equals(s) || "Y".equals(s)) return true;
            if ("NO".equals(s) || "N".equals(s)) return false;
            System.out.println("Enter YES or NO.");
        }
    }

    private static boolean isTinTaken(String tin) {
        for (int i = 0; i < individualCount; i++) {
            if (INDIVIDUALS[i].getTin().equals(tin)) return true;
        }
        for (int i = 0; i < corporateCount; i++) {
            if (CORPORATES[i].getTin().equals(tin)) return true;
        }
        return false;
    }

    private static RegisteredTaxpayer findTaxpayerByTin(String tin) {
        for (int i = 0; i < individualCount; i++) {
            if (INDIVIDUALS[i].getTin().equals(tin)) return INDIVIDUALS[i];
        }
        for (int i = 0; i < corporateCount; i++) {
            if (CORPORATES[i].getTin().equals(tin)) return CORPORATES[i];
        }
        return null;
    }

    private static TaxType findTaxTypeByCodeOrId(String key) {
        for (int i = 0; i < taxTypeCount; i++) {
            if (TAX_TYPES[i].getId().equalsIgnoreCase(key) || TAX_TYPES[i].getTaxCode().equalsIgnoreCase(key)) {
                return TAX_TYPES[i];
            }
        }
        return null;
    }

    private static TaxObligation findObligationById(String id) {
        for (int i = 0; i < obligationCount; i++) {
            if (OBLIGATIONS[i].getId().equalsIgnoreCase(id)) return OBLIGATIONS[i];
        }
        return null;
    }

    private static TaxDeclaration findDeclarationById(String id) {
        for (int i = 0; i < declarationCount; i++) {
            if (DECLARATIONS[i].getId().equalsIgnoreCase(id)) return DECLARATIONS[i];
        }
        return null;
    }

    private static TaxAssessment findAssessmentById(String id) {
        for (int i = 0; i < assessmentCount; i++) {
            if (ASSESSMENTS[i].getId().equalsIgnoreCase(id)) return ASSESSMENTS[i];
        }
        return null;
    }

    private static RevenueOfficer findOfficerByIdOrStaff(String key) {
        for (int i = 0; i < officerCount; i++) {
            if (OFFICERS[i].getId().equalsIgnoreCase(key) || OFFICERS[i].getStaffNumber().equalsIgnoreCase(key)) {
                return OFFICERS[i];
            }
        }
        return null;
    }

    private static void registerIndividual() {
        if (individualCount >= INDIVIDUALS.length) {
            System.out.println("Individual taxpayer storage is full.");
            return;
        }
        IndividualTaxpayer ind = new IndividualTaxpayer();
        int step = 1;
        while (step >= 1 && step <= 4) {
            if (step == 1) {
                System.out.println("--- STEP 1 OF 4: PARTY DETAILS ---");
                ind.setPartyId(promptString("01 Party ID [String, unique, 4-30]"));
                ind.setFirstName(promptString("02 First Name [2-60]"));
                ind.setLastName(promptString("03 Last Name [2-60]"));
                ind.setEmail(promptString("04 Email [<=120]"));
                ind.setPhoneNumber(promptString("05 Phone [10-15 digits]"));
                ind.setDateOfBirth(promptDate("06 Date of Birth"));
            } else if (step == 2) {
                System.out.println("--- STEP 2 OF 4: REGISTRATION ---");
                ind.setTin(promptString("07 TIN [9 unique digits]"));
                ind.setRegistrationDate(promptDate("08 Registration Date"));
                ind.setTaxpayerStatus(promptString("09 Status [ACTIVE/INACTIVE/SUSPENDED]").toUpperCase());
                ind.setDistrict(promptString("10 District"));
                ind.setSector(promptString("11 Sector"));
                ind.setTaxOffice(promptString("12 Tax Office"));
            } else if (step == 3) {
                System.out.println("--- STEP 3 OF 4: INDIVIDUAL DETAILS ---");
                ind.setNationalId(promptString("13 National ID [16 digits]"));
                ind.setOccupation(promptString("14 Occupation"));
                ind.setBusinessName(promptString("15 Business Name"));
                ind.setBusinessStartDate(promptDate("16 Business Start Date"));
                ind.setAnnualTurnover(promptMoney("17 Annual Turnover"));
                ind.setResident(promptYesNo("18 Resident"));
            } else {
                System.out.println("--- STEP 4 OF 4: REVIEW ALL 18 FIELDS ---");
                ind.printDetails();
                System.out.println("[1] SAVE  [2] EDIT FIELD  [3] BACK  [0] CANCEL");
                String act = SCANNER.nextLine().trim();
                if ("0".equals(act)) {
                    System.out.println("Cancelled. Nothing saved.");
                    return;
                } else if ("3".equals(act)) {
                    step = 3;
                    continue;
                } else if ("2".equals(act)) {
                    editIndividualField(ind);
                    continue;
                } else if ("1".equals(act)) {
                    try {
                        if (isTinTaken(ind.getTin())) {
                            throw new DuplicateRecordException("Duplicate TIN across taxpayers: " + ind.getTin());
                        }
                        for (int i = 0; i < individualCount; i++) {
                            if (INDIVIDUALS[i].getNationalId().equals(ind.getNationalId())) {
                                throw new DuplicateRecordException("Duplicate National ID: " + ind.getNationalId());
                            }
                            if (INDIVIDUALS[i].getId().equals(ind.getPartyId())) {
                                throw new DuplicateRecordException("Duplicate Party ID: " + ind.getPartyId());
                            }
                        }
                        ind.validate();
                        INDIVIDUALS[individualCount++] = ind;
                        System.out.println("Saved Individual Taxpayer: " + ind.getSummary());
                        return;
                    } catch (ValidationException | DuplicateRecordException e) {
                        System.out.println("Error: " + e.getMessage());
                        continue;
                    }
                }
            }
            System.out.print("NEXT / BACK / CANCEL: ");
            String nav = SCANNER.nextLine().trim().toUpperCase();
            if ("CANCEL".equals(nav)) {
                System.out.println("Discarded unsaved work.");
                return;
            } else if ("BACK".equals(nav)) {
                step = Math.max(1, step - 1);
            } else {
                step++;
            }
        }
    }

    private static void editIndividualField(IndividualTaxpayer ind) {
        System.out.print("Enter field number (1-18): ");
        String f = SCANNER.nextLine().trim();
        switch (f) {
            case "1": ind.setPartyId(promptString("Party ID")); break;
            case "2": ind.setFirstName(promptString("First Name")); break;
            case "3": ind.setLastName(promptString("Last Name")); break;
            case "4": ind.setEmail(promptString("Email")); break;
            case "5": ind.setPhoneNumber(promptString("Phone")); break;
            case "6": ind.setDateOfBirth(promptDate("DOB")); break;
            case "7": ind.setTin(promptString("TIN")); break;
            case "8": ind.setRegistrationDate(promptDate("Reg Date")); break;
            case "9": ind.setTaxpayerStatus(promptString("Status").toUpperCase()); break;
            case "10": ind.setDistrict(promptString("District")); break;
            case "11": ind.setSector(promptString("Sector")); break;
            case "12": ind.setTaxOffice(promptString("Tax Office")); break;
            case "13": ind.setNationalId(promptString("National ID")); break;
            case "14": ind.setOccupation(promptString("Occupation")); break;
            case "15": ind.setBusinessName(promptString("Business Name")); break;
            case "16": ind.setBusinessStartDate(promptDate("Business Start Date")); break;
            case "17": ind.setAnnualTurnover(promptMoney("Annual Turnover")); break;
            case "18": ind.setResident(promptYesNo("Resident")); break;
            default: System.out.println("Unknown field.");
        }
    }

    private static void registerCorporate() {
        if (corporateCount >= CORPORATES.length) {
            System.out.println("Corporate taxpayer storage is full.");
            return;
        }
        CorporateTaxpayer corp = new CorporateTaxpayer();
        corp.setPartyId(promptString("Party ID [4-30]"));
        corp.setFirstName(promptString("Contact First Name"));
        corp.setLastName(promptString("Contact Last Name"));
        corp.setEmail(promptString("Email"));
        corp.setPhoneNumber(promptString("Phone"));
        corp.setDateOfBirth(promptDate("Contact DOB"));
        corp.setTin(promptString("TIN [9 digits]"));
        corp.setRegistrationDate(promptDate("Registration Date"));
        corp.setTaxpayerStatus(promptString("Status [ACTIVE/INACTIVE/SUSPENDED]").toUpperCase());
        corp.setDistrict(promptString("District"));
        corp.setSector(promptString("Sector"));
        corp.setTaxOffice(promptString("Tax Office"));
        corp.setCompanyRegistrationNo(promptString("Company Reg No [5-30 A-Z0-9-]").toUpperCase());
        corp.setLegalName(promptString("Legal Name [3-120]"));
        corp.setIncorporationDate(promptDate("Incorporation Date"));
        corp.setBusinessSector(promptString("Business Sector"));
        corp.setAuthorizedRepresentative(promptString("Authorized Representative"));
        corp.setAnnualTurnover(promptMoney("Annual Turnover"));

        if (!promptYesNo("Save Corporate Taxpayer")) {
            System.out.println("Cancelled.");
            return;
        }
        try {
            if (isTinTaken(corp.getTin())) {
                throw new DuplicateRecordException("Duplicate TIN: " + corp.getTin());
            }
            for (int i = 0; i < corporateCount; i++) {
                if (CORPORATES[i].getCompanyRegistrationNo().equals(corp.getCompanyRegistrationNo())) {
                    throw new DuplicateRecordException("Duplicate Company Reg No: " + corp.getCompanyRegistrationNo());
                }
            }
            corp.validate();
            CORPORATES[corporateCount++] = corp;
            System.out.println("Saved Corporate Taxpayer: " + corp.getSummary());
        } catch (ValidationException | DuplicateRecordException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registerOfficer() {
        if (officerCount >= OFFICERS.length) {
            System.out.println("Officer storage is full.");
            return;
        }
        RevenueOfficer off = new RevenueOfficer();
        off.setPartyId(promptString("Party ID"));
        off.setFirstName(promptString("First Name"));
        off.setLastName(promptString("Last Name"));
        off.setEmail(promptString("Email"));
        off.setPhoneNumber(promptString("Phone"));
        off.setDateOfBirth(promptDate("DOB"));
        off.setStaffNumber(promptString("Staff Number"));
        off.setDepartment(promptString("Department"));
        off.setRole(promptString("Role"));
        off.setHireDate(promptDate("Hire Date"));
        off.setApprovalLimit(promptMoney("Approval Limit"));
        off.setActive(promptYesNo("Active"));

        if (!promptYesNo("Save Revenue Officer")) return;
        try {
            for (int i = 0; i < officerCount; i++) {
                if (OFFICERS[i].getStaffNumber().equalsIgnoreCase(off.getStaffNumber())) {
                    throw new DuplicateRecordException("Duplicate staff number.");
                }
            }
            off.validate();
            OFFICERS[officerCount++] = off;
            System.out.println("Saved Officer: " + off.getSummary());
        } catch (ValidationException | DuplicateRecordException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registerTaxType() {
        if (taxTypeCount >= TAX_TYPES.length) {
            System.out.println("TaxType storage is full.");
            return;
        }
        TaxType tt = new TaxType();
        tt.setTaxTypeId(promptString("Tax Type ID"));
        tt.setTaxCode(promptString("Tax Code").toUpperCase());
        tt.setTaxName(promptString("Tax Name"));
        tt.setRate(promptMoney("Rate [0-100]"));
        tt.setFilingFrequency(promptString("Filing Frequency [MONTHLY/QUARTERLY/ANNUAL]").toUpperCase());
        tt.setActive(promptYesNo("Active"));

        if (!promptYesNo("Save Tax Type")) return;
        try {
            for (int i = 0; i < taxTypeCount; i++) {
                if (TAX_TYPES[i].getTaxCode().equalsIgnoreCase(tt.getTaxCode()) || TAX_TYPES[i].getId().equalsIgnoreCase(tt.getId())) {
                    throw new DuplicateRecordException("Duplicate tax code or ID.");
                }
            }
            tt.validate();
            TAX_TYPES[taxTypeCount++] = tt;
            System.out.println("Saved TaxType: " + tt.getSummary());
        } catch (ValidationException | DuplicateRecordException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void createObligation() {
        if (obligationCount >= OBLIGATIONS.length) return;
        try {
            String tin = promptString("Taxpayer TIN");
            RegisteredTaxpayer tp = findTaxpayerByTin(tin);
            if (tp == null) throw new RecordNotFoundException("Taxpayer not found for TIN: " + tin);
            if (!tp.isActive()) throw new PrerequisiteMissingException("Taxpayer is not active.");

            String code = promptString("Tax Type Code or ID");
            TaxType tt = findTaxTypeByCodeOrId(code);
            if (tt == null) throw new RecordNotFoundException("Tax type not found: " + code);
            if (!tt.isActive()) throw new PrerequisiteMissingException("Tax type is not active.");

            String id = promptString("Obligation ID");
            LocalDate start = promptDate("Period Start");
            LocalDate end = promptDate("Period End");
            LocalDate due = promptDate("Due Date");

            if (start.isAfter(end) || due.isBefore(end)) {
                throw new InvalidTaxPeriodException("Invalid period or due date precedes period end.");
            }
            for (int i = 0; i < obligationCount; i++) {
                TaxObligation existing = OBLIGATIONS[i];
                if (existing.getId().equalsIgnoreCase(id)) {
                    throw new DuplicateRecordException("Duplicate obligation ID.");
                }
                if (existing.getTaxpayer().getTin().equals(tp.getTin())
                        && existing.getTaxType().getId().equals(tt.getId())) {
                    boolean overlaps = !start.isAfter(existing.getPeriodEnd()) && !end.isBefore(existing.getPeriodStart());
                    if (overlaps) {
                        throw new InvalidTaxPeriodException("Overlapping obligation exists for this taxpayer and tax type.");
                    }
                }
            }
            if (!promptYesNo("Save Obligation")) return;
            TaxObligation ob = new TaxObligation(id, tp, tt, start, end, due);
            ob.validate();
            OBLIGATIONS[obligationCount++] = ob;
            System.out.println("Created Obligation: " + ob.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void fileDeclaration() {
        if (declarationCount >= DECLARATIONS.length) return;
        try {
            String obId = promptString("Obligation ID");
            TaxObligation ob = findObligationById(obId);
            if (ob == null) throw new RecordNotFoundException("Obligation not found: " + obId);

            for (int i = 0; i < declarationCount; i++) {
                TaxDeclaration d = DECLARATIONS[i];
                if (d.getObligation().getId().equalsIgnoreCase(obId) && d.isActive()) {
                    throw new DuplicateRecordException("An active declaration already exists for this obligation.");
                }
            }

            String declId = promptString("Declaration ID");
            LocalDate filed = promptDate("Filing Date");
            BigDecimal taxable = promptMoney("Taxable Amount");
            BigDecimal declared = promptMoney("Declared Tax");

            BigDecimal expected = taxable.multiply(ob.getTaxType().getRate())
                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
            if (declared.subtract(expected).abs().compareTo(new BigDecimal("0.01")) > 0) {
                throw new InvalidTaxCalculationException("Declared tax differs from expected tax (" + expected + ") by more than 0.01.");
            }

            if (!promptYesNo("Save Declaration")) return;
            String status = filed.isAfter(ob.getDueDate()) ? "LATE" : "FILED";
            TaxDeclaration decl = new TaxDeclaration(declId, ob, filed, taxable, declared, status);
            decl.validate();
            DECLARATIONS[declarationCount++] = decl;
            System.out.println("Filed Declaration: " + decl.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void assessDeclaration() {
        if (assessmentCount >= ASSESSMENTS.length) return;
        try {
            String declId = promptString("Declaration ID");
            TaxDeclaration decl = findDeclarationById(declId);
            if (decl == null) throw new RecordNotFoundException("Declaration not found: " + declId);
            if ("REJECTED".equalsIgnoreCase(decl.getStatus())) {
                throw new InvalidStatusTransitionException("Rejected declaration cannot be assessed.");
            }
            String assId = promptString("Assessment ID");
            BigDecimal assessedTax = promptMoney("Assessed Tax");
            BigDecimal adj = promptMoney("Adjustment Amount");
            LocalDate date = promptDate("Assessment Date");

            if (!promptYesNo("Save DRAFT Assessment")) return;
            TaxAssessment ass = new TaxAssessment(assId, decl, assessedTax, adj, date, "DRAFT");
            ass.validate();
            ASSESSMENTS[assessmentCount++] = ass;
            decl.setStatus("ASSESSED");
            System.out.println("Created Assessment: " + ass.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void confirmAssessment() {
        try {
            String assId = promptString("Assessment ID to confirm");
            TaxAssessment ass = findAssessmentById(assId);
            if (ass == null) throw new RecordNotFoundException("Assessment not found.");
            if ("CANCELLED".equalsIgnoreCase(ass.getStatus())) {
                throw new InvalidStatusTransitionException("Cancelled assessment cannot be confirmed.");
            }
            if (!promptYesNo("Confirm assessment " + assId)) return;
            ass.setStatus("CONFIRMED");
            ass.validate();
            System.out.println("Assessment confirmed: " + ass.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void recordPayment() {
        if (paymentCount >= PAYMENTS.length) return;
        try {
            String assId = promptString("Confirmed Assessment ID");
            TaxAssessment ass = findAssessmentById(assId);
            if (ass == null) throw new RecordNotFoundException("Assessment not found.");
            if (!"CONFIRMED".equalsIgnoreCase(ass.getStatus())) {
                throw new InvalidStatusTransitionException("Assessment must be CONFIRMED.");
            }

            String payId = promptString("Payment ID");
            String ref = promptString("Payment Reference");
            for (int i = 0; i < paymentCount; i++) {
                if (PAYMENTS[i].getPaymentReference().equalsIgnoreCase(ref)) {
                    throw new DuplicateRecordException("Duplicate payment reference: " + ref);
                }
            }

            BigDecimal amount = promptMoney("Payment Amount");
            LocalDate date = promptDate("Payment Date");
            String method = promptString("Payment Method");

            BigDecimal paidSoFar = sumPaymentsForAssessment(assId);
            BigDecimal balance = ass.getTotalAmount().subtract(paidSoFar);
            if (amount.compareTo(balance) > 0) {
                throw new OverpaymentException("Payment exceeds outstanding balance (" + balance + ").");
            }

            if (!promptYesNo("Save Payment")) {
                System.out.println("Payment cancelled. No record saved.");
                return;
            }
            TaxPayment pay = new TaxPayment(payId, ass, ref, amount, date, method);
            pay.validate();
            PAYMENTS[paymentCount++] = pay;
            System.out.println("Recorded Payment: " + pay.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static BigDecimal sumPaymentsForAssessment(String assId) {
        BigDecimal sum = BigDecimal.ZERO;
        for (int i = 0; i < paymentCount; i++) {
            if (PAYMENTS[i].getAssessment().getId().equalsIgnoreCase(assId)) {
                sum = sum.add(PAYMENTS[i].getAmount());
            }
        }
        return sum;
    }

    private static void calculatePenalty() {
        if (penaltyCount >= PENALTIES.length) return;
        try {
            String obId = promptString("Obligation ID");
            TaxObligation ob = findObligationById(obId);
            if (ob == null) throw new RecordNotFoundException("Obligation not found.");

            String penId = promptString("Penalty ID");
            String type = promptString("Penalty Type [e.g. LATE_FILING]").toUpperCase();
            for (int i = 0; i < penaltyCount; i++) {
                if (PENALTIES[i].getObligation().getId().equalsIgnoreCase(obId)
                        && PENALTIES[i].getPenaltyType().equalsIgnoreCase(type)) {
                    throw new DuplicateRecordException("Penalty already exists for obligation and type.");
                }
            }
            BigDecimal base = promptMoney("Base Amount");
            BigDecimal rate = new BigDecimal("5.00");
            BigDecimal amt = Penalty.calculatePenalty(base, rate);
            if (!promptYesNo("Save Penalty of " + amt)) return;
            Penalty pen = new Penalty(penId, ob, type, base, rate, amt);
            pen.validate();
            PENALTIES[penaltyCount++] = pen;
            System.out.println("Recorded Penalty: " + pen.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleRefund() {
        if (refundCount >= REFUNDS.length) return;
        try {
            String mode = promptString("Enter R to Request or A to Approve").toUpperCase();
            if ("R".equals(mode)) {
                String tin = promptString("Taxpayer TIN");
                RegisteredTaxpayer tp = findTaxpayerByTin(tin);
                if (tp == null) throw new RecordNotFoundException("Taxpayer not found.");
                String assId = promptString("Assessment ID");
                TaxAssessment ass = findAssessmentById(assId);
                if (ass == null) throw new RecordNotFoundException("Assessment not found.");

                BigDecimal paid = sumPaymentsForAssessment(assId);
                BigDecimal overpayment = paid.subtract(ass.getTotalAmount());
                if (overpayment.compareTo(BigDecimal.ZERO) <= 0) {
                    throw new OverpaymentException("No verified overpayment on this assessment.");
                }
                for (int i = 0; i < refundCount; i++) {
                    if (REFUNDS[i].getAssessment().getId().equalsIgnoreCase(assId)
                            && "PENDING".equalsIgnoreCase(REFUNDS[i].getStatus())) {
                        throw new DuplicateRecordException("Duplicate pending refund for assessment.");
                    }
                }
                String refId = promptString("Refund ID");
                BigDecimal reqAmt = promptMoney("Requested Amount [max " + overpayment + "]");
                if (reqAmt.compareTo(overpayment) > 0) {
                    throw new OverpaymentException("Requested refund exceeds overpayment.");
                }
                LocalDate reqDate = promptDate("Request Date");
                if (!promptYesNo("Submit Refund Request")) {
                    System.out.println("Refund cancelled.");
                    return;
                }
                TaxRefund r = new TaxRefund(refId, tp, ass, reqAmt, reqDate, "PENDING");
                r.validate();
                REFUNDS[refundCount++] = r;
                System.out.println("Refund requested: " + r.getSummary());
            } else if ("A".equals(mode)) {
                String refId = promptString("Refund ID to approve");
                TaxRefund target = null;
                for (int i = 0; i < refundCount; i++) {
                    if (REFUNDS[i].getId().equalsIgnoreCase(refId)) target = REFUNDS[i];
                }
                if (target == null) throw new RecordNotFoundException("Refund not found.");
                String offKey = promptString("Approving Officer ID or Staff#");
                RevenueOfficer off = findOfficerByIdOrStaff(offKey);
                if (off == null || !off.isActive()) {
                    throw new UnauthorizedApprovalException("Active revenue officer required.");
                }
                if (target.getRequestedAmount().compareTo(off.getApprovalLimit()) > 0) {
                    throw new UnauthorizedApprovalException("Refund exceeds officer approval limit.");
                }
                if (!promptYesNo("Approve refund " + refId)) return;
                target.setStatus("APPROVED");
                target.validate();
                System.out.println("Refund approved: " + target.getSummary());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleClearance() {
        if (clearanceCount >= CLEARANCES.length) return;
        try {
            String tin = promptString("Taxpayer TIN");
            RegisteredTaxpayer tp = findTaxpayerByTin(tin);
            if (tp == null) throw new RecordNotFoundException("Taxpayer not found.");
            if (!tp.isActive()) throw new PrerequisiteMissingException("Taxpayer is not active.");

            String clId = promptString("Clearance ID");
            LocalDate reqDate = promptDate("Request Date");
            LocalDate expDate = promptDate("Expiry Date");
            String offKey = promptString("Approving Officer ID or Staff#");
            RevenueOfficer off = findOfficerByIdOrStaff(offKey);
            if (off == null || !off.isActive()) {
                throw new UnauthorizedApprovalException("Active officer required to issue clearance.");
            }
            if (hasUnpaidOrOverdueForTaxpayer(tin)) {
                throw new InvalidStatusTransitionException("Taxpayer has overdue/unpaid obligations or unresolved declarations.");
            }
            if (!promptYesNo("Approve Tax Clearance")) return;
            TaxClearance tc = new TaxClearance(clId, tp, reqDate, expDate, "APPROVED", off);
            tc.validate();
            CLEARANCES[clearanceCount++] = tc;
            System.out.println("Clearance issued: " + tc.getSummary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static boolean hasUnpaidOrOverdueForTaxpayer(String tin) {
        for (int i = 0; i < obligationCount; i++) {
            TaxObligation ob = OBLIGATIONS[i];
            if (ob.getTaxpayer().getTin().equals(tin) && LocalDate.now().isAfter(ob.getDueDate())) {
                for (int j = 0; j < assessmentCount; j++) {
                    TaxAssessment a = ASSESSMENTS[j];
                    if (a.getDeclaration().getObligation().getId().equals(ob.getId())
                            && "CONFIRMED".equalsIgnoreCase(a.getStatus())) {
                        BigDecimal bal = a.getTotalAmount().subtract(sumPaymentsForAssessment(a.getId()));
                        if (bal.compareTo(BigDecimal.ZERO) > 0) return true;
                    }
                }
            }
        }
        return false;
    }

    private static void viewAllRecords() {
        System.out.println("--- INDIVIDUALS (" + individualCount + ") ---");
        for (int i = 0; i < individualCount; i++) INDIVIDUALS[i].printDetails();
        System.out.println("--- CORPORATES (" + corporateCount + ") ---");
        for (int i = 0; i < corporateCount; i++) CORPORATES[i].printDetails();
        System.out.println("--- OFFICERS (" + officerCount + ") ---");
        for (int i = 0; i < officerCount; i++) OFFICERS[i].printDetails();
        System.out.println("--- TAX TYPES (" + taxTypeCount + ") ---");
        for (int i = 0; i < taxTypeCount; i++) TAX_TYPES[i].printDetails();
        System.out.println("--- OBLIGATIONS (" + obligationCount + ") ---");
        for (int i = 0; i < obligationCount; i++) OBLIGATIONS[i].printDetails();
        System.out.println("--- DECLARATIONS (" + declarationCount + ") ---");
        for (int i = 0; i < declarationCount; i++) DECLARATIONS[i].printDetails();
        System.out.println("--- ASSESSMENTS (" + assessmentCount + ") ---");
        for (int i = 0; i < assessmentCount; i++) ASSESSMENTS[i].printDetails();
        System.out.println("--- PAYMENTS (" + paymentCount + ") ---");
        for (int i = 0; i < paymentCount; i++) PAYMENTS[i].printDetails();
        System.out.println("--- PENALTIES (" + penaltyCount + ") ---");
        for (int i = 0; i < penaltyCount; i++) PENALTIES[i].printDetails();
        System.out.println("--- REFUNDS (" + refundCount + ") ---");
        for (int i = 0; i < refundCount; i++) REFUNDS[i].printDetails();
        System.out.println("--- CLEARANCES (" + clearanceCount + ") ---");
        for (int i = 0; i < clearanceCount; i++) CLEARANCES[i].printDetails();
    }

    private static void viewDeclarationHistory() {
        String tin = promptString("Enter Taxpayer TIN");
        for (int i = 0; i < declarationCount; i++) {
            if (DECLARATIONS[i].getObligation().getTaxpayer().getTin().equals(tin)) {
                DECLARATIONS[i].printDetails();
            }
        }
    }

    private static void viewAssessmentHistory() {
        String tin = promptString("Enter Taxpayer TIN");
        for (int i = 0; i < assessmentCount; i++) {
            if (ASSESSMENTS[i].getDeclaration().getObligation().getTaxpayer().getTin().equals(tin)) {
                ASSESSMENTS[i].printDetails();
            }
        }
    }

    private static void searchByIdOrTin() {
        String query = promptString("Enter ID or TIN");
        RegisteredTaxpayer tp = findTaxpayerByTin(query);
        if (tp != null) { tp.printDetails(); return; }
        for (int i = 0; i < individualCount; i++) if (INDIVIDUALS[i].getId().equalsIgnoreCase(query)) { INDIVIDUALS[i].printDetails(); return; }
        for (int i = 0; i < corporateCount; i++) if (CORPORATES[i].getId().equalsIgnoreCase(query)) { CORPORATES[i].printDetails(); return; }
        for (int i = 0; i < officerCount; i++) if (OFFICERS[i].getId().equalsIgnoreCase(query)) { OFFICERS[i].printDetails(); return; }
        System.out.println("No matching record found.");
    }

    private static void updateEligibleRecord() {
        String tin = promptString("Enter Taxpayer TIN to update email/status");
        RegisteredTaxpayer tp = findTaxpayerByTin(tin);
        if (tp == null) { System.out.println("Taxpayer not found."); return; }
        tp.setEmail(promptString("New Email"));
        tp.setTaxpayerStatus(promptString("New Status [ACTIVE/INACTIVE/SUSPENDED]").toUpperCase());
        try {
            tp.validate();
            System.out.println("Updated: " + tp.getSummary());
        } catch (ValidationException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
    }

    private static void viewTaxpayerStatement() {
        String tin = promptString("Enter Taxpayer TIN");
        RegisteredTaxpayer tp = findTaxpayerByTin(tin);
        if (tp == null) { System.out.println("Taxpayer not found."); return; }
        tp.printDetails();
        for (int i = 0; i < obligationCount; i++) {
            if (OBLIGATIONS[i].getTaxpayer().getTin().equals(tin)) OBLIGATIONS[i].printDetails();
        }
        for (int i = 0; i < paymentCount; i++) {
            if (PAYMENTS[i].getAssessment().getDeclaration().getObligation().getTaxpayer().getTin().equals(tin)) {
                PAYMENTS[i].printDetails();
            }
        }
    }

    private static void viewOutstandingBalances() {
        for (int i = 0; i < assessmentCount; i++) {
            TaxAssessment a = ASSESSMENTS[i];
            if ("CONFIRMED".equalsIgnoreCase(a.getStatus())) {
                BigDecimal bal = a.getTotalAmount().subtract(sumPaymentsForAssessment(a.getId()));
                System.out.println("Assessment " + a.getId() + " | Total: " + a.getTotalAmount() + " | Balance: " + bal);
            }
        }
    }

    private static void viewTaxReports() {
        BigDecimal totalCollected = BigDecimal.ZERO;
        for (int i = 0; i < paymentCount; i++) totalCollected = totalCollected.add(PAYMENTS[i].getAmount());
        BigDecimal totalPenalties = BigDecimal.ZERO;
        for (int i = 0; i < penaltyCount; i++) totalPenalties = totalPenalties.add(PENALTIES[i].getPenaltyAmount());
        System.out.println("Total Taxpayers: " + (individualCount + corporateCount)
                + " | Total Payments Collected: " + totalCollected
                + " | Total Penalties: " + totalPenalties);
    }

    private static void demonstratePolymorphism() {
        TaxParty[] parties = new TaxParty[individualCount + corporateCount + officerCount];
        int pIdx = 0;
        for (int i = 0; i < individualCount; i++) parties[pIdx++] = INDIVIDUALS[i];
        for (int i = 0; i < corporateCount; i++) parties[pIdx++] = CORPORATES[i];
        for (int i = 0; i < officerCount; i++) parties[pIdx++] = OFFICERS[i];

        System.out.println("=== POLYMORPHISM: TaxParty[] ===");
        for (TaxParty p : parties) {
            System.out.println(p.getDisplayName() + " -> " + p.getSummary());
        }

        Identifiable[] items = new Identifiable[pIdx + taxTypeCount];
        int idIdx = 0;
        for (int i = 0; i < pIdx; i++) items[idIdx++] = parties[i];
        for (int i = 0; i < taxTypeCount; i++) items[idIdx++] = TAX_TYPES[i];

        System.out.println("=== POLYMORPHISM: Identifiable[] ===");
        for (Identifiable item : items) {
            System.out.println("ID=" + item.getId() + " | Active=" + item.isActive() + " | Name=" + item.getDisplayName());
        }
    }
}