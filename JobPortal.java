class JobPortal {

    static String[] searchJobsByCompany(String companyName) {

        String[] jobs = null;

        if (companyName.equals("Google")) {
            jobs = new String[]{
                "Software Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Cloud Architect", "DevOps Engineer", "Android Developer", "Web Developer",
                "QA Engineer", "Security Analyst", "Product Manager", "Program Manager",
                "UX Designer", "UI Designer", "Technical Writer", "SRE",
                "Network Engineer", "Database Administrator", "IT Support", "Research Engineer"
            };
        }

        else if (companyName.equals("Microsoft")) {
            jobs = new String[]{
                "Software Developer", "Azure Engineer", "Cloud Consultant", "Full Stack Developer",
                "Backend Developer", "Frontend Developer", "DevOps Engineer", "Data Engineer",
                "Power BI Developer", "Dynamics Consultant", "QA Engineer", "Test Lead",
                "Product Owner", "TPM", "Security Engineer", "System Engineer",
                "Support Engineer", "AI Engineer", "Research Scientist", "IT Admin"
            };
        }

        else if (companyName.equals("Amazon")) {
            jobs = new String[]{
                "SDE I", "SDE II", "SDE III", "DevOps Engineer", "Cloud Support Engineer",
                "Solutions Architect", "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Product Manager", "Program Manager",
                "Operations Manager", "HR Partner", "Recruiter", "Finance Analyst",
                "Supply Chain Manager", "Security Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("Meta")) {
            jobs = new String[]{
                "Software Engineer", "AR Engineer", "VR Developer", "Data Scientist",
                "Product Designer", "UX Researcher", "ML Engineer", "AI Scientist",
                "Backend Engineer", "Frontend Engineer", "DevOps Engineer", "Infra Engineer",
                "Security Engineer", "QA Engineer", "Program Manager", "Product Manager",
                "Ads Specialist", "Content Analyst", "Growth Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("Apple")) {
            jobs = new String[]{
                "iOS Developer", "macOS Engineer", "Hardware Engineer", "Firmware Engineer",
                "Chip Design Engineer", "QA Engineer", "Automation Engineer", "UI Engineer",
                "UX Designer", "Product Manager", "Program Manager", "DevOps Engineer",
                "Cloud Engineer", "Security Engineer", "ML Engineer", "AI Researcher",
                "Audio Engineer", "Camera Engineer", "Validation Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Netflix")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "Streaming Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "UX Designer", "UI Designer", "Content Analyst",
                "Media Engineer", "Security Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Tesla")) {
            jobs = new String[]{
                "Autopilot Engineer", "Embedded Engineer", "Firmware Developer", "Software Engineer",
                "Battery Engineer", "Mechanical Engineer", "Electrical Engineer", "Robotics Engineer",
                "AI Engineer", "ML Engineer", "Simulation Engineer", "QA Engineer",
                "Manufacturing Engineer", "Production Manager", "Supply Chain Analyst",
                "DevOps Engineer", "Cloud Engineer", "Security Engineer", "Test Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("IBM")) {
            jobs = new String[]{
                "Software Engineer", "Mainframe Developer", "Cloud Architect", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "AI Engineer", "ML Engineer",
                "Blockchain Developer", "Cyber Security Analyst", "QA Engineer", "Automation Tester",
                "Product Manager", "Project Manager", "Consultant", "Business Analyst",
                "System Engineer", "Network Engineer", "Support Engineer", "IT Admin"
            };
        }

        else if (companyName.equals("Oracle")) {
            jobs = new String[]{
                "Java Developer", "Database Administrator", "PLSQL Developer", "Cloud Engineer",
                "OCI Architect", "DevOps Engineer", "Backend Developer", "Frontend Developer",
                "QA Engineer", "Automation Tester", "Security Engineer", "Data Engineer",
                "Product Manager", "Program Manager", "ERP Consultant", "Finance Consultant",
                "HRMS Consultant", "Support Engineer", "System Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("Infosys")) {
            jobs = new String[]{
                "System Engineer", "Java Developer", "Python Developer", "Full Stack Developer",
                "Data Analyst", "Data Scientist", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst", "Product Consultant",
                "SAP Consultant", "Oracle Consultant", "Testing Lead", "Project Manager",
                "Scrum Master", "Support Engineer", "Infra Engineer", "Cyber Security Analyst"
            };
        }

        else if (companyName.equals("TCS")) {
            jobs = new String[]{
                "Assistant System Engineer", "Java Developer", "DotNet Developer", "Python Developer",
                "Full Stack Developer", "Data Engineer", "Data Scientist", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Manual Tester", "Automation Tester",
                "Business Analyst", "SAP Consultant", "Oracle Consultant", "Salesforce Developer",
                "Project Manager", "Scrum Master", "Support Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("Wipro")) {
            jobs = new String[]{
                "Project Engineer", "Java Developer", "Python Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Analyst", "Data Scientist", "AI Engineer",
                "ML Engineer", "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Oracle Consultant", "Salesforce Developer", "Cyber Security Analyst",
                "Network Engineer", "System Engineer", "Support Engineer", "Project Manager"
            };
        }

        else if (companyName.equals("Accenture")) {
            jobs = new String[]{
                "Application Developer", "Java Developer", "Python Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Analyst", "Data Scientist", "AI Engineer",
                "ML Engineer", "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Oracle Consultant", "Workday Consultant", "Salesforce Developer",
                "Project Manager", "Scrum Master", "Support Engineer", "Security Analyst"
            };
        }

        else if (companyName.equals("Cognizant")) {
            jobs = new String[]{
                "Programmer Analyst", "Java Developer", "Python Developer", "DotNet Developer",
                "Full Stack Developer", "Data Analyst", "Data Scientist", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Oracle Consultant", "Salesforce Developer", "ETL Developer",
                "Project Manager", "Scrum Master", "Support Engineer", "System Engineer"
            };
        }

        else if (companyName.equals("Capgemini")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Analyst", "Data Scientist", "AI Engineer",
                "ML Engineer", "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Oracle Consultant", "Salesforce Developer", "Testing Lead",
                "Project Manager", "Scrum Master", "Support Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("HCL")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Automation Tester", "Manual Tester",
                "Cloud Engineer", "DevOps Engineer", "Data Analyst", "Business Analyst",
                "Application Support", "Infrastructure Engineer", "Security Analyst",
                "UI Developer", "Backend Developer", "QA Engineer", "Technical Lead",
                "Project Coordinator", "Release Engineer", "Support Analyst",
                "Consultant", "Service Manager"
            };
        }

        else if (companyName.equals("Tech Mahindra")) {
            jobs = new String[]{
                "Associate Software Engineer", "Java Developer", "Automation Tester",
                "Manual Tester", "Cloud Engineer", "DevOps Engineer", "Data Analyst",
                "Business Analyst", "Application Support", "Network Engineer",
                "Security Analyst", "UI Developer", "Backend Developer", "QA Engineer",
                "Technical Lead", "Project Manager", "Release Engineer",
                "Support Analyst", "Consultant", "Scrum Master"
            };
        }

        else if (companyName.equals("Flipkart")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer", "Mobile App Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "DevOps Engineer", "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Product Manager", "Program Manager", "UX Designer", "UI Designer",
                "Supply Chain Analyst", "Security Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Paytm")) {
            jobs = new String[]{
                "Backend Developer", "Frontend Developer", "Full Stack Developer", "Android Developer",
                "iOS Developer", "Data Engineer", "Data Scientist", "ML Engineer",
                "AI Engineer", "DevOps Engineer", "Cloud Engineer", "QA Engineer",
                "Automation Tester", "Product Manager", "Program Manager", "UX Designer",
                "UI Designer", "Security Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Zomato")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer", "Mobile App Developer",
                "Data Analyst", "Data Scientist", "ML Engineer", "AI Engineer",
                "DevOps Engineer", "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Product Manager", "Program Manager", "UX Designer", "UI Designer",
                "Operations Analyst", "Supply Chain Analyst", "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Swiggy")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer", "Mobile App Developer",
                "Data Analyst", "Data Scientist", "ML Engineer", "AI Engineer",
                "DevOps Engineer", "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Product Manager", "Program Manager", "UX Designer", "UI Designer",
                "Operations Manager", "Logistics Analyst", "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Uber")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer", "Mobile App Developer",
                "Android Developer", "iOS Developer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Product Manager", "Program Manager",
                "UX Designer", "UI Designer", "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("OYO")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "DevOps Engineer", "Cloud Engineer", "Data Analyst", "Data Engineer",
                "Product Manager", "Business Analyst", "QA Engineer", "Automation Tester",
                "Security Engineer", "Support Engineer", "Technical Lead",
                "Release Engineer", "System Analyst", "UX Designer",
                "UI Developer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Reliance Jio")) {
            jobs = new String[]{
                "Software Engineer", "Network Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Analyst", "Security Engineer", "System Engineer",
                "Backend Developer", "Frontend Developer", "Full Stack Developer", "QA Engineer",
                "Automation Tester", "Product Manager", "Business Analyst",
                "Support Engineer", "Technical Lead", "Release Engineer",
                "Infrastructure Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("Airtel")) {
            jobs = new String[]{
                "Software Engineer", "Network Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Engineer", "Security Engineer", "System Engineer",
                "Backend Developer", "Frontend Developer", "QA Engineer", "Automation Tester",
                "Product Manager", "Business Analyst", "Support Engineer",
                "Technical Lead", "Release Engineer", "Infrastructure Engineer",
                "Operations Analyst", "Service Manager"
            };
        }

        else if (companyName.equals("Vodafone")) {
            jobs = new String[]{
                "Software Engineer", "Network Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Security Engineer", "System Engineer", "Backend Developer",
                "Frontend Developer", "QA Engineer", "Automation Tester", "Product Manager",
                "Business Analyst", "Support Engineer", "Technical Lead",
                "Release Engineer", "Infrastructure Engineer",
                "Operations Engineer", "Service Analyst", "Project Coordinator"
            };
        }

        else if (companyName.equals("Bosch")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Automation Engineer", "Test Engineer",
                "System Engineer", "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "DevOps Engineer", "Cloud Engineer", "Data Analyst", "Data Engineer",
                "Product Manager", "QA Engineer", "Security Engineer",
                "Support Engineer", "Technical Lead", "Release Engineer",
                "R&D Engineer", "Validation Engineer"
            };
        }

        else if (companyName.equals("Siemens")) {
            jobs = new String[]{
                "Industrial Engineer", "Automation Engineer", "PLC Engineer", "Embedded Engineer",
                "Firmware Engineer", "Software Engineer", "Backend Engineer", "Frontend Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Project Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("Siemens Healthineers")) {
            jobs = new String[]{
                "Software Engineer", "System Engineer", "Automation Engineer", "Test Engineer",
                "Cloud Engineer", "DevOps Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Engineer", "Data Analyst", "Product Manager",
                "QA Engineer", "Security Engineer", "Support Engineer",
                "Technical Lead", "Release Engineer", "R&D Engineer",
                "Validation Engineer", "Infrastructure Engineer"
            };
        }

        else if (companyName.equals("Philips")) {
            jobs = new String[]{
                "Software Engineer", "System Engineer", "Automation Engineer", "Test Engineer",
                "Cloud Engineer", "DevOps Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Engineer", "Data Analyst", "Product Manager",
                "QA Engineer", "Security Engineer", "Support Engineer",
                "Technical Lead", "Release Engineer", "R&D Engineer",
                "UX Designer", "UI Developer"
            };
        }

        else if (companyName.equals("Ericsson")) {
            jobs = new String[]{
                "Software Engineer", "Network Engineer", "System Engineer", "Cloud Engineer",
                "DevOps Engineer", "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "Data Engineer", "Data Analyst", "Product Manager", "QA Engineer",
                "Automation Tester", "Security Engineer", "Support Engineer",
                "Technical Lead", "Release Engineer", "Infrastructure Engineer",
                "Operations Engineer", "Service Analyst"
            };
        }

        else if (companyName.equals("Nokia")) {
            jobs = new String[]{
                "Software Engineer", "Network Engineer", "System Engineer", "Cloud Engineer",
                "DevOps Engineer", "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "Data Engineer", "Data Analyst", "Product Manager", "QA Engineer",
                "Automation Tester", "Security Engineer", "Support Engineer",
                "Technical Lead", "Release Engineer", "Infrastructure Engineer",
                "Operations Engineer", "Service Manager"
            };
        }

        else if (companyName.equals("Adobe")) {
            jobs = new String[]{
                "Software Engineer", "UI Engineer", "UX Designer", "UX Researcher",
                "Frontend Developer", "Backend Developer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "Security Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Salesforce")) {
            jobs = new String[]{
                "Salesforce Developer", "Salesforce Admin", "Apex Developer",
                "Lightning Developer", "Backend Engineer", "Frontend Engineer",
                "Full Stack Developer", "Integration Specialist", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "QA Engineer",
                "Automation Tester", "Product Manager", "Program Manager",
                "Business Analyst", "CRM Consultant", "Security Engineer",
                "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Intel")) {
            jobs = new String[]{
                "VLSI Engineer", "Chip Design Engineer", "Verification Engineer",
                "Physical Design Engineer", "Embedded Engineer", "Firmware Developer",
                "Software Engineer", "Compiler Engineer", "Performance Engineer",
                "QA Engineer", "Validation Engineer", "Test Engineer",
                "Manufacturing Engineer", "Process Engineer", "Data Analyst",
                "Data Scientist", "AI Engineer", "ML Engineer",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("NVIDIA")) {
            jobs = new String[]{
                "GPU Architect", "CUDA Engineer", "Graphics Engineer", "Driver Developer",
                "AI Engineer", "ML Engineer", "Deep Learning Engineer", "Software Engineer",
                "Systems Engineer", "Performance Engineer", "Compiler Engineer", "Embedded Engineer",
                "QA Engineer", "Validation Engineer", "Test Engineer",
                "Cloud Engineer", "DevOps Engineer", "Data Scientist",
                "Research Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Qualcomm")) {
            jobs = new String[]{
                "SoC Engineer", "Modem Engineer", "DSP Engineer", "Embedded Engineer",
                "Firmware Engineer", "Driver Developer", "Software Engineer", "Android Engineer",
                "Linux Engineer", "QA Engineer", "Validation Engineer", "Test Engineer",
                "Performance Engineer", "Power Optimization Engineer",
                "AI Engineer", "ML Engineer", "Data Engineer",
                "Security Engineer", "System Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Cisco")) {
            jobs = new String[]{
                "Network Engineer", "Network Architect", "Software Engineer",
                "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Security Engineer",
                "Cyber Security Analyst", "QA Engineer", "Automation Tester",
                "Test Engineer", "Systems Engineer", "Infrastructure Engineer",
                "Data Engineer", "Data Scientist", "Product Manager",
                "Program Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("SAP")) {
            jobs = new String[]{
                "ABAP Developer", "Fiori Developer", "UI5 Developer",
                "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "SAP Basis Consultant", "SAP HANA Consultant",
                "SAP MM Consultant", "SAP SD Consultant",
                "SAP FICO Consultant", "SAP PP Consultant",
                "Data Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("Dell")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Firmware Engineer", "Embedded Engineer",
                "Systems Engineer", "Platform Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Automation Tester",
                "Validation Engineer", "Test Engineer", "Hardware Engineer",
                "Data Engineer", "Data Scientist", "Security Engineer",
                "Product Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("HP")) {
            jobs = new String[]{
                "Software Engineer", "Firmware Engineer", "Embedded Engineer",
                "Hardware Engineer", "Systems Engineer", "Backend Developer",
                "Frontend Developer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Automation Tester", "Validation Engineer", "Test Engineer",
                "Data Engineer", "Data Scientist", "Security Engineer",
                "Product Manager", "Program Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("Samsung")) {
            jobs = new String[]{
                "Android Developer", "Framework Engineer", "Kernel Engineer",
                "Embedded Engineer", "Firmware Engineer", "VLSI Engineer",
                "Chip Design Engineer", "Software Engineer", "Backend Developer",
                "Frontend Developer", "Full Stack Developer", "QA Engineer",
                "Automation Tester", "Validation Engineer", "Test Engineer",
                "AI Engineer", "ML Engineer", "Data Scientist",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Sony")) {
            jobs = new String[]{
                "Game Developer", "Graphics Engineer", "Engine Developer",
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Test Engineer",
                "AI Engineer", "ML Engineer", "Data Scientist",
                "Audio Engineer", "Video Engineer", "Platform Engineer",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("LG")) {
            jobs = new String[]{
                "Embedded Engineer", "Firmware Engineer", "Android Developer",
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "QA Engineer", "Automation Tester",
                "Test Engineer", "Validation Engineer", "Hardware Engineer",
                "Systems Engineer", "Cloud Engineer", "DevOps Engineer",
                "AI Engineer", "ML Engineer", "Data Scientist",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("PayPal")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Java Developer", "Python Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Cyber Security Analyst",
                "Product Manager", "Program Manager", "Platform Engineer",
                "Risk Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Stripe")) {
            jobs = new String[]{
                "Backend Engineer", "API Engineer", "Platform Engineer",
                "Full Stack Developer", "Frontend Engineer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Payments Engineer",
                "Risk Engineer", "Product Manager", "Program Manager",
                "Infrastructure Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Razorpay")) {
            jobs = new String[]{
                "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "Java Developer", "Python Developer", "NodeJS Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Payments Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("PhonePe")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Payments Engineer",
                "Risk Analyst", "Product Manager", "Program Manager",
                "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("PayU")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "DevOps Engineer", "Cloud Engineer",
                "Data Engineer", "Data Analyst", "Product Manager",
                "Business Analyst", "QA Engineer", "Automation Tester",
                "Security Engineer", "Support Engineer", "Technical Lead",
                "Release Engineer", "System Analyst", "UX Designer",
                "UI Developer", "Operations Analyst"
            };
        }

        else if (companyName.equals("InMobi")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "DevOps Engineer", "Cloud Engineer",
                "Data Engineer", "Data Scientist", "Product Manager",
                "Business Analyst", "QA Engineer", "Automation Tester",
                "Security Engineer", "Support Engineer", "Technical Lead",
                "Release Engineer", "System Analyst", "UX Designer",
                "UI Developer", "Platform Engineer"
            };
        }

        else if (companyName.equals("Byjus")) {
            jobs = new String[]{
                "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Web Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "Content Engineer", "Platform Engineer",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Unacademy")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Web Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "Platform Engineer", "Content Engineer",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Ola")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Mobile App Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "Platform Engineer", "Logistics Analyst",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Meesho")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Mobile App Developer", "Android Developer", "iOS Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Product Manager",
                "Program Manager", "Platform Engineer", "Supply Chain Analyst",
                "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Twitter")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Site Reliability Engineer", "Product Manager", "Program Manager",
                "UX Designer", "UI Designer", "Content Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("LinkedIn")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Java Developer", "Scala Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "UX Designer",
                "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Snap")) {
            jobs = new String[]{
                "Mobile Engineer", "Android Developer", "iOS Developer",
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "AR Engineer", "Graphics Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Automation Tester",
                "Product Manager", "UX Designer", "Security Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Pinterest")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Search Engineer", "Recommendation Engineer", "Platform Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Product Manager",
                "Program Manager", "UX Designer", "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Spotify")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Audio Engineer", "Streaming Engineer", "Platform Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Product Manager",
                "Program Manager", "UX Designer", "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Zoom")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Video Engineer", "Media Engineer", "Streaming Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "UX Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Atlassian")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Java Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Platform Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "UX Designer", "UI Designer", "Site Reliability Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("ServiceNow")) {
            jobs = new String[]{
                "ServiceNow Developer", "Platform Engineer", "Backend Engineer",
                "Frontend Engineer", "Full Stack Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Product Manager",
                "Program Manager", "Business Analyst", "UX Designer",
                "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("VMware")) {
            jobs = new String[]{
                "Systems Engineer", "Platform Engineer", "Backend Engineer",
                "Frontend Engineer", "Full Stack Developer", "Cloud Engineer",
                "DevOps Engineer", "Virtualization Engineer", "Network Engineer",
                "Security Engineer", "QA Engineer", "Automation Tester",
                "Test Engineer", "Performance Engineer", "Data Engineer",
                "Data Scientist", "Product Manager", "Program Manager",
                "Support Engineer", "Infrastructure Engineer"
            };
        }

        else if (companyName.equals("RedHat")) {
            jobs = new String[]{
                "Linux Engineer", "Open Source Engineer", "Backend Engineer",
                "Frontend Engineer", "Full Stack Developer", "Cloud Engineer",
                "DevOps Engineer", "Kubernetes Engineer", "Platform Engineer",
                "Security Engineer", "QA Engineer", "Automation Tester",
                "Test Engineer", "Data Engineer", "Data Scientist",
                "Product Manager", "Program Manager", "Site Reliability Engineer",
                "Support Engineer", "Infrastructure Engineer"
            };
        }

        else if (companyName.equals("Intuit")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "UX Designer",
                "UI Designer", "Risk Analyst", "Finance Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Square")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Payments Engineer", "Platform Engineer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Risk Analyst",
                "Product Manager", "Program Manager", "UX Designer",
                "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Coinbase")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Blockchain Engineer", "Crypto Engineer", "Platform Engineer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Risk Analyst", "Product Manager", "Program Manager",
                "Compliance Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Robinhood")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Trading Systems Engineer", "Platform Engineer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Risk Analyst",
                "Product Manager", "Program Manager", "UX Designer",
                "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Airbnb")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Mobile App Developer", "Android Developer", "iOS Developer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "AI Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "UX Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Booking")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Search Engineer", "Recommendation Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Product Manager",
                "Program Manager", "UX Designer", "UI Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Expedia")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Platform Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "UX Designer",
                "UI Designer", "Travel Analyst", "Operations Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("SpaceX")) {
            jobs = new String[]{
                "Aerospace Engineer", "Avionics Engineer", "Embedded Engineer",
                "Firmware Engineer", "Software Engineer", "Backend Engineer",
                "Frontend Engineer", "Full Stack Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Test Engineer", "Manufacturing Engineer", "Security Engineer",
                "Systems Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Boeing")) {
            jobs = new String[]{
                "Aerospace Engineer", "Avionics Engineer", "Embedded Engineer",
                "Firmware Engineer", "Software Engineer", "Backend Engineer",
                "Frontend Engineer", "Full Stack Developer", "Systems Engineer",
                "Test Engineer", "QA Engineer", "Automation Tester",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "AI Engineer", "Manufacturing Engineer", "Security Engineer",
                "Program Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("Lyft")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "UX Designer", "Operations Analyst", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Grab")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Logistics Analyst", "Operations Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("ByteDance")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Algorithm Engineer", "Content Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("TikTok")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Content Analyst", "Algorithm Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Alibaba")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Java Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "E-Commerce Engineer",
                "Logistics Engineer", "Platform Engineer", "Operations Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Tencent")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Game Developer", "Android Developer", "iOS Developer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Algorithm Engineer", "Operations Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Baidu")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "AI Engineer", "ML Engineer", "Deep Learning Engineer",
                "Data Engineer", "Data Scientist", "NLP Engineer", "Computer Vision Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Autonomous Driving Engineer", "Platform Engineer", "Algorithm Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Xiaomi")) {
            jobs = new String[]{
                "Android Developer", "Firmware Engineer", "Embedded Engineer",
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "ML Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Hardware Engineer", "IoT Engineer",
                "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Huawei")) {
            jobs = new String[]{
                "Software Engineer", "Network Engineer", "Embedded Engineer",
                "Firmware Engineer", "Cloud Engineer", "DevOps Engineer",
                "AI Engineer", "ML Engineer", "Chip Design Engineer",
                "Data Engineer", "Security Engineer", "QA Engineer",
                "Automation Tester", "Product Manager", "System Engineer",
                "5G Engineer", "Platform Engineer", "Research Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Lenovo")) {
            jobs = new String[]{
                "Software Engineer", "Firmware Engineer", "Hardware Engineer",
                "Embedded Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Product Manager",
                "System Engineer", "Platform Engineer", "Release Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Hitachi")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Systems Engineer",
                "Backend Developer", "Frontend Developer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Analyst", "AI Engineer", "QA Engineer",
                "Automation Engineer", "Security Engineer", "Product Manager",
                "IoT Engineer", "Platform Engineer", "R&D Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Panasonic")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Hardware Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "QA Engineer",
                "Automation Engineer", "Security Engineer", "Product Manager",
                "IoT Engineer", "R&D Engineer", "Validation Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Toshiba")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Hardware Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "QA Engineer",
                "Automation Engineer", "Security Engineer", "Product Manager",
                "Storage Engineer", "R&D Engineer", "Validation Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Accolite")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Backend Developer", "Frontend Developer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Automation Tester", "Business Analyst", "Security Engineer",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "System Analyst"
            };
        }

        else if (companyName.equals("Mindtree")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Security Analyst", "Product Manager",
                "Technical Lead", "Scrum Master", "Support Engineer",
                "Network Engineer", "System Engineer"
            };
        }

        else if (companyName.equals("LTI")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Oracle Consultant", "Security Analyst",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "System Analyst"
            };
        }

        else if (companyName.equals("Mphasis")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "Security Analyst", "Product Manager", "Technical Lead",
                "Scrum Master", "Support Engineer", "System Analyst",
                "Infrastructure Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("Persistent Systems")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "Security Analyst", "Product Manager", "Technical Lead",
                "Scrum Master", "Support Engineer", "System Analyst",
                "SAP Consultant", "Release Engineer"
            };
        }

        else if (companyName.equals("Hexaware")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "Security Analyst", "Product Manager", "Technical Lead",
                "Scrum Master", "Support Engineer", "SAP Consultant",
                "Oracle Consultant", "Network Engineer"
            };
        }

        else if (companyName.equals("Muthoot Finance")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Automation Tester", "Security Engineer", "Product Manager",
                "Business Analyst", "Finance Analyst", "Risk Analyst",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Compliance Analyst", "Operations Analyst"
            };
        }

        else if (companyName.equals("HDFC Bank")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Scientist",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Business Analyst", "Finance Analyst", "Risk Analyst",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Compliance Analyst", "Operations Analyst"
            };
        }

        else if (companyName.equals("ICICI Bank")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Scientist",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Business Analyst", "Finance Analyst", "Risk Analyst",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Compliance Analyst", "Network Engineer"
            };
        }

        else if (companyName.equals("SBI")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Scientist",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Business Analyst",
                "Finance Analyst", "Risk Analyst", "Technical Lead",
                "Support Engineer", "System Analyst", "Network Engineer",
                "Database Administrator", "Operations Analyst"
            };
        }

        else if (companyName.equals("Axis Bank")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Scientist",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Business Analyst", "Finance Analyst", "Risk Analyst",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Compliance Analyst", "Operations Analyst"
            };
        }

        else if (companyName.equals("Kotak Mahindra Bank")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Scientist",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Business Analyst", "Finance Analyst", "Risk Analyst",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Compliance Analyst", "Network Engineer"
            };
        }

        else if (companyName.equals("Zepto")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Logistics Analyst", "Supply Chain Analyst", "Operations Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("BigBasket")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Supply Chain Analyst", "Logistics Engineer", "Operations Manager", "Support Engineer"
            };
        }

        else if (companyName.equals("Nykaa")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "UX Designer",
                "UI Designer", "Operations Analyst", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Myntra")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "UX Designer",
                "Recommendation Engineer", "Platform Engineer", "Operations Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("CRED")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Risk Analyst", "Payments Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Groww")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Risk Analyst", "Finance Engineer", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Zerodha")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "Trading Systems Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Risk Analyst", "Finance Analyst", "Platform Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Dunzo")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Logistics Analyst", "Operations Engineer",
                "Supply Chain Analyst", "Platform Engineer", "UX Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Rapido")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Logistics Analyst", "Operations Engineer",
                "Platform Engineer", "UX Designer", "Business Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Urban Company")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Operations Engineer", "Platform Engineer",
                "UX Designer", "Business Analyst", "Service Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Lenskart")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Operations Analyst", "Platform Engineer",
                "UX Designer", "Supply Chain Analyst", "Business Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Delhivery")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Logistics Engineer", "Supply Chain Analyst",
                "Operations Manager", "Platform Engineer", "Business Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("ShareChat")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "AI Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Content Engineer", "Recommendation Engineer",
                "Platform Engineer", "UX Designer", "Business Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Freshworks")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "Customer Success Engineer",
                "Technical Lead", "Platform Engineer", "UX Designer", "Support Engineer"
            };
        }

        else if (companyName.equals("Zoho")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Analyst", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "Security Engineer", "Product Manager", "Technical Lead",
                "UI Developer", "UX Designer", "Platform Engineer",
                "Support Engineer", "System Analyst"
            };
        }

        else if (companyName.equals("Postman")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "API Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "Developer Advocate",
                "Technical Writer", "Platform Engineer", "UX Designer",
                "Business Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Browserstack")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "Developer Advocate",
                "Technical Writer", "Platform Engineer", "UX Designer",
                "AI Engineer", "ML Engineer", "Business Analyst",
                "Customer Success Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Razorflow")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "ML Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Business Analyst", "Platform Engineer",
                "UX Designer", "AI Engineer", "Payments Engineer",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Operations Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("Chargebee")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Business Analyst",
                "Platform Engineer", "UX Designer", "Technical Lead",
                "Support Engineer", "System Analyst", "Release Engineer",
                "Customer Success Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("CleverTap")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Business Analyst",
                "Platform Engineer", "UX Designer", "Technical Lead",
                "Support Engineer", "System Analyst", "AI Engineer",
                "Customer Success Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("MoEngage")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Business Analyst",
                "Platform Engineer", "UX Designer", "Technical Lead",
                "Support Engineer", "AI Engineer", "System Analyst",
                "Customer Success Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Nutanix")) {
            jobs = new String[]{
                "Software Engineer", "Cloud Engineer", "Infrastructure Engineer",
                "Full Stack Developer", "Backend Developer", "Frontend Developer",
                "DevOps Engineer", "Data Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Virtualization Engineer", "Platform Engineer", "Technical Lead",
                "Support Engineer", "System Engineer", "Network Engineer",
                "Release Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("Palo Alto Networks")) {
            jobs = new String[]{
                "Security Engineer", "Cyber Security Analyst", "Cloud Security Engineer",
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "DevOps Engineer", "Data Engineer", "Threat Intelligence Analyst",
                "Network Security Engineer", "QA Engineer", "Automation Tester",
                "Product Manager", "Program Manager", "Platform Engineer",
                "ML Engineer", "AI Engineer", "Technical Lead",
                "Incident Response Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("CrowdStrike")) {
            jobs = new String[]{
                "Security Engineer", "Cyber Security Analyst", "Cloud Security Engineer",
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "DevOps Engineer", "Data Engineer", "Threat Intelligence Analyst",
                "Malware Analyst", "QA Engineer", "Automation Tester",
                "Product Manager", "Program Manager", "Platform Engineer",
                "ML Engineer", "AI Engineer", "Technical Lead",
                "Incident Response Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Okta")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Identity Engineer", "Cloud Engineer", "DevOps Engineer",
                "Security Engineer", "Data Engineer", "QA Engineer",
                "Automation Tester", "Product Manager", "Program Manager",
                "Platform Engineer", "ML Engineer", "AI Engineer",
                "Technical Lead", "Support Engineer", "System Analyst",
                "Integration Engineer", "Customer Success Engineer"
            };
        }

        else if (companyName.equals("Twilio")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "API Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "Developer Advocate",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Solutions Architect"
            };
        }

        else if (companyName.equals("Datadog")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "Platform Engineer",
                "SRE", "Technical Lead", "UX Designer",
                "Support Engineer", "Solutions Architect"
            };
        }

        else if (companyName.equals("Snowflake")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "Database Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "Solutions Architect",
                "Support Engineer", "Customer Success Engineer"
            };
        }

        else if (companyName.equals("Databricks")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer",
                "Spark Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "Solutions Architect",
                "Support Engineer", "Research Engineer"
            };
        }

        else if (companyName.equals("Confluent")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Data Scientist", "ML Engineer", "Kafka Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Program Manager", "Platform Engineer",
                "Technical Lead", "Solutions Architect", "Support Engineer",
                "Developer Advocate", "Operations Engineer"
            };
        }

        else if (companyName.equals("HashiCorp")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Infrastructure Engineer",
                "Data Engineer", "Security Engineer", "QA Engineer",
                "Automation Tester", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "SRE",
                "Developer Advocate", "Solutions Architect", "Support Engineer",
                "Release Engineer", "System Engineer"
            };
        }

        else if (companyName.equals("MongoDB")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Database Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Program Manager", "Platform Engineer", "Technical Lead",
                "Solutions Architect", "Developer Advocate", "Support Engineer",
                "Customer Success Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Elastic")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Search Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Program Manager", "Platform Engineer", "Technical Lead",
                "Solutions Architect", "Developer Advocate", "Support Engineer",
                "Operations Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Grafana Labs")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "Observability Engineer", "SRE", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "ML Engineer",
                "Developer Advocate", "Solutions Architect", "Support Engineer",
                "Operations Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Figma")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "UX Designer",
                "UI Designer", "Platform Engineer", "Technical Lead",
                "Developer Advocate", "Solutions Architect", "Support Engineer",
                "Research Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Canva")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "UX Designer",
                "UI Designer", "Platform Engineer", "Technical Lead",
                "Developer Advocate", "Solutions Architect", "Support Engineer",
                "Research Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Shopify")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Ruby Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Program Manager", "Platform Engineer", "Technical Lead",
                "UX Designer", "Solutions Architect", "Support Engineer",
                "E-Commerce Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Dropbox")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Program Manager", "Platform Engineer",
                "Technical Lead", "UX Designer", "SRE",
                "Support Engineer", "Solutions Architect", "Release Engineer",
                "Operations Engineer", "Developer Advocate"
            };
        }

        else if (companyName.equals("Slack")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "SRE", "Support Engineer", "Solutions Architect",
                "Developer Advocate", "Operations Engineer"
            };
        }

        else if (companyName.equals("Notion")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Solutions Architect", "Developer Advocate",
                "Operations Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("Asana")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Solutions Architect", "Developer Advocate",
                "Operations Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("HubSpot")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "CRM Engineer", "Support Engineer", "Solutions Architect",
                "Customer Success Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Zendesk")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "AI Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "CRM Engineer", "Support Engineer", "Solutions Architect",
                "Customer Success Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Workday")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "HRMS Consultant", "Finance Consultant", "Business Analyst",
                "Technical Lead", "Platform Engineer", "Support Engineer",
                "Integration Engineer", "Solutions Architect"
            };
        }

        else if (companyName.equals("Palantir")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "AI Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Program Manager", "Platform Engineer", "Technical Lead",
                "Forward Deployed Engineer", "Solutions Architect", "Support Engineer",
                "Research Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("OpenAI")) {
            jobs = new String[]{
                "Research Engineer", "ML Engineer", "AI Scientist",
                "Deep Learning Engineer", "Backend Engineer", "Frontend Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Technical Lead", "Platform Engineer", "NLP Engineer",
                "Reinforcement Learning Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Anthropic")) {
            jobs = new String[]{
                "Research Engineer", "ML Engineer", "AI Safety Researcher",
                "Deep Learning Engineer", "Backend Engineer", "Frontend Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Technical Lead", "Platform Engineer", "NLP Engineer",
                "Policy Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("DeepMind")) {
            jobs = new String[]{
                "Research Scientist", "ML Engineer", "AI Engineer",
                "Deep Learning Engineer", "Backend Engineer", "Frontend Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Technical Lead", "Platform Engineer", "NLP Engineer",
                "Reinforcement Learning Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Nvidia Research")) {
            jobs = new String[]{
                "Research Scientist", "ML Engineer", "AI Engineer",
                "Deep Learning Engineer", "GPU Engineer", "CUDA Developer",
                "Compiler Engineer", "Backend Engineer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "Data Scientist",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Technical Lead", "Platform Engineer", "Computer Vision Engineer",
                "NLP Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Wipro Digital")) {
            jobs = new String[]{
                "Digital Consultant", "UX Designer", "UI Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "AI Engineer", "QA Engineer", "Automation Tester",
                "Business Analyst", "Product Manager", "Scrum Master",
                "Security Analyst", "Technical Lead", "Support Engineer",
                "SAP Consultant", "System Analyst"
            };
        }

        else if (companyName.equals("L&T Infotech")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Oracle Consultant", "Security Analyst",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("KPIT Technologies")) {
            jobs = new String[]{
                "Embedded Engineer", "AUTOSAR Engineer", "Software Engineer",
                "Automotive Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "ML Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Technical Lead", "Validation Engineer",
                "Scrum Master", "Support Engineer"
            };
        }

        else if (companyName.equals("Tata Elxsi")) {
            jobs = new String[]{
                "Embedded Engineer", "Software Engineer", "UI Developer",
                "UX Designer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "ML Engineer",
                "QA Engineer", "Automation Engineer", "Security Engineer",
                "Product Manager", "Technical Lead", "Validation Engineer",
                "Scrum Master", "Support Engineer"
            };
        }

        else if (companyName.equals("Zensar Technologies")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "SAP Consultant", "Security Analyst", "Product Manager",
                "Technical Lead", "Scrum Master", "Support Engineer",
                "Network Engineer", "System Analyst"
            };
        }

        else if (companyName.equals("iGate")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "QA Engineer", "Automation Tester",
                "Business Analyst", "SAP Consultant", "Security Analyst",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "System Analyst", "Network Engineer",
                "Infrastructure Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Mastek")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "QA Engineer", "Automation Tester",
                "Business Analyst", "SAP Consultant", "Security Analyst",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "System Analyst", "Oracle Consultant",
                "Infrastructure Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Cyient")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Analyst", "AI Engineer",
                "QA Engineer", "Automation Tester", "Business Analyst",
                "Security Engineer", "Product Manager", "Technical Lead",
                "Scrum Master", "Support Engineer", "Validation Engineer",
                "Network Engineer", "System Engineer"
            };
        }

        else if (companyName.equals("NIIT Technologies")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "QA Engineer", "Automation Tester",
                "Business Analyst", "SAP Consultant", "Security Analyst",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "System Analyst", "Network Engineer",
                "Infrastructure Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Mphasis Digital")) {
            jobs = new String[]{
                "Digital Consultant", "UX Designer", "UI Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "Data Scientist", "ML Engineer",
                "AI Engineer", "QA Engineer", "Automation Tester",
                "Business Analyst", "Security Analyst", "Product Manager",
                "Technical Lead", "Scrum Master", "Support Engineer",
                "System Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("Birlasoft")) {
            jobs = new String[]{
                "Software Engineer", "Java Developer", "Python Developer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Analyst", "QA Engineer", "Automation Tester",
                "Business Analyst", "SAP Consultant", "Security Analyst",
                "Product Manager", "Technical Lead", "Scrum Master",
                "Support Engineer", "System Analyst", "Oracle Consultant",
                "Infrastructure Engineer", "Release Engineer"
            };
        }

        else if (companyName.equals("Infoedge")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "Program Manager",
                "UX Designer", "Platform Engineer", "Business Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Justdial")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "DevOps Engineer", "Cloud Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Platform Engineer", "UX Designer",
                "Business Analyst", "Operations Analyst", "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("MakeMyTrip")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "Data Scientist", "ML Engineer", "AI Engineer", "DevOps Engineer",
                "Cloud Engineer", "QA Engineer", "Automation Tester",
                "Security Engineer", "Product Manager", "UX Designer",
                "Travel Analyst", "Platform Engineer", "Operations Analyst", "Support Engineer"
            };
        }

        else if (companyName.equals("Indigo Airlines")) {
            jobs = new String[]{
                "Software Engineer", "Backend Developer", "Frontend Developer",
                "Full Stack Developer", "Data Analyst", "Data Engineer",
                "ML Engineer", "AI Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Operations Analyst", "Business Analyst", "Technical Lead",
                "Platform Engineer", "Support Engineer", "System Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("Wipro GE Healthcare")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Analyst", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Technical Lead", "Scrum Master",
                "R&D Engineer", "Support Engineer", "System Engineer",
                "Validation Engineer", "Network Engineer"
            };
        }

        else if (companyName.equals("Medtronic")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Analyst", "AI Engineer",
                "QA Engineer", "Automation Tester", "Security Engineer",
                "Product Manager", "Technical Lead", "R&D Engineer",
                "Validation Engineer", "System Engineer", "Support Engineer",
                "Regulatory Affairs Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Honeywell")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "AI Engineer", "ML Engineer",
                "QA Engineer", "Automation Engineer", "Security Engineer",
                "Product Manager", "Technical Lead", "IoT Engineer",
                "System Engineer", "Support Engineer", "R&D Engineer",
                "Validation Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("ABB")) {
            jobs = new String[]{
                "Software Engineer", "Automation Engineer", "PLC Engineer",
                "Embedded Engineer", "Firmware Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "AI Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Technical Lead", "R&D Engineer",
                "System Engineer", "Support Engineer", "Validation Engineer",
                "IoT Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("Schneider Electric")) {
            jobs = new String[]{
                "Software Engineer", "Automation Engineer", "PLC Engineer",
                "Embedded Engineer", "Firmware Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "AI Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Technical Lead", "Energy Engineer",
                "System Engineer", "Support Engineer", "IoT Engineer",
                "R&D Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("Rockwell Automation")) {
            jobs = new String[]{
                "Software Engineer", "Automation Engineer", "PLC Engineer",
                "Embedded Engineer", "Firmware Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "AI Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Technical Lead", "System Engineer",
                "Support Engineer", "Validation Engineer", "IoT Engineer",
                "R&D Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("Emerson Electric")) {
            jobs = new String[]{
                "Software Engineer", "Automation Engineer", "Embedded Engineer",
                "Firmware Engineer", "Full Stack Developer", "Cloud Engineer",
                "DevOps Engineer", "Data Engineer", "AI Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Technical Lead", "System Engineer", "Support Engineer",
                "IoT Engineer", "R&D Engineer", "Validation Engineer",
                "Process Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("General Electric")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Full Stack Developer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "AI Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Technical Lead", "System Engineer", "Support Engineer",
                "IoT Engineer", "R&D Engineer", "Digital Transformation Engineer",
                "Validation Engineer", "Operations Engineer"
            };
        }

        else if (companyName.equals("Lockheed Martin")) {
            jobs = new String[]{
                "Aerospace Engineer", "Software Engineer", "Embedded Engineer",
                "Firmware Engineer", "Systems Engineer", "Avionics Engineer",
                "Data Engineer", "AI Engineer", "ML Engineer",
                "QA Engineer", "Security Engineer", "Cyber Security Analyst",
                "Product Manager", "Technical Lead", "R&D Engineer",
                "Simulation Engineer", "Test Engineer", "Validation Engineer",
                "Manufacturing Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Raytheon")) {
            jobs = new String[]{
                "Software Engineer", "Embedded Engineer", "Firmware Engineer",
                "Systems Engineer", "Avionics Engineer", "Data Engineer",
                "AI Engineer", "ML Engineer", "QA Engineer",
                "Security Engineer", "Cyber Security Analyst", "Product Manager",
                "Technical Lead", "R&D Engineer", "Simulation Engineer",
                "Test Engineer", "Validation Engineer", "Manufacturing Engineer",
                "Network Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Northrop Grumman")) {
            jobs = new String[]{
                "Software Engineer", "Systems Engineer", "Embedded Engineer",
                "Firmware Engineer", "Avionics Engineer", "Data Engineer",
                "AI Engineer", "ML Engineer", "QA Engineer",
                "Security Engineer", "Cyber Security Analyst", "Product Manager",
                "Technical Lead", "R&D Engineer", "Simulation Engineer",
                "Test Engineer", "Manufacturing Engineer", "Network Engineer",
                "Validation Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("BAE Systems")) {
            jobs = new String[]{
                "Software Engineer", "Systems Engineer", "Embedded Engineer",
                "Firmware Engineer", "Cyber Security Analyst", "Data Engineer",
                "AI Engineer", "ML Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Technical Lead",
                "R&D Engineer", "Simulation Engineer", "Test Engineer",
                "Manufacturing Engineer", "Network Engineer", "Avionics Engineer",
                "Validation Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Nvidia Automotive")) {
            jobs = new String[]{
                "Autonomous Driving Engineer", "Embedded Engineer", "Software Engineer",
                "GPU Engineer", "AI Engineer", "ML Engineer",
                "Computer Vision Engineer", "Simulation Engineer", "Backend Engineer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Technical Lead", "Validation Engineer", "Test Engineer",
                "Research Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Waymo")) {
            jobs = new String[]{
                "Autonomous Driving Engineer", "Software Engineer", "Embedded Engineer",
                "Sensor Fusion Engineer", "Perception Engineer", "ML Engineer",
                "AI Engineer", "Computer Vision Engineer", "Data Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Security Engineer", "Product Manager", "Program Manager",
                "Simulation Engineer", "Test Engineer", "Research Engineer",
                "Validation Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Cruise")) {
            jobs = new String[]{
                "Autonomous Driving Engineer", "Software Engineer", "Embedded Engineer",
                "Perception Engineer", "ML Engineer", "AI Engineer",
                "Computer Vision Engineer", "Data Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Program Manager", "Simulation Engineer",
                "Test Engineer", "Research Engineer", "Validation Engineer",
                "Operations Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Rivian")) {
            jobs = new String[]{
                "Embedded Engineer", "Firmware Engineer", "Software Engineer",
                "Battery Engineer", "Electrical Engineer", "Mechanical Engineer",
                "AI Engineer", "ML Engineer", "Data Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Manufacturing Engineer", "Supply Chain Analyst", "Security Engineer",
                "Product Manager", "Simulation Engineer", "Test Engineer",
                "Validation Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Lucid Motors")) {
            jobs = new String[]{
                "Embedded Engineer", "Firmware Engineer", "Software Engineer",
                "Battery Engineer", "Electrical Engineer", "Mechanical Engineer",
                "AI Engineer", "ML Engineer", "Data Engineer",
                "Cloud Engineer", "DevOps Engineer", "QA Engineer",
                "Manufacturing Engineer", "Supply Chain Analyst", "Security Engineer",
                "Product Manager", "Simulation Engineer", "Test Engineer",
                "Validation Engineer", "Support Engineer"
            };
        }

        else if (companyName.equals("Nuro")) {
            jobs = new String[]{
                "Robotics Engineer", "Autonomous Driving Engineer", "Software Engineer",
                "Embedded Engineer", "ML Engineer", "AI Engineer",
                "Computer Vision Engineer", "Data Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Simulation Engineer", "Test Engineer",
                "Research Engineer", "Validation Engineer", "Operations Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Figure AI")) {
            jobs = new String[]{
                "Robotics Engineer", "Software Engineer", "Embedded Engineer",
                "Firmware Engineer", "ML Engineer", "AI Engineer",
                "Computer Vision Engineer", "Data Engineer", "Cloud Engineer",
                "DevOps Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Simulation Engineer", "Research Engineer",
                "Mechanical Engineer", "Electrical Engineer", "Test Engineer",
                "Technical Lead", "Support Engineer"
            };
        }

        else if (companyName.equals("Stripe Atlas")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Program Manager", "Compliance Analyst",
                "Legal Engineer", "Platform Engineer", "Technical Lead",
                "Support Engineer", "Operations Analyst", "Business Analyst",
                "Release Engineer", "System Analyst"
            };
        }

        else if (companyName.equals("Plaid")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "API Engineer", "Cloud Engineer", "DevOps Engineer",
                "Data Engineer", "Data Scientist", "ML Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Program Manager", "Compliance Analyst", "Risk Analyst",
                "Platform Engineer", "Technical Lead", "Support Engineer",
                "Business Analyst", "Operations Analyst"
            };
        }

        else if (companyName.equals("Chime")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Risk Analyst", "Compliance Analyst", "Finance Engineer",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Brex")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Risk Analyst", "Compliance Analyst",
                "Finance Engineer", "Platform Engineer", "Technical Lead",
                "UX Designer", "Support Engineer", "Operations Analyst",
                "Business Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("Ramp")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Cloud Engineer", "DevOps Engineer", "Data Engineer",
                "ML Engineer", "QA Engineer", "Security Engineer",
                "Product Manager", "Risk Analyst", "Compliance Analyst",
                "Finance Engineer", "Platform Engineer", "Technical Lead",
                "UX Designer", "Support Engineer", "Operations Analyst",
                "Business Analyst", "Release Engineer"
            };
        }

        else if (companyName.equals("Affirm")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Risk Analyst", "Compliance Analyst", "Credit Analyst",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Klarna")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Risk Analyst", "Compliance Analyst", "Payments Engineer",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Wise")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Risk Analyst", "Compliance Analyst", "Payments Engineer",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Operations Analyst"
            };
        }

        else if (companyName.equals("Revolut")) {
            jobs = new String[]{
                "Backend Engineer", "Frontend Engineer", "Full Stack Developer",
                "Android Developer", "iOS Developer", "Data Engineer",
                "ML Engineer", "Cloud Engineer", "DevOps Engineer",
                "QA Engineer", "Security Engineer", "Product Manager",
                "Risk Analyst", "Compliance Analyst", "Payments Engineer",
                "Platform Engineer", "Technical Lead", "UX Designer",
                "Support Engineer", "Operations Analyst"
            };
        }

        return jobs;
    }

    static void displayJobNames(String[] jobs) {
        if (jobs == null) {
            System.out.println("No jobs found.");
            return;
        }
        for (int i = 0; i < jobs.length; i++) {
            System.out.println("  " + (i + 1) + ". " + jobs[i]);
        }
        System.out.println();
    }
}
