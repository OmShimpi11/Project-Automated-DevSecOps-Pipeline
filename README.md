# Automated DevSecOps Pipeline with Vulnerability Scanning & Compliance

An end-to-end **DevSecOps** workflow on **AWS** that embeds automated security checks directly into a **Jenkins** CI/CD pipeline before container images reach **Amazon ECR**, paired with **Terraform** Infrastructure as Code (IaC) and continuous visibility via **AWS CloudTrail** and **AWS Security Hub**.

---

## Architecture & Workflow

```text
Developer Push (Git)
       │
       ▼
┌──────────────────────────────┐
│        Jenkins Pipeline      │
│  1. Checkout & Build         │
│  2. SonarQube (SAST & Gate)  │───► Fail on Quality Gate / Critical Issues
│  3. Docker Image Build       │
│  4. Trivy Scan (Image / FS)  │───► Fail on CRITICAL CVEs
│  5. Push to Amazon ECR       │
│  6. Deploy to Target / EC2   │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│       AWS Infrastructure     │
│  • Provisioned via Terraform │
│  • Least-Privilege IAM Roles │
│  • Scoped Security Groups    │
│  • CloudTrail Audit Logs     │
│  • Security Hub Posture      │
└──────────────────────────────┘
```

---

## Tech Stack

| Layer | Tools / Services | Purpose |
| :--- | :--- | :--- |
| **CI/CD Orchestration** | Jenkins | Automates build, scan, push, and deployment stages |
| **Code Quality & SAST** | SonarQube | Static code analysis, bug/vulnerability detection, and quality gates |
| **Containerization** | Docker | Packages application into reproducible container images |
| **Vulnerability Scanning** | Trivy | Scans container images, OS packages, and dependencies for CVEs |
| **Cloud & Registry** | AWS EC2, Amazon ECR | Compute hosting and private container image registry |
| **IaC & Governance** | Terraform, IAM, CloudTrail, Security Hub | Reproducible provisioning, least-privilege access, audit trails, and security posture |

---

## Key Security Controls

1. **Shift-Left Static Analysis (SonarQube):** Scans application source code on every pipeline run and enforces a Quality Gate so insecure code or severe technical debt does not advance.
2. **Container Image Scanning (Trivy):** Evaluates built Docker images for known CVEs and blocks deployments when `CRITICAL` vulnerabilities are detected.
3. **Infrastructure as Code with Least Privilege (Terraform & IAM):** Defines infrastructure declaratively with scoped IAM roles/policies and tightly restricted security group rules rather than manual console changes.
4. **Auditability & Posture Monitoring (CloudTrail & Security Hub):** Captures AWS API activity in CloudTrail for traceability and centralizes security findings in Security Hub.

---

## Repository Structure

```text
.
├── Jenkinsfile              # CI/CD pipeline definition (build, SAST, Trivy, ECR push, deploy)
├── Dockerfile               # Container build definition
├── sonar-project.properties # SonarQube scanner configuration
├── terraform/               # IaC for EC2, ECR, IAM, networking, and logging
│   ├── main.tf
│   ├── variables.tf
│   ├── outputs.tf
│   └── iam.tf
├── app/                     # Application source code
└── README.md
```

---

## Prerequisites

* AWS account with programmatic/CLI credentials configured
* Terraform (`>= 1.5`)
* Docker and Trivy installed on the build/agent environment
* Jenkins instance with SonarQube Scanner and AWS plugins configured
* Running SonarQube server with a project authentication token

---

## Setup & Deployment

### 1. Provision AWS Infrastructure with Terraform

```bash
cd terraform
terraform init
terraform plan -out=tfplan
terraform apply tfplan
```

### 2. Configure Jenkins Credentials & Tooling

Add the following credentials and global tool configurations in Jenkins:
* **SonarQube Server URL & Token** (for static analysis and quality gate checks)
* **AWS Credentials / IAM Instance Profile** (scoped for ECR push and target deployment)
* **Trivy CLI** available on the Jenkins agent `PATH`

### 3. Run the Pipeline

Create a Jenkins Pipeline job pointing to the repository's `Jenkinsfile` and trigger a build. The pipeline will:
1. Run static code analysis in SonarQube and verify the Quality Gate.
2. Build the Docker image and scan it with Trivy.
3. Halt automatically if a `CRITICAL` vulnerability or Quality Gate failure occurs.
4. Tag and push verified images to Amazon ECR on success.

---

## Cleanup

To avoid ongoing AWS charges, tear down provisioned resources when finished:

```bash
cd terraform
terraform destroy
```

---

## Future Improvements

* Sign container images with **Cosign** and verify signatures prior to deployment.
* Add **Terraform IaC scanning** (Trivy config / Checkov) in pre-commit or CI stages.
* Automate **Security Hub** alert notifications via Amazon SNS and EventBridge.
