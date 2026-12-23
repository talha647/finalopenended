package com.example.myapplication.data.careers;

import com.example.myapplication.data.database.UserProfileEntity;

import java.util.ArrayList;
import java.util.List;

public class CareerRepository {
    private static List<Career> careersList;

    public static synchronized List<Career> getAllCareers() {
        if (careersList == null) {
            careersList = new ArrayList<>();
            loadSoftwareDevelopmentCareers();
            loadAiMlCareers();
            loadDataCareers();
            loadCybersecurityCareers();
            loadNetworkingSystemsCareers();
            loadCloudDevOpsCareers();
            loadDesignProductCareers();
            loadOtherTechCareers();

            loadHealthcareCareers();
            loadEngineeringTradesCareers();
            loadConstructionCareers();
            loadTransportationCareers();
            loadEducationCareers();
            loadBusinessOfficeCareers();
            loadHospitalityFoodCareers();
            loadAgricultureOutdoorCareers();
            loadCreativeMediaCareers();
            loadPublicServiceCareers();
        }
        return careersList;
    }

    private static String getEmojiForCareer(String title, String category) {
        String t = title.toLowerCase();
        if (t.contains("ai") || t.contains("machine learning") || t.contains("deep learning") || t.contains("nlp") || t.contains("vision") || t.contains("prompt")) return "🤖";
        if (t.contains("data") || t.contains("sql") || t.contains("bi") || t.contains("analyst") || t.contains("scientist")) return "📊";
        if (t.contains("security") || t.contains("cyber") || t.contains("hacker") || t.contains("penetration")) return "🛡️";
        if (t.contains("cloud") || t.contains("devops") || t.contains("aws") || t.contains("azure") || t.contains("kubernetes")) return "☁️";
        if (t.contains("network") || t.contains("system") || t.contains("linux") || t.contains("server")) return "🌐";
        if (t.contains("design") || t.contains("ui") || t.contains("ux") || t.contains("game")) return "🎨";
        if (t.contains("doctor") || t.contains("dentist") || t.contains("nurse") || t.contains("pharmacist") || t.contains("medical") || t.contains("radiology") || t.contains("surgeon")) return "🩺";
        if (t.contains("electrician") || t.contains("electrical") || t.contains("welder") || t.contains("plumber")) return "⚡";
        if (t.contains("civil") || t.contains("mechanical") || t.contains("engineer") || t.contains("architect")) return "🏗️";
        if (t.contains("pilot") || t.contains("driver") || t.contains("flight") || t.contains("captain") || t.contains("train")) return "✈️";
        if (t.contains("teacher") || t.contains("professor") || t.contains("tutor") || t.contains("instructor")) return "🎓";
        if (t.contains("accountant") || t.contains("financial") || t.contains("manager") || t.contains("officer")) return "💼";
        if (t.contains("chef") || t.contains("cook") || t.contains("baker") || t.contains("waiter") || t.contains("bartender")) return "🍳";
        if (t.contains("farmer") || t.contains("agricultural") || t.contains("gardener") || t.contains("horticulturist")) return "🌾";
        if (t.contains("photographer") || t.contains("videographer") || t.contains("journalist") || t.contains("writer") || t.contains("animator")) return "📸";
        if (t.contains("police") || t.contains("firefighter") || t.contains("security") || t.contains("lawyer")) return "⚖️";
        if (category.equals("Technology & IT")) return "💻";
        if (category.equals("Healthcare")) return "🏥";
        if (category.equals("Skilled Trades")) return "🔧";
        if (category.equals("Construction")) return "🏗️";
        if (category.equals("Transportation")) return "🚚";
        if (category.equals("Education")) return "📚";
        if (category.equals("Business")) return "📈";
        if (category.equals("Hospitality")) return "🍽️";
        if (category.equals("Agriculture")) return "🌱";
        if (category.equals("Creative & Media")) return "🎨";
        if (category.equals("Public Service")) return "🏛️";
        return "💼";
    }

