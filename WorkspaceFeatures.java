public class WorkspaceOveragesVisibility {
    static class WorkspaceFeatures {
        private boolean excludeOverages;

        public WorkspaceFeatures(boolean excludeOverages) {
            this.excludeOverages = excludeOverages;
        }

        public boolean isExcludeOverages() {
            return excludeOverages;
        }

        public void setExcludeOverages(boolean excludeOverages) {
            this.excludeOverages = excludeOverages;
        }
    }

    static class Workspace {
        private String plan;
        private WorkspaceFeatures features;

        public Workspace(String plan, WorkspaceFeatures features) {
            this.plan = plan;
            this.features = features;
        }

        public String getPlan() {
            return plan;
        }

        public WorkspaceFeatures getFeatures() {
            return features;
        }
    }

    static class BillingUiService {
        public boolean shouldShowOveragesSection(Workspace workspace) {
            if (workspace == null) {
                return false;
            }

            WorkspaceFeatures features = workspace.getFeatures();

            if (features != null && features.isExcludeOverages()) {
                return false;
            }

            return isOveragesSupportedPlan(workspace.getPlan());
        }

        private boolean isOveragesSupportedPlan(String plan) {
            if (plan == null) {
                return false;
            }

            return "PRO".equalsIgnoreCase(plan)
                    || "TEAM".equalsIgnoreCase(plan)
                    || "ENTERPRISE".equalsIgnoreCase(plan);
        }
    }

    static class OveragesSection {
        public void render() {
            System.out.println("Rendering Overages section");
        }
    }

    static class BillingPage {
        private final BillingUiService billingUiService;
        private final OveragesSection overagesSection;

        public BillingPage() {
            this.billingUiService = new BillingUiService();
            this.overagesSection = new OveragesSection();
        }

        public void render(Workspace workspace) {
            System.out.println("Rendering Billing page");

            if (billingUiService.shouldShowOveragesSection(workspace)) {
                overagesSection.render();
            } else {
                System.out.println("Overages section hidden");
            }

            renderOtherBillingDetails();
        }

        private void renderOtherBillingDetails() {
            System.out.println("Rendering other billing details");
        }
    }
    public static void main(String[] args) {
        WorkspaceFeatures features = new WorkspaceFeatures(true);
        Workspace workspace = new Workspace("pro", features);

        BillingPage billingPage = new BillingPage();
        billingPage.render(workspace);

        WorkspaceFeatures normalFeatures = new WorkspaceFeatures(false);
        Workspace normalWorkspace = new Workspace("pro", normalFeatures);

        billingPage.render(normalWorkspace);
    }
}