# Product listing tests

This project has five Cucumber tests for the Demo Web Shop:

- TC-037: Product details page navigation
- TC-038: Product name and price consistency
- TC-041: Identical prices
- TC-042: Discounted products
- TC-043: Product list consistency

The feature files are in `src/test/resources/features/productListing`. Run them with `src/test/java/runners/CucumberRunner.java`.

Shared Selenium code is in `src/test/java/pageObjects/ProductListingPage.java`. Browser setup and common steps are in `ProductHooks.java` and `CommonProductSteps.java` under `src/test/java/stepDefinitions`.