    private static void loadSoftwareDevelopmentCareers() {
        String[] titles = {
            "Software Engineer", "Software Developer", "Backend Developer", "Frontend Developer",
            "Full Stack Developer", "Java Developer", "Python Developer", "C++ Developer",
            "C# Developer", "PHP Developer", "JavaScript Developer", "TypeScript Developer",
            "Android Developer", "iOS Developer", "Flutter Developer", "React Developer",
            "React Native Developer", ".NET Developer", "Laravel Developer", "WordPress Developer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "sw_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Builds and maintains robust software applications and systems.",
                titles[i] + " designs, codes, tests, and deploys scalable software solutions to solve complex business and technical challenges.",
                "Writing clean code, debugging, participating in code reviews, collaborating with product teams.",
                "Bachelor's in Computer Science or equivalent hands-on portfolio.",
                "Java, Python, JavaScript, Git, Problem Solving, Algorithms",
                "Communication, Teamwork, Adaptability, Time Management",
                "Intermediate", "Rs. 100,000 - 450,000+ / month",
                "Very High", "Rapid Growth", "Moderate",
                "High salaries, remote work flexibility, continuous learning.",
                "Keeping up with fast-evolving tech stacks, debugging complex issues.",
                "Junior Dev -> Mid-Level Dev -> Senior Dev -> Tech Lead -> Engineering Manager",
                "Remote / Office",
                "1. Programming Basics -> 2. Data Structures -> 3. Git -> 4. Frameworks -> 5. Projects -> 6. Portfolio",
                "Software Architect, DevOps Engineer, Technical Product Manager"
            ));
        }
    }

    private static void loadAiMlCareers() {
        String[] titles = {
            "AI Engineer", "Machine Learning Engineer", "Deep Learning Engineer", "NLP Engineer",
            "Computer Vision Engineer", "Generative AI Engineer", "AI Researcher", "Data Scientist",
            "ML Researcher", "AI Product Engineer", "Prompt Engineer", "AI Solutions Engineer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "aiml_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1677442136019-21780efad99a",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Develops cutting-edge artificial intelligence and machine learning models.",
                titles[i] + " builds neural networks, trains ML models, and integrates generative AI into enterprise solutions.",
                "Data preprocessing, model training, hyperparameter tuning, API integration.",
                "Master's or Bachelor's in CS, AI, Statistics, or Math.",
                "Python, TensorFlow, PyTorch, Linear Algebra, Machine Learning",
                "Analytical Thinking, Research, Problem Solving",
                "Advanced", "Rs. 150,000 - 600,000+ / month",
                "Booming", "Explosive Growth", "Advanced",
                "High impact, cutting-edge technology, top-tier compensation.",
                "High computational costs, complex mathematical formulations.",
                "Junior ML Engineer -> ML Engineer -> Senior AI Architect -> Head of AI",
                "Remote / Tech Lab",
                "1. Python -> 2. Mathematics & Stats -> 3. Machine Learning -> 4. Deep Learning -> 5. LLMs & GenAI",
                "Data Scientist, AI Researcher, Software Engineer"
            ));
        }
    }

    private static void loadDataCareers() {
        String[] titles = {
            "Data Analyst", "Data Engineer", "Data Architect", "Business Intelligence Analyst",
            "BI Developer", "Database Administrator", "SQL Developer", "Big Data Engineer",
            "Data Warehouse Developer", "Data Quality Analyst"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "data_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1551288049-bebda4e38f71",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Transforms raw data into actionable business insights and robust data pipelines.",
                titles[i] + " manages database systems, writes complex SQL queries, and builds predictive analytics dashboards.",
                "Query optimization, ETL pipeline management, dashboard creation, data cleansing.",
                "Bachelor's in Data Science, Information Systems, or Math.",
                "SQL, Python, Tableau, Power BI, BigQuery, Excel",
                "Attention to Detail, Communication, Business Acumen",
                "Intermediate", "Rs. 90,000 - 350,000 / month",
                "High", "Strong Growth", "Moderate",
                "High demand across all industries, excellent analytical skill building.",
                "Dealing with messy, unstructured data sources.",
                "Data Analyst -> Senior Data Analyst -> Lead Data Engineer -> Chief Data Officer",
                "Remote / Office",
                "1. Excel & SQL -> 2. Python / R -> 3. Data Visualization -> 4. ETL Pipelines -> 5. Portfolio",
                "Data Engineer, Business Analyst, Software Developer"
            ));
        }
    }

    private static void loadCybersecurityCareers() {
        String[] titles = {
            "Cybersecurity Analyst", "Security Engineer", "SOC Analyst", "Penetration Tester",
            "Ethical Hacker", "Security Consultant", "Cloud Security Engineer", "Application Security Engineer",
            "Network Security Engineer", "Incident Response Analyst", "Digital Forensics Analyst", "Security Auditor"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "sec_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1563986768609-322da13575f3",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Protects critical infrastructure, networks, and applications from cyber threats.",
                titles[i] + " audits security controls, performs penetration testing, and responds to security incidents.",
                "Vulnerability assessment, log monitoring, firewall configuration, incident triage.",
                "Bachelor's in Cybersecurity, IT, or equivalent security certifications.",
                "Networking, Linux, Wireshark, Ethical Hacking, Cryptography",
                "Ethical Judgment, Calm Under Pressure, Detail-oriented",
                "Advanced", "Rs. 120,000 - 500,000 / month",
                "Extremely High", "Very High", "Advanced",
                "Critical role, high job security, exciting investigative work.",
                "High pressure during security incidents, constant need to stay updated.",
                "Security Analyst -> Senior Penetration Tester -> CISO",
                "Remote / Secure Office",
                "1. Networking Fundamentals -> 2. Linux & Security Basics -> 3. Ethical Hacking -> 4. Certifications (CISSP/CEH)",
                "Network Engineer, Systems Administrator, Cloud Architect"
            ));
        }
    }

    private static void loadNetworkingSystemsCareers() {
        String[] titles = {
            "Network Engineer", "Network Administrator", "System Administrator", "Linux Administrator",
            "Windows Server Administrator", "IT Support Specialist", "IT Technician", "Infrastructure Engineer",
            "Network Security Specialist", "Technical Support Engineer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "net_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1544197150-b99a580bb7a8",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Maintains and optimizes enterprise computer networks and server infrastructure.",
                titles[i] + " configures routers, switches, servers, and ensures high availability of IT infrastructure.",
                "Server maintenance, network troubleshooting, user management, backup verification.",
                "Associate or Bachelor's in IT, Networking, or CCNA certification.",
                "TCP/IP, Routing & Switching, Linux, Windows Server, Hardware",
                "Troubleshooting, Customer Service, Patience",
                "Intermediate", "Rs. 70,000 - 250,000 / month",
                "Steady", "Stable", "Moderate",
                "Foundational IT role, hands-on problem solving.",
                "On-call troubleshooting responsibilities.",
                "IT Support -> Network Admin -> Infrastructure Architect",
                "On-site / Office",
                "1. CompTIA Network+ -> 2. CCNA -> 3. Linux Administration -> 4. Cloud Networking",
                "Cybersecurity Analyst, Cloud Engineer, IT Manager"
            ));
        }
    }

    private static void loadCloudDevOpsCareers() {
        String[] titles = {
            "Cloud Engineer", "Cloud Architect", "AWS Engineer", "Azure Engineer",
            "Google Cloud Engineer", "DevOps Engineer", "Site Reliability Engineer", "Platform Engineer",
            "Cloud Security Specialist", "Kubernetes Engineer", "Infrastructure Engineer", "Release Engineer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "cloud_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1451187580459-43490279c0fa",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Automates software delivery pipelines and manages scalable cloud infrastructure.",
                titles[i] + " bridges software development and IT operations using CI/CD pipelines, Docker, and Kubernetes.",
                "Pipeline automation, cloud resource provisioning, system monitoring, scaling.",
                "Bachelor's in Computer Science or Cloud certifications (AWS/Azure).",
                "Docker, Kubernetes, AWS/Azure, CI/CD, Terraform, Linux",
                "Automation Mindset, Problem Solving, Collaboration",
                "Advanced", "Rs. 140,000 - 550,000 / month",
                "Very High", "Exceptional Growth", "Advanced",
                "High compensation, critical enterprise role.",
                "Complex distributed systems debugging.",
                "DevOps Engineer -> Senior Cloud Architect -> VP of Infrastructure",
                "Remote / Office",
                "1. Linux & Git -> 2. Docker & Kubernetes -> 3. Cloud Provider (AWS/Azure) -> 4. Terraform & CI/CD",
                "Software Engineer, Cybersecurity Specialist, Platform Architect"
            ));
        }
    }

    private static void loadDesignProductCareers() {
        String[] titles = {
            "UI Designer", "UX Designer", "UI/UX Designer", "Product Designer",
            "Interaction Designer", "UX Researcher", "Product Manager", "Technical Product Manager",
            "Game Designer", "Game Developer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "des_" + i, titles[i], "Creative & Media", true,
                "https://images.unsplash.com/photo-1581291518633-83b4ebd1d83e",
                getEmojiForCareer(titles[i], "Creative & Media"),
                "Creates intuitive user experiences and guides product vision.",
                titles[i] + " conducts user research, creates wireframes, prototypes, and manages product lifecycles.",
                "Wireframing, user testing, roadmap planning, cross-functional collaboration.",
                "Bachelor's in Design, HCI, Business, or Computer Science.",
                "Figma, Adobe XD, User Research, Prototyping, Agile",
                "Empathy, Creativity, Communication",
                "Intermediate", "Rs. 90,000 - 400,000 / month",
                "High", "Strong Growth", "Moderate",
                "Creative expression, direct user impact.",
                "Balancing user needs with business constraints.",
                "Junior Designer -> Lead UX Designer -> VP of Product",
                "Remote / Office",
                "1. Design Principles -> 2. Figma Masterclass -> 3. User Research -> 4. Portfolio Building",
                "Product Manager, Frontend Developer, UX Researcher"
            ));
        }
    }

    private static void loadOtherTechCareers() {
        String[] titles = {
            "QA Engineer", "Software Tester", "Automation Tester", "Technical Writer",
            "Solutions Architect", "Technical Consultant", "IT Project Manager", "Scrum Master",
            "Business Analyst", "Systems Analyst", "ERP Consultant", "CRM Developer",
            "Blockchain Developer", "Web3 Developer", "IoT Engineer", "Embedded Systems Engineer",
            "Robotics Engineer", "AR/VR Developer", "GIS Developer", "Computer Hardware Engineer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "othtech_" + i, titles[i], "Technology & IT", true,
                "https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5",
                getEmojiForCareer(titles[i], "Technology & IT"),
                "Specialized technical role ensuring software quality, architecture, and innovation.",
                titles[i] + " delivers technical solutions, writes test automation, or manages complex IT projects.",
                "Testing, agile facilitation, technical documentation, architectural design.",
                "Bachelor's in CS, Engineering, or related technical field.",
                "Selenium, Java, Agile, System Design, Documentation",
                "Attention to Detail, Leadership, Communication",
                "Intermediate", "Rs. 80,000 - 380,000 / month",
                "High", "Steady", "Moderate",
                "Diverse career paths, strong demand across enterprises.",
                "Managing stakeholder expectations.",
                "QA / Analyst -> Senior Specialist -> Director of Technology",
                "Remote / Office",
                "1. Testing Fundamentals -> 2. Automation Tools -> 3. Agile/Scrum -> 4. Certification",
                "Software Developer, Product Manager, IT Consultant"
            ));
        }
    }

    private static void loadHealthcareCareers() {
        String[] titles = {
            "Doctor", "Dentist", "Nurse", "Pharmacist", "Physiotherapist",
            "Medical Laboratory Technician", "Radiology Technician", "Medical Assistant",
            "Dental Hygienist", "Paramedic", "Emergency Medical Technician", "Occupational Therapist",
            "Speech Therapist", "Nutritionist", "Veterinarian", "Veterinary Assistant"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "health_" + i, titles[i], "Healthcare", false,
                "https://images.unsplash.com/photo-1584515979956-d9f6e5d09982",
                getEmojiForCareer(titles[i], "Healthcare"),
                "Diagnoses, treats, and cares for patients to improve community health.",
                titles[i] + " provides expert medical care, administers treatments, and supports patient recovery.",
                "Patient consultations, medical charting, administering medication, emergency response.",
                "Medical Degree (MBBS, Nursing Diploma, PharmD, or equivalent license).",
                "Patient Care, Medical Terminology, Anatomy, Pharmacology",
                "Empathy, Resilience, Communication",
                "Advanced", "Rs. 80,000 - 600,000+ / month",
                "Extremely High", "Stable", "Advanced",
                "High social respect, noble profession, lifetime job security.",
                "High-stress environments, long shifts, emotional toll.",
                "General Practitioner -> Specialist Consultant -> Chief Medical Officer",
                "Hospital / Clinic",
                "1. Pre-Medical Education -> 2. Medical Degree / Nursing School -> 3. Residency -> 4. Licensing",
                "Pharmacist, Physiotherapist, Medical Researcher"
            ));
        }
    }

    private static void loadEngineeringTradesCareers() {
        String[] titles = {
            "Civil Engineer", "Mechanical Engineer", "Electrical Engineer", "Chemical Engineer",
            "Environmental Engineer", "Automotive Engineer", "Mechanical Technician", "Electrical Technician",
            "HVAC Technician", "Welder", "Plumber", "Electrician", "Carpenter", "Mason",
            "Machine Operator", "CNC Operator", "Auto Mechanic", "Motorcycle Mechanic", "Heavy Equipment Mechanic"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "trade_" + i, titles[i], "Skilled Trades", false,
                "https://images.unsplash.com/photo-1504307651254-35680f356dfd",
                getEmojiForCareer(titles[i], "Skilled Trades"),
                "Designs, builds, and maintains physical structures, machinery, and electrical systems.",
                titles[i] + " applies engineering principles or specialized hand skills to construct and repair physical assets.",
                "Blueprint reading, machinery repair, electrical wiring, welding, site inspection.",
                "Bachelor's in Engineering or Technical Trade Certification / Apprenticeship.",
                "Blueprints, Hand Tools, Safety Protocols, Mechanics",
                "Problem Solving, Manual Dexterity, Safety Focus",
                "Intermediate", "Rs. 60,000 - 300,000 / month",
                "High", "Steady", "Moderate",
                "Tangible results, high demand for skilled tradesmen.",
                "Physical labor, outdoor weather conditions.",
                "Apprentice -> Certified Technician / Engineer -> Site Supervisor -> Master Contractor",
                "Field / Workshop / Factory",
                "1. Trade School / Engineering Degree -> 2. Apprenticeship -> 3. Certification -> 4. Master License",
                "Construction Manager, Safety Officer, Mechanical Engineer"
            ));
        }
    }

    private static void loadConstructionCareers() {
        String[] titles = {
            "Construction Worker", "Site Supervisor", "Construction Manager", "Surveyor",
            "Architect", "Quantity Surveyor", "Crane Operator", "Heavy Equipment Operator",
            "Safety Officer", "Painter", "Tile Installer", "Roofer", "Steel Fixer", "Bricklayer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "const_" + i, titles[i], "Construction", false,
                "https://images.unsplash.com/photo-1541888946425-d0fbb18f522e",
                getEmojiForCareer(titles[i], "Construction"),
                "Executes building projects from architectural conception to structural completion.",
                titles[i] + " operates heavy machinery, supervises site safety, or performs skilled construction tasks.",
                "Site preparation, material handling, structural installation, safety compliance.",
                "High School Diploma, Trade Certification, or Architecture/Civil Degree.",
                "Safety Regulations, Heavy Equipment, Physical Stamina",
                "Teamwork, Leadership, Attention to Detail",
                "Entry-Level", "Rs. 50,000 - 250,000 / month",
                "High", "Stable", "Moderate",
                "Active outdoor work, immediate tangible accomplishments.",
                "Physically demanding, weather-dependent.",
                "Laborer -> Crew Leader -> Construction Superintendent -> Project Manager",
                "Construction Site",
                "1. Basic Training -> 2. Safety Certification -> 3. Field Experience -> 4. Management",
                "Civil Engineer, Safety Officer, Surveyor"
            ));
        }
    }

    private static void loadTransportationCareers() {
        String[] titles = {
            "Bus Driver", "Truck Driver", "Taxi Driver", "Delivery Driver",
            "Train Driver", "Train Operator", "Airline Pilot", "Flight Attendant",
            "Aircraft Mechanic", "Ship Captain", "Sailor", "Logistics Coordinator",
            "Dispatcher", "Warehouse Worker"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "trans_" + i, titles[i], "Transportation", false,
                "https://images.unsplash.com/photo-1519003722824-194d4455a60c",
                getEmojiForCareer(titles[i], "Transportation"),
                "Transports passengers and freight safely across road, rail, air, or sea.",
                titles[i] + " operates commercial vehicles or aircraft, managing schedules and cargo safety.",
                "Route navigation, vehicle inspection, passenger assistance, cargo loading.",
                "Commercial Driver's License (CDL), Pilot License, or High School Diploma.",
                "Navigation, Defensive Driving, Safety Protocols",
                "Time Management, Calmness, Reliability",
                "Intermediate", "Rs. 50,000 - 450,000 / month",
                "High", "Steady", "Entry-Level to Advanced",
                "Travel opportunities, independence on the road/air.",
                "Long hours away from home, irregular schedules.",
                "Driver -> Senior Operator -> Fleet Manager",
                "Vehicle / Cab / Cockpit / Port",
                "1. License / Certification -> 2. Safety Training -> 3. Commercial Experience -> 4. Senior Operator",
                "Logistics Coordinator, Fleet Manager, Dispatcher"
            ));
        }
    }

    private static void loadEducationCareers() {
        String[] titles = {
            "School Teacher", "College Teacher", "University Lecturer", "Professor",
            "Tutor", "Special Education Teacher", "School Counselor", "Education Coordinator",
            "Preschool Teacher", "Vocational Instructor"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "edu_" + i, titles[i], "Education", false,
                "https://images.unsplash.com/photo-1524178232363-1fb2b075b655",
                getEmojiForCareer(titles[i], "Education"),
                "Educates and mentors students across academic and vocational disciplines.",
                titles[i] + " prepares lesson plans, delivers lectures, grades assignments, and guides student development.",
                "Teaching classes, curriculum design, student evaluation, mentoring.",
                "Bachelor's/Master's Degree in Education or Subject Specialty (BEd/MEd).",
                "Public Speaking, Curriculum Design, Communication",
                "Patience, Empathy, Leadership",
                "Intermediate", "Rs. 50,000 - 250,000 / month",
                "High", "Stable", "Moderate",
                "Noble profession, shaping future generations, stable holidays.",
                "Administrative pressures, student behavioral management.",
                "Teacher -> Senior Teacher -> Department Head -> Principal",
                "School / College / University",
                "1. Bachelor's Degree -> 2. Teaching Certification / BEd -> 3. Classroom Experience -> 4. Master's / Principal",
                "School Counselor, Curriculum Developer, Education Administrator"
            ));
        }
    }

    private static void loadBusinessOfficeCareers() {
        String[] titles = {
            "Accountant", "Financial Analyst", "Sales Representative", "Sales Manager",
            "Marketing Manager", "HR Officer", "HR Manager", "Receptionist",
            "Office Administrator", "Customer Service Representative", "Business Development Officer",
            "Operations Manager", "Procurement Officer", "Purchasing Manager"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "biz_" + i, titles[i], "Business", false,
                "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40",
                getEmojiForCareer(titles[i], "Business"),
                "Manages financial records, sales, human resources, and daily business operations.",
                titles[i] + " handles corporate accounting, client relations, marketing campaigns, or administrative workflows.",
                "Bookkeeping, financial reporting, client negotiations, team coordination.",
                "Bachelor's in Business Administration, Accounting, Finance, or Economics.",
                "Excel, Accounting, Negotiation, Organization",
                "Communication, Persuasion, Leadership",
                "Intermediate", "Rs. 60,000 - 350,000 / month",
                "High", "Steady", "Moderate",
                "Professional corporate environment, wide applicability across industries.",
                "Target pressures in sales, tight closing deadlines in accounting.",
                "Executive -> Manager -> Director -> VP of Operations",
                "Office / Corporate",
                "1. Business Degree -> 2. Entry-Level Associate -> 3. Professional Certification (CA/CFA/PMP) -> 4. Director",
                "Financial Analyst, Operations Manager, Business Consultant"
            ));
        }
    }

    private static void loadHospitalityFoodCareers() {
        String[] titles = {
            "Chef", "Cook", "Baker", "Pastry Chef", "Waiter",
            "Restaurant Manager", "Hotel Manager", "Housekeeper", "Bartender",
            "Catering Manager", "Food Service Worker"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "hosp_" + i, titles[i], "Hospitality", false,
                "https://images.unsplash.com/photo-1556910103-1c02745aae4d",
                getEmojiForCareer(titles[i], "Hospitality"),
                "Provides exceptional culinary experiences and hospitality guest services.",
                titles[i] + " prepares high-quality dishes, manages restaurant staff, or ensures guest satisfaction.",
                "Food preparation, kitchen sanitation, guest greeting, inventory management.",
                "Culinary Arts Diploma, Hospitality Degree, or hands-on kitchen training.",
                "Culinary Techniques, Hygiene, Customer Service",
                "Multitasking, Grace Under Pressure, Teamwork",
                "Entry-Level to Intermediate", "Rs. 45,000 - 220,000 / month",
                "High", "Steady", "Moderate",
                "Creative culinary expression, vibrant social environment.",
                "Fast-paced, high pressure during peak hours, standing for long periods.",
                "Line Cook -> Sous Chef -> Executive Chef -> Restaurant Owner",
                "Kitchen / Restaurant / Hotel",
                "1. Culinary Training / Apprenticeship -> 2. Line Cook -> 3. Sous Chef -> 4. Executive Chef",
                "Restaurant Manager, Event Planner, Caterer"
            ));
        }
    }

    private static void loadAgricultureOutdoorCareers() {
        String[] titles = {
            "Farmer", "Agricultural Engineer", "Farm Manager", "Agricultural Technician",
            "Gardener", "Horticulturist", "Landscaper", "Forestry Worker",
            "Fisheries Worker", "Animal Care Worker", "Poultry Farm Worker"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "agri_" + i, titles[i], "Agriculture", false,
                "https://images.unsplash.com/photo-1500937386664-56d1dfef3854",
                getEmojiForCareer(titles[i], "Agriculture"),
                "Cultivates crops, manages livestock, and maintains natural landscapes.",
                titles[i] + " oversees farming operations, soil health, crop harvesting, or animal husbandry.",
                "Planting, harvesting, irrigation management, animal feeding, equipment operation.",
                "High School Diploma or Degree in Agriculture / Agronomy.",
                "Plant Care, Irrigation, Livestock Management",
                "Physical Endurance, Patience, Observation",
                "Entry-Level", "Rs. 40,000 - 200,000 / month",
                "Steady", "Stable", "Moderate",
                "Working outdoors in nature, producing essential food supplies.",
                "Physically demanding, weather-dependent income fluctuations.",
                "Farm Hand -> Farm Manager -> Agricultural Consultant",
                "Farm / Fields / Greenhouse",
                "1. Agricultural Training -> 2. Hands-on Farming -> 3. Farm Management -> 4. Agribusiness Owner",
                "Agricultural Engineer, Horticulturist, Farm Manager"
            ));
        }
    }

    private static void loadCreativeMediaCareers() {
        String[] titles = {
            "Photographer", "Videographer", "Journalist", "Writer", "Editor",
            "Fashion Designer", "Interior Designer", "Graphic Designer", "Illustrator",
            "Animator", "Film Producer", "Makeup Artist", "Hair Stylist"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "media_" + i, titles[i], "Creative & Media", false,
                "https://images.unsplash.com/photo-1492691527719-9d1e07e534b4",
                getEmojiForCareer(titles[i], "Creative & Media"),
                "Produces compelling visual, written, and artistic media content.",
                titles[i] + " captures photographs, writes articles, edits videos, or designs visual aesthetics.",
                "Content creation, video editing, photo retouching, client collaboration.",
                "Portfolio-driven or Degree in Fine Arts, Journalism, or Media Studies.",
                "Adobe Photoshop, Premiere Pro, Storytelling, Writing",
                "Creativity, Adaptability, Client Communication",
                "Intermediate", "Rs. 50,000 - 300,000 / month",
                "High", "Strong Growth", "Creative",
                "High creative freedom, portfolio showcase, freelance flexibility.",
                "Inconsistent freelance income streams, tight media deadlines.",
                "Junior Creator -> Senior Art Director -> Studio Head",
                "Studio / Field / Remote",
                "1. Creative Foundations -> 2. Software Mastery (Adobe/Figma) -> 3. Portfolio -> 4. Freelance/Agency",
                "Art Director, Graphic Designer, Video Producer"
            ));
        }
    }

    private static void loadPublicServiceCareers() {
        String[] titles = {
            "Police Officer", "Firefighter", "Security Guard", "Military Personnel",
            "Government Officer", "Lawyer", "Paralegal", "Social Worker",
            "Community Worker", "Real Estate Agent", "Insurance Agent", "Travel Agent",
            "Fitness Trainer", "Personal Trainer"
        };
        for (int i = 0; i < titles.length; i++) {
            careersList.add(new Career(
                "pub_" + i, titles[i], "Public Service", false,
                "https://images.unsplash.com/photo-1517048676732-d65bc937f952",
                getEmojiForCareer(titles[i], "Public Service"),
                "Protects public safety, administers legal/social services, or provides specialized agency support.",
                titles[i] + " enforces laws, fights fires, counsels clients, or assists with real estate/insurance transactions.",
                "Patrolling, legal research, client consultations, fitness coaching.",
                "Law Degree (LLB), Police/Military Academy, or Certification in Fitness/Social Work.",
                "Law Enforcement, Negotiation, Empathy, Fitness",
                "Courage, Integrity, Communication",
                "Advanced", "Rs. 50,000 - 350,000 / month",
                "High", "Stable", "Moderate to Advanced",
                "Serving the community, job security in public sectors.",
                "High danger in law enforcement/firefighting, emotional toll in social work.",
                "Officer / Associate -> Senior Officer -> Commander / Partner",
                "Field / Office / Gym / Court",
                "1. Relevant Education / Academy -> 2. Licensing / Certification -> 3. Field Service -> 4. Senior Leadership",
                "Social Worker, Lawyer, Government Consultant"
            ));
        }
    }

    public static List<Career> searchCareers(String query) {
        List<Career> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return getAllCareers();
        }
        String q = query.toLowerCase().trim();
        for (Career c : getAllCareers()) {
            if (c.getTitle().toLowerCase().contains(q) || c.getCategory().toLowerCase().contains(q) || c.getShortDescription().toLowerCase().contains(q) || c.getRequiredSkills().toLowerCase().contains(q)) {
                result.add(c);
            }
        }
        return result;
    }

    public static List<Career> filterCareers(String category, Boolean isComputer) {
        List<Career> result = new ArrayList<>();
        for (Career c : getAllCareers()) {
            boolean matchCat = (category == null || category.equals("All") || c.getCategory().equalsIgnoreCase(category));
            boolean matchComp = (isComputer == null || c.isComputer() == isComputer);
            if (matchCat && matchComp) {
                result.add(c);
            }
        }
        return result;
    }

    public static int calculateMatchScore(UserProfileEntity profile, Career career) {
        if (profile == null) return 75; // Default estimate
        int score = 60;
        String userSkills = profile.getSkills() != null ? profile.getSkills().toLowerCase() : "";
        String reqSkills = career.getRequiredSkills().toLowerCase();

        String[] skills = userSkills.split(",");
        int matchCount = 0;
        for (String s : skills) {
            if (!s.trim().isEmpty() && reqSkills.contains(s.trim())) {
                matchCount++;
            }
        }
        score += (matchCount * 8);

        if (profile.getPreferredRole() != null && career.getTitle().toLowerCase().contains(profile.getPreferredRole().toLowerCase())) {
            score += 20;
        }

        if (score > 98) score = 98;
        if (score < 45) score = 45;
        return score;
    }
}
