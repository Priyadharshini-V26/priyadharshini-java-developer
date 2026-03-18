document.addEventListener("DOMContentLoaded", () => {
    const API_BASE = "http://localhost:5500";

    const pageTitle = document.getElementById("pageTitle");
    const navItems = document.querySelectorAll(".nav-item");
    const tabContents = document.querySelectorAll(".tab-content");
    const toast = document.getElementById("toast");

    const createWorkflowBtn = document.getElementById("createWorkflowBtn");
    const createRuleBtn = document.getElementById("createRuleBtn");
    const runExecutionBtn = document.getElementById("runExecutionBtn");

    navItems.forEach((item) => {
        item.addEventListener("click", () => {
            navItems.forEach((btn) => btn.classList.remove("active"));
            item.classList.add("active");

            const tab = item.dataset.tab;
            tabContents.forEach((content) => content.classList.add("hidden"));

            if (tab === "workflows") {
                pageTitle.textContent = "Workflows";
                document.getElementById("workflowsTab").classList.remove("hidden");
            } else if (tab === "rules") {
                pageTitle.textContent = "Rules";
                document.getElementById("rulesTab").classList.remove("hidden");
            } else if (tab === "steps") {
                pageTitle.textContent = "Steps";
                document.getElementById("stepsTab").classList.remove("hidden");
            } else if (tab === "execution") {
                pageTitle.textContent = "Run Execution";
                document.getElementById("executionTab").classList.remove("hidden");
            }
        });
    });

    function showToast(message, isError = false) {
        toast.textContent = message;
        toast.className = "toast";
        toast.classList.add(isError ? "toast-error" : "toast-success");
        toast.classList.remove("hidden");

        setTimeout(() => {
            toast.classList.add("hidden");
        }, 3000);
    }

    async function createWorkflow() {
        const workflowName = document.getElementById("workflowName").value.trim();
        const workflowMessage = document.getElementById("workflowMessage");
        workflowMessage.textContent = "";

        if (!workflowName) {
            showToast("Please enter workflow name", true);
            return;
        }

        try {
            const response = await fetch(`${API_BASE}/workflow/create`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    name: workflowName,
                    version: 1,
                    isActive: true,
                    inputSchema: "{\"amount\":\"number\"}"
                })
            });

            if (!response.ok) {
                throw new Error("Failed to create workflow");
            }

            const data = await response.json();
            workflowMessage.textContent = `Workflow created successfully: ${data.name}`;
            document.getElementById("workflowName").value = "";
            showToast("Workflow created successfully");
        } catch (error) {
            workflowMessage.textContent = error.message;
            showToast(error.message, true);
        }
    }

    function createRule() {
        const condition = document.getElementById("ruleCondition").value.trim();
        const nextStepName = document.getElementById("ruleNextStep").value;
        const ruleMessage = document.getElementById("ruleMessage");

        if (!condition) {
            showToast("Please enter condition", true);
            return;
        }

        ruleMessage.textContent =
            `Rule noted: ${condition} → ${nextStepName}. Backend rule creation UI can be added next.`;

        showToast("Rule captured");
    }

    async function runExecution() {
        const amount = document.getElementById("amount").value.trim();
        const executionError = document.getElementById("executionError");
        const resultCard = document.getElementById("resultCard");

        executionError.textContent = "";
        resultCard.classList.add("hidden");

        if (!amount) {
            showToast("Please enter amount", true);
            return;
        }

        try {
            const response = await fetch(`${API_BASE}/execute`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    amount: Number(amount)
                })
            });

            if (!response.ok) {
                throw new Error("Execution request failed");
            }

            const data = await response.json();

            document.getElementById("resultWorkflowName").textContent = data.workflowName || "Workflow Result";
            document.getElementById("resultStatus").textContent = data.status || "-";
            document.getElementById("resultTimestamp").textContent = data.timestamp || "-";

            const resultSteps = document.getElementById("resultSteps");
            const resultLogs = document.getElementById("resultLogs");
            resultSteps.innerHTML = "";
            resultLogs.innerHTML = "";

            (data.steps || []).forEach((step) => {
                const li = document.createElement("li");
                li.textContent = step;
                resultSteps.appendChild(li);
            });

            (data.logs || []).forEach((log) => {
                const li = document.createElement("li");
                li.textContent = log;
                resultLogs.appendChild(li);
            });

            resultCard.classList.remove("hidden");
            showToast("Workflow executed successfully");
        } catch (error) {
            executionError.textContent = error.message;
            showToast(error.message, true);
        }
    }

    createWorkflowBtn.addEventListener("click", createWorkflow);
    createRuleBtn.addEventListener("click", createRule);
    runExecutionBtn.addEventListener("click", runExecution);

    console.log("FlowForge UI loaded successfully");
});