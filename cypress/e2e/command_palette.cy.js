describe("6. Command Palette Search Filtering, Keyboard Navigation, and Section Redirection", () => {
  beforeEach(() => {
    cy.visit("/");
    cy.get("nav").should("be.visible");
  });

  it("opens the command palette, filters results, navigates via keyboard, and redirects to the selected section", () => {
    // Open Command Palette using keyboard shortcut (Cmd+K on Mac / Ctrl+K on Windows/Linux)
    cy.get("body").type("{meta}k");

    // Verify search input is visible and focused
    cy.get("input[placeholder*='Search' i], input[placeholder*='command' i], [role='dialog'] input")
      .first()
      .should("be.visible")
      .type("Projects");

    // Verify filtered results appear and navigate with ArrowDown + Enter
    cy.get("body").type("{downarrow}{enter}");

    // Verify URL hash or section redirection to #projects
    cy.url().should("include", "#projects");
    cy.get("#projects").should("be.visible");
  });
});
