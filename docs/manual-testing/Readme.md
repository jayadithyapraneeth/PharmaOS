# PharmaOS — Manual Testing and Verification Evidence

## Overview

This directory contains screenshot-based evidence collected during sequential manual testing of the PharmaOS application.

Testing was organised into **12 stages**, covering the complete application journey across Manufacturer, Brand, Stockist, and Administrator roles.

The testing includes registration and account verification, product and batch management, raw material procurement, generic medicine discovery, multi-seller ordering, independent seller-package fulfilment, and return management.

A total of **184 screenshots** have been collected as supporting evidence.

## Testing Environment

| Item | Description |
|---|---|
| Application | PharmaOS Android Application |
| Frontend | Kotlin and Jetpack Compose |
| Backend | Java and Spring Boot |
| Database | PostgreSQL |
| Testing method | Sequential manual testing |
| Evidence | 127 screenshots across 12 stages |
| Environment | Specify the actual environment used for the recorded tests |

The testing environment must be identified accurately. Local development testing evidence must not be presented as production database testing evidence.

---

## Stage 01 — Production Environment Connectivity and Administrator Verification

**Test Case:** TC-PROD-00

**Objective:** Confirm connectivity to the Railway production backend and verify the initial Administrator dashboard state.

**Evidence folder:** `01-production-environment-connectivity/`

## Stage 02 — Manufacturer Registration, Verification and Account Activation

**Test Cases:**
- TC-MFG-01 — Manufacturer Organization Registration
- TC-MFG-02 — Pending Verification and Feature Gating Inspection
- TC-MFG-03 — Administrator Approval of Manufacturer Account

**Objective:** Verify Manufacturer organization registration, pending-verification restrictions, and Administrator approval of the registered Manufacturer account.

**Evidence folder:** `02-manufacturer-registration-and-activation/`

## Stage 03 — Manufacturer Raw Material and Inventory Management

**Test Case:** TC-MFG-04

**Objective:** Verify Manufacturer account activation following session refresh and the creation of raw material product and batch inventory records.

**Evidence folder:** `03-manufacturer-raw-material-inventory-management/`

## Stage 04 — Brand-A Registration and Manufacturer Offer Exploration

**Test Cases:**
- TC-BRD-01 — Brand Organization Registration
- TC-BRD-02 — Administrator Approval of Brand Account
- TC-BRD-03 — Product Exploration & Chemical Specification Search (Optional Parameters)

**Objective:** Verify Brand-A registration and approval, followed by exploration of manufacturer raw material offers using chemical specifications and optional search parameters.

**Evidence folder:** `04-brand-a-registration-and-offer-exploration/`

## Stage 05 — Brand-A Product and Batch Management

**Test Case:** TC-BRD-05

**Objective:** Verify registration of a finished branded pharmaceutical product and batch ingestion linked to an external or unregistered manufacturer.

**Evidence folder:** `05-brand-a-product-and-batch-management/`

## Stage 06 — Brand-A Raw Material Procurement and Financial Validation

**Test Case:** TC-BRD-04

**Objective:** Verify Brand-A procurement of raw material, including backend financial calculations involving 18% GST and logistics charges, and stock reservation.

**Evidence folder:** `06-brand-a-raw-material-procurement/`

## Stage 07 — Stockist Registration, Approval and Generic Medicine Discovery

**Test Cases:**
- TC-STK-01 — Stockist Organization Registration
- TC-STK-02 — Administrator Approval of Stockist Account
- TC-STK-03 — Generic Medicine Discovery (3-Step Wizard Hierarchy)
- TC-STK-04 — Brand Offer Comparison

**Objective:** Verify Stockist registration and approval, structured generic medicine exploration through the Salt → Form → Strength hierarchy, and comparison of branded offers with registered Brand organization names.

**Evidence folder:** `07-stockist-registration-and-medicine-discovery/`

## Stage 08 — Stockist Order Placement, Financial Validation and Order History

**Test Cases:**
- TC-ORD-01 — Stockist Grouped Checkout and Financial Validation-Single Seller involved
- TC-ORD-02 — Buyer Order History and Stock Reservation Inspection

**Objective:** Verify Stockist ordering of a branded product, without GST and logistics calculations, and inspection of the resulting order package, buyer information, and stock reservations.

**Evidence folder:** `08-stockist-order-placement-and-history/`

## Stage 09 — Brand-B Registration and Product Listing

**Test scope:** Brand-B organization registration and product listing.

**Objective:** Verify the onboarding of a second Brand organization and registration of its product catalogue, preparing the application for multi-seller ordering.

**Evidence folder:** `09-brand-b-registration-and-product-listing/`

## Stage 10 — Stockist Multi-Seller Order Placement and History Verification

**Test scope:** Multi-seller checkout and buyer-side order history.

**Objective:** Verify Stockist checkout involving products from multiple Brand sellers and inspect the resulting seller-specific order packages and order details.

A single checkout can contain separate seller packages. Each package is associated with its respective seller and can progress independently through the order lifecycle.

**Evidence folder:** `10-stockist-multi-seller-order-placement-and-history/`

## Stage 11 — Seller-Specific Order Fulfilment and Status Management

**Test scope:** Seller-side fulfilment of multi-seller order packages.

**Objective:** Verify that each seller can independently process its own order package through the fulfilment stages, including confirmation, dispatch, and delivery.

The status of one seller's package must not be assumed to represent the status of another seller's package belonging to the same checkout.

**Evidence folder:** `11-brand-seller-order-fulfilment/`

## Stage 12 — Stockist Return Request and Multi-Seller Return Management

**Test Cases:**
- TC-RET-01 — Stockist Return Submission for a Delivered Order Package
- TC-RET-02 — Buyer Return History Retrieval
- TC-RET-03 — Seller Incoming Return Request Inspection and Status Approval

**Objective:** Verify return submission against an eligible delivered seller-specific order package, buyer return-history retrieval, and seller-side inspection and processing of incoming return requests.

The return process is evaluated at the seller-package level. A return associated with one seller's package must not automatically change the status of another seller's package.

The screenshots also document the observed distinction between order fulfilment status and return processing status. For example, one seller package may remain DISPATCHED while another package is DELIVERED and its return reaches COMPLETED.

**Evidence folder:** `12-stockist-return-request-management/`

---

## Multi-Seller Order and Return Behaviour

The multi-seller testing scenario demonstrates that a single checkout can produce multiple seller-specific order packages.

Each package maintains its own seller association and fulfilment status. Return requests are also associated with the corresponding seller package.

Order status and return status represent separate aspects of the workflow. For example, a delivered package can have a completed return without requiring unrelated seller packages to be marked delivered or returned.

This separation is important for accurately representing multi-seller transactions.

---

## Screenshot Evidence

Each stage has a dedicated folder containing screenshots of the relevant application screens, operations, and observed results.

The screenshots are organised in the order of the testing sequence wherever possible.

**Total evidence collected:** 184 screenshots  
**Testing stages:** 12

## Interpretation of Results

The objectives describe the behaviour intended to be tested. Actual outcomes should be interpreted from the recorded evidence and the corresponding manual testing observations.

- The presence of a screenshot alone does not establish that a test passed. Any failed, partially completed, or unverified behaviour should be identified accurately in the project report. 

- To ensure project robustness and data consistency, the database records were examined and validated against the operations performed throughout the manual testing workflows documented above.

