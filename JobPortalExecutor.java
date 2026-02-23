class JobPortalExecutor {
    public static void main(String[] args) {
        String[] companies = {
            "Google", "Microsoft", "Amazon", "Meta", "Apple",
            "Netflix", "Tesla", "IBM", "Oracle", "Infosys",
            "TCS", "Wipro", "Accenture", "Cognizant", "Capgemini",
            "HCL", "Tech Mahindra", "Flipkart", "Paytm", "Zomato",
            "Swiggy", "Uber", "OYO", "Reliance Jio", "Airtel",
            "Vodafone", "Bosch", "Siemens", "Siemens Healthineers", "Philips",
            "Ericsson", "Nokia", "Adobe", "Salesforce", "Intel",
            "NVIDIA", "Qualcomm", "Cisco", "SAP", "Dell",
            "HP", "Samsung", "Sony", "LG", "PayPal",
            "Stripe", "Razorpay", "PhonePe", "PayU", "InMobi",
            "Byjus", "Unacademy", "Ola", "Meesho", "Twitter",
            "LinkedIn", "Snap", "Pinterest", "Spotify", "Zoom",
            "Atlassian", "ServiceNow", "VMware", "RedHat", "Intuit",
            "Square", "Coinbase", "Robinhood", "Airbnb", "Booking",
            "Expedia", "SpaceX", "Boeing", "Lyft", "Grab",
            "ByteDance", "TikTok", "Alibaba", "Tencent", "Baidu",
            "Xiaomi", "Huawei", "Lenovo", "Hitachi", "Panasonic",
            "Toshiba", "Accolite", "Mindtree", "LTI", "Mphasis",
            "Persistent Systems", "Hexaware", "Muthoot Finance", "HDFC Bank", "ICICI Bank",
            "SBI", "Axis Bank", "Kotak Mahindra Bank", "Zepto", "BigBasket",
            "Nykaa", "Myntra", "CRED", "Groww", "Zerodha",
            "Dunzo", "Rapido", "Urban Company", "Lenskart", "Delhivery",
            "ShareChat", "Freshworks", "Zoho", "Postman", "Browserstack",
            "Razorflow", "Chargebee", "CleverTap", "MoEngage", "Nutanix",
            "Palo Alto Networks", "CrowdStrike", "Okta", "Twilio", "Datadog",
            "Snowflake", "Databricks", "Confluent", "HashiCorp", "MongoDB",
            "Elastic", "Grafana Labs", "Figma", "Canva", "Shopify",
            "Dropbox", "Slack", "Notion", "Asana", "HubSpot",
            "Zendesk", "Workday", "Palantir", "OpenAI", "Anthropic",
            "DeepMind", "Nvidia Research", "Wipro Digital", "L&T Infotech", "KPIT Technologies",
            "Tata Elxsi", "Zensar Technologies", "iGate", "Mastek", "Cyient",
            "NIIT Technologies", "Mphasis Digital", "Birlasoft", "Infoedge", "Justdial",
            "MakeMyTrip", "Indigo Airlines", "Wipro GE Healthcare", "Medtronic", "Honeywell",
            "ABB", "Schneider Electric", "Rockwell Automation", "Emerson Electric", "General Electric",
            "Lockheed Martin", "Raytheon", "Northrop Grumman", "BAE Systems", "Nvidia Automotive",
            "Waymo", "Cruise", "Rivian", "Lucid Motors", "Nuro",
            "Figure AI", "Stripe Atlas", "Plaid", "Chime", "Brex",
            "Ramp", "Affirm", "Klarna", "Wise", "Revolut"
        };
        for (String company : companies) {
            System.out.println("Company: " + company);
            String[] jobs = JobPortal.searchJobsByCompany(company);
            JobPortal.displayJobNames(jobs);
        }
    }
}
