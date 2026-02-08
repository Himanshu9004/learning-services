INSERT INTO businesses
(name, label, type, image_url, description, created_by, updated_by)
VALUES
-- 1. Academic (Type: EDUCATION)
('GLOBAL_ACADEMY_HUB', 'Academic', 'EDUCATION', 'https://cdn.example.com/edu-hub.jpg', 'Premium education and certification courses.', 'system_admin', 'system_admin'),

-- 2. Technology (Type: EDUCATION)
('NEXUS_TECH_SOLUTIONS', 'Technology', 'EDUCATION', 'https://cdn.example.com/nexus-tech.jpg', 'Enterprise software and cloud infrastructure.', 'system_admin', 'system_admin'),

-- 3. Finance (Type: EDUCATION)
('PRIME_CAPITAL_FINANCE', 'Finance', 'EDUCATION', 'https://cdn.example.com/prime-fin.jpg', 'Investment banking and wealth management.', 'system_admin', 'system_admin'),

-- 4. Job (Type: JOB_PORTAL)
('ELITE_CAREER_SEARCH', 'Job', 'JOB_PORTAL', 'https://cdn.example.com/elite-jobs.jpg', 'Recruitment portal for top-tier executives.', 'system_admin', 'system_admin'),

-- 5. Consultancy (Type: CONSULTANCY)
('STRATEGIX_CONSULTING_GROUP', 'Consultancy', 'CONSULTANCY', 'https://cdn.example.com/strategix.jpg', 'Business strategy and operational efficiency consulting.', 'system_admin', 'system_admin');



INSERT INTO categories (id, business_id, name, label, type, description, region, created_by, updated_by) VALUES
-- Business 1: GLOBAL_ACADEMY_HUB
(1, 1, 'K12_EDUCATION', 'K-12 Education', 'ACADEMIC', 'School curriculum (CBSE/ICSE)', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'UNIVERSITY_COURSES', 'University Subjects', 'ACADEMIC', 'Engineering and Arts streams', 'IND', 'system_admin', 'system_admin'),

-- Business 2: NEXUS_TECH_SOLUTIONS
(3, 2, 'SOFTWARE_DEVELOPMENT', 'Software Development', 'TECHNICAL', 'Core programming skills', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'CLOUD_COMPUTING', 'Cloud & DevOps', 'TECHNICAL', 'Infrastructure and deployment', 'IND', 'system_admin', 'system_admin'),

-- Business 3: PRIME_CAPITAL_FINANCE
(5, 3, 'INVESTMENT_BANKING', 'Investment Banking', 'FINANCE', 'Corporate finance and valuation', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'PERSONAL_FINANCE', 'Personal Finance', 'FINANCE', 'Savings and tax planning', 'IND', 'system_admin', 'system_admin'),

-- Business 4: ELITE_CAREER_SEARCH
(7, 4, 'INTERVIEW_PREP', 'Interview Preparation', 'CAREER', 'Placement training', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'PROFESSIONAL_SKILLS', 'Professional Skills', 'CAREER', 'Corporate readiness', 'IND', 'system_admin', 'system_admin'),

-- Business 5: STRATEGIX_CONSULTING_GROUP
(9, 5, 'BUSINESS_STRATEGY', 'Business Strategy', 'MANAGEMENT', 'MBA and Executive education', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'STARTUP_GROWTH', 'Startup Growth', 'MANAGEMENT', 'Entrepreneurship modules', 'IND', 'system_admin', 'system_admin');


INSERT INTO sub_categories (category_id, business_id, name, label, description, region, created_by, updated_by) VALUES
-- Cat 1: K12_EDUCATION
(1, 1, 'MATHEMATICS', 'Mathematics', 'NCERT Math syllabus', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'PHYSICS', 'Physics', 'Core Physics concepts', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'CHEMISTRY', 'Chemistry', 'Organic and Inorganic', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'BIOLOGY', 'Biology', 'Botany and Zoology', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'ENGLISH_LITERATURE', 'English', 'Prose and Poetry', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'HINDI_VYAKARAN', 'Hindi', 'Literature and Grammar', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'HISTORY_INDIA', 'History', 'Indian Independence movement', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'GEOGRAPHY', 'Geography', 'Indian terrain and climate', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'COMPUTER_SCIENCE_K12', 'CS Basics', 'Python for schools', 'IND', 'system_admin', 'system_admin'),
(1, 1, 'EVS', 'Environmental Science', 'Ecology and conservation', 'IND', 'system_admin', 'system_admin'),

-- Cat 2: UNIVERSITY_COURSES
(2, 1, 'ENGINEERING_MATH', 'Engg Mathematics', 'Matrices and Calculus', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'DIGITAL_ELECTRONICS', 'Digital Electronics', 'Logic gates and circuits', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'INDIAN_CONSTITUTION', 'Constitution', 'Polity and rights', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'MICROECONOMICS', 'Microeconomics', 'Demand and supply curves', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'BUSINESS_LAW', 'Business Law', 'Contracts and Companies Act', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'SOCIOLOGY_INDIAN', 'Indian Sociology', 'Caste and class structure', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'DATA_STRUCTURES_C', 'DSA in C', 'Arrays, Lists, Trees', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'ORGANIC_CHEM_ADV', 'Adv Chemistry', 'Hydrocarbons', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'PSYCHOLOGY_GEN', 'General Psychology', 'Behavioral science', 'IND', 'system_admin', 'system_admin'),
(2, 1, 'FINANCIAL_ACCOUNTING', 'Accounting', 'Balance sheets and P&L', 'IND', 'system_admin', 'system_admin'),

-- Cat 3: SOFTWARE_DEVELOPMENT
(3, 2, 'JAVA_FULLSTACK', 'Java Fullstack', 'Spring Boot & React', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'MERN_STACK', 'MERN Stack', 'Mongo, Express, React, Node', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'PYTHON_DATA_SCIENCE', 'Python DS', 'Pandas and NumPy', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'ANGULAR_DEV', 'Angular', 'TypeScript framework', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'DOTNET_CORE', '.NET Core', 'C# Microservices', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'FLUTTER_MOBILE', 'Flutter', 'Cross-platform apps', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'GOLANG_BACKEND', 'Go Lang', 'High concurrency backend', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'RUST_SYSTEMS', 'Rust', 'Memory safe programming', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'ANDROID_NATIVE', 'Android Kotlin', 'Native mobile dev', 'IND', 'system_admin', 'system_admin'),
(3, 2, 'IOS_SWIFT', 'iOS Swift', 'Apple ecosystem dev', 'IND', 'system_admin', 'system_admin'),

-- Cat 4: CLOUD_COMPUTING
(4, 2, 'AWS_SOLUTIONS_ARCH', 'AWS Architect', 'EC2, S3, RDS', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'AZURE_ADMIN', 'Azure Admin', 'VMs and Active Directory', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'GCP_ENGINEER', 'GCP Engineer', 'BigQuery and Compute Engine', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'DOCKER_MASTERY', 'Docker', 'Containerization', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'KUBERNETES_CKA', 'Kubernetes', 'Orchestration (CKA)', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'TERRAFORM_IAC', 'Terraform', 'Infra as Code', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'JENKINS_PIPELINES', 'Jenkins', 'CI/CD Automation', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'LINUX_SHELL', 'Linux Shell', 'Bash scripting', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'ANSIBLE_CONFIG', 'Ansible', 'Configuration management', 'IND', 'system_admin', 'system_admin'),
(4, 2, 'PROMETHEUS_GRAFANA', 'Monitoring', 'Metrics and Dashboards', 'IND', 'system_admin', 'system_admin'),

-- Cat 5: INVESTMENT_BANKING
(5, 3, 'FINANCIAL_MODELING', 'Fin Modeling', 'Excel and VBA', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'VALUATION_METHODS', 'Valuation', 'DCF and Comps', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'MERGERS_ACQUISITIONS', 'M&A', 'Deal lifecycle', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'EQUITY_RESEARCH', 'Equity Research', 'Stock analysis reports', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'FIXED_INCOME', 'Fixed Income', 'Bonds and Yields', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'DERIVATIVES', 'Derivatives', 'Options and Futures', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'RISK_MGMT_FRM', 'Risk Mgmt', 'Market and Credit Risk', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'PORTFOLIO_MGMT', 'Portfolio Mgmt', 'Asset allocation', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'LBO_MODELING', 'LBO', 'Leveraged Buyouts', 'IND', 'system_admin', 'system_admin'),
(5, 3, 'FOREX_MARKETS', 'Forex', 'Currency trading', 'IND', 'system_admin', 'system_admin'),

-- Cat 6: PERSONAL_FINANCE
(6, 3, 'INCOME_TAX_INDIA', 'Income Tax', 'ITR Filing and 80C', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'MUTUAL_FUNDS', 'Mutual Funds', 'SIP and Lumpsum', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'INSURANCE_PLANNING', 'Insurance', 'Term and Health plans', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'STOCK_TRADING_BASIC', 'Stock Trading', 'Technical Analysis', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'RETIREMENT_NPS', 'Retirement', 'NPS and PF', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'CRYPTOCURRENCY', 'Crypto', 'Blockchain assets', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'REAL_ESTATE_INDIA', 'Real Estate', 'Property investment', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'GOLD_INVESTMENT', 'Gold', 'SGB and Digital Gold', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'DEBT_MGMT', 'Debt Free', 'Loan repayment strategies', 'IND', 'system_admin', 'system_admin'),
(6, 3, 'CREDIT_SCORES', 'CIBIL Score', 'Improving credit health', 'IND', 'system_admin', 'system_admin'),

-- Cat 7: INTERVIEW_PREP
(7, 4, 'DSA_LEETCODE', 'DSA & CP', 'Competitive Programming', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'SYSTEM_DESIGN_HLD', 'HLD', 'High Level Design', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'SYSTEM_DESIGN_LLD', 'LLD', 'Object Oriented Design', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'HR_QUESTIONS', 'HR Rounds', 'Behavioral questions', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'SQL_INTERVIEW', 'SQL Prep', 'Complex queries', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'PUZZLES_LOGIC', 'Puzzles', 'Brain teasers', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'RESUME_REVIEW', 'Resume', 'ATS friendly formats', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'MOCK_INTERVIEW_TECH', 'Tech Mock', 'Live coding practice', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'APTITUDE_QUANT', 'Quant Aptitude', 'Speed math', 'IND', 'system_admin', 'system_admin'),
(7, 4, 'APTITUDE_VERBAL', 'Verbal', 'Reading comprehension', 'IND', 'system_admin', 'system_admin'),

-- Cat 8: PROFESSIONAL_SKILLS
(8, 4, 'BUSINESS_ENGLISH', 'Business English', 'Corporate communication', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'EMAIL_ETIQUETTE', 'Email Writing', 'Formal correspondence', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'PRESENTATION_SKILLS', 'Presentations', 'PowerPoint mastery', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'LEADERSHIP_101', 'Leadership', 'Team management', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'TIME_MGMT_PRO', 'Time Mgmt', 'Pomodoro and Deep Work', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'NEGOTIATION', 'Negotiation', 'Salary and Deal making', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'CONFLICT_RESOLUTION', 'Conflict Mgmt', 'Workplace harmony', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'NETWORKING', 'Networking', 'LinkedIn growth', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'AGILE_SCRUM', 'Agile', 'Scrum master basics', 'IND', 'system_admin', 'system_admin'),
(8, 4, 'EXCEL_ADVANCED', 'Adv Excel', 'Pivot tables and VLOOKUP', 'IND', 'system_admin', 'system_admin'),

-- Cat 9: BUSINESS_STRATEGY
(9, 5, 'DIGITAL_MARKETING', 'Digital Mktg', 'SEO and SEM', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'BRAND_MGMT', 'Brand Mgmt', 'Brand positioning', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'SUPPLY_CHAIN', 'Supply Chain', 'Logistics optimization', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'DATA_ANALYTICS_BIZ', 'Business Analytics', 'Tableau and PowerBI', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'STRATEGIC_PLANNING', 'Strategic Planning', 'SWOT and PESTLE', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'CHANGE_MGMT', 'Change Mgmt', 'Org transformation', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'OPERATIONS_MGMT', 'Operations', 'Lean Six Sigma', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'CORPORATE_GOV', 'Governance', 'Ethics and Boards', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'SALES_STRATEGY_B2B', 'B2B Sales', 'Enterprise sales cycles', 'IND', 'system_admin', 'system_admin'),
(9, 5, 'PROJECT_MGMT_PMP', 'PMP Prep', 'PMBOK guide', 'IND', 'system_admin', 'system_admin'),

-- Cat 10: STARTUP_GROWTH
(10, 5, 'IDEA_VALIDATION', 'Validation', 'MVP testing', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'FUNDRAISING_SEED', 'Fundraising', 'Pitch decks and VCs', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'PRODUCT_DESIGN_UIUX', 'UI/UX Design', 'Figma basics', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'GROWTH_HACKING', 'Growth Hacking', 'Viral marketing', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'STARTUP_LEGAL_IND', 'Legal India', 'Registration and GST', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'HIRING_TALENT', 'Hiring', 'Building founding team', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'UNIT_ECONOMICS', 'Unit Economics', 'CAC and LTV', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'GO_TO_MARKET', 'GTM Strategy', 'Launch planning', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'NO_CODE_TOOLS', 'No-Code', 'Bubble and Webflow', 'IND', 'system_admin', 'system_admin'),
(10, 5, 'EXIT_STRATEGY', 'Exits', 'IPO and Acquisition', 'IND', 'system_admin', 'system_admin');


INSERT INTO sub_category_details (sub_category_id, name, label, description, params, region, created_by, updated_by) VALUES

-- K12 (IDs 1-10)
(1, 'MATH_SYLLABUS_DET', 'Complete Syllabus', 'Covers Algebra, Geometry', '{"board": "CBSE", "class": "10"}', 'IND', 'system_admin', 'system_admin'),
(2, 'PHYSICS_LAB_MANUAL', 'Lab Manual', 'Practical experiments', '{"equipment": "standard", "safety": "high"}', 'IND', 'system_admin', 'system_admin'),
(3, 'CHEM_REACTIONS', 'Reaction Library', 'Periodic table deep dive', '{"type": "organic", "difficulty": "medium"}', 'IND', 'system_admin', 'system_admin'),
(4, 'BIO_DIAGRAMS', 'Diagrams', 'Anatomy charts', '{"focus": "human_body", "color": "full"}', 'IND', 'system_admin', 'system_admin'),
(5, 'ENG_POETS', 'Poetry', 'Wordsworth to Frost', '{"era": "modern", "lang": "en-UK"}', 'IND', 'system_admin', 'system_admin'),
(6, 'HINDI_GRAMMAR_ADV', 'Vyakaran', 'Sandhi and Samas', '{"script": "devanagari", "level": "adv"}', 'IND', 'system_admin', 'system_admin'),
(7, 'HIST_TIMELINE', 'Timeline', '1857 to 1947', '{"focus": "independence", "region": "south_asia"}', 'IND', 'system_admin', 'system_admin'),
(8, 'GEO_MAPS', 'Map Work', 'Topography', '{"scale": "1:50000", "type": "physical"}', 'IND', 'system_admin', 'system_admin'),
(9, 'CS_PYTHON_INTRO', 'Python Intro', 'Loops and Lists', '{"version": "3.9", "ide": "idle"}', 'IND', 'system_admin', 'system_admin'),
(10, 'EVS_PROJECTS', 'Eco Projects', 'Sustainability', '{"field_work": "required", "group_size": "4"}', 'IND', 'system_admin', 'system_admin'),

-- University (IDs 11-20)
(11, 'ENGG_MATH_VECTORS', 'Vector Calculus', '3D Geometry', '{"semester": "1", "branch": "common"}', 'IND', 'system_admin', 'system_admin'),
(12, 'DE_LOGIC_GATES', 'Logic Families', 'TTL and CMOS', '{"lab_req": "true", "kit": "breadboard"}', 'IND', 'system_admin', 'system_admin'),
(13, 'CONST_ARTICLES', 'Articles', 'Fundamental Rights', '{"amendments": "latest", "case_law": "included"}', 'IND', 'system_admin', 'system_admin'),
(14, 'MICRO_CURVES', 'Market Structures', 'Oligopoly', '{"graphing": "heavy", "model": "classical"}', 'IND', 'system_admin', 'system_admin'),
(15, 'LAW_CONTRACTS', 'Indian Contract Act', 'Sections 1-75', '{"year": "1872", "jurisdiction": "India"}', 'IND', 'system_admin', 'system_admin'),
(16, 'SOC_CASTE', 'Social Stratification', 'Caste Dynamics', '{"theorists": ["Srinivas", "Ghurye"]}', 'IND', 'system_admin', 'system_admin'),
(17, 'DSA_POINTERS', 'Pointers in C', 'Memory Management', '{"memory_safe": "false", "complexity": "O(n)"}', 'IND', 'system_admin', 'system_admin'),
(18, 'CHEM_REAGENTS', 'Reagents', 'Grignard', '{"toxicity": "high", "handling": "fume_hood"}', 'IND', 'system_admin', 'system_admin'),
(19, 'PSYCH_FREUD', 'Psychoanalysis', 'Id Ego Superego', '{"school": "psychodynamic", "criticism": "included"}', 'IND', 'system_admin', 'system_admin'),
(20, 'ACC_BALANCE_SHEET', 'Final Accounts', 'Tally Integration', '{"standard": "IndAS", "tool": "TallyPrime"}', 'IND', 'system_admin', 'system_admin'),

-- Software Dev (IDs 21-30)
(21, 'JAVA_JDK17', 'Java 17 Features', 'Records and Sealed Classes', '{"lts": "true", "vendor": "Oracle"}', 'IND', 'system_admin', 'system_admin'),
(22, 'MERN_DEPLOY', 'Deployment', 'Vercel and Atlas', '{"env": "production", "ssl": "enabled"}', 'IND', 'system_admin', 'system_admin'),
(23, 'PY_PANDAS', 'Pandas Dataframes', 'Data Cleaning', '{"library": "pandas", "format": "csv/json"}', 'IND', 'system_admin', 'system_admin'),
(24, 'ANG_RXJS', 'RxJS', 'Observables', '{"pattern": "reactive", "version": "7+"}', 'IND', 'system_admin', 'system_admin'),
(25, 'DOTNET_LINQ', 'LINQ', 'Query Syntax', '{"db": "sql_server", "orm": "entity_framework"}', 'IND', 'system_admin', 'system_admin'),
(26, 'FLUTTER_WIDGETS', 'Widget Tree', 'Stateful vs Stateless', '{"lang": "dart", "rendering": "skia"}', 'IND', 'system_admin', 'system_admin'),
(27, 'GO_GOROUTINES', 'Concurrency', 'Channels', '{"threads": "lightweight", "scheduler": "GMP"}', 'IND', 'system_admin', 'system_admin'),
(28, 'RUST_OWNERSHIP', 'Ownership', 'Borrow Checker', '{"safety": "compile_time", "gc": "none"}', 'IND', 'system_admin', 'system_admin'),
(29, 'ANDROID_JETPACK', 'Jetpack Compose', 'UI Toolkit', '{"xml": "deprecated", "style": "declarative"}', 'IND', 'system_admin', 'system_admin'),
(30, 'IOS_SWIFTUI', 'SwiftUI', 'Canvas Preview', '{"xcode": "14+", "target": "ios16"}', 'IND', 'system_admin', 'system_admin'),

-- Cloud (IDs 31-40)
(31, 'AWS_EC2', 'Compute', 'Instances types', '{"region": "ap-south-1", "tier": "free"}', 'IND', 'system_admin', 'system_admin'),
(32, 'AZURE_AD', 'Identity', 'SSO and MFA', '{"protocol": "OIDC", "sync": "AD Connect"}', 'IND', 'system_admin', 'system_admin'),
(33, 'GCP_BIGQUERY', 'Data Warehousing', 'SQL Analytics', '{"storage": "columnar", "pricing": "on-demand"}', 'IND', 'system_admin', 'system_admin'),
(34, 'DOCKER_COMPOSE', 'Compose', 'Multi-container', '{"format": "yaml", "network": "bridge"}', 'IND', 'system_admin', 'system_admin'),
(35, 'K8S_PODS', 'Pod Lifecycle', 'Init Containers', '{"cri": "containerd", "manifest": "yaml"}', 'IND', 'system_admin', 'system_admin'),
(36, 'TF_MODULES', 'Modules', 'Reusability', '{"provider": "aws", "state": "s3_backend"}', 'IND', 'system_admin', 'system_admin'),
(37, 'JENKINS_GROOVY', 'Pipelines', 'Jenkinsfile', '{"syntax": "declarative", "scm": "git"}', 'IND', 'system_admin', 'system_admin'),
(38, 'LINUX_PERMISSIONS', 'Permissions', 'Chmod Chown', '{"user": "root", "security": "pam"}', 'IND', 'system_admin', 'system_admin'),
(39, 'ANSIBLE_PLAYBOOKS', 'Playbooks', 'Automation', '{"inventory": "hosts.ini", "idempotent": "true"}', 'IND', 'system_admin', 'system_admin'),
(40, 'GRAFANA_DASH', 'Visualization', 'Panels', '{"datasource": "prometheus", "alerts": "slack"}', 'IND', 'system_admin', 'system_admin'),

-- Investment Banking (IDs 41-50)
(41, 'EXCEL_SHORTCUTS', 'Shortcuts', 'Speed without mouse', '{"platform": "windows", "focus": "efficiency"}', 'IND', 'system_admin', 'system_admin'),
(42, 'VALUATION_DCF', 'DCF Model', 'WACC Calculation', '{"terminal_value": "gordon_growth", "beta": "levered"}', 'IND', 'system_admin', 'system_admin'),
(43, 'MA_SYNERGIES', 'Synergies', 'Cost vs Revenue', '{"integration": "post_merger", "risk": "culture"}', 'IND', 'system_admin', 'system_admin'),
(44, 'EQ_REPORT', 'Report Writing', 'Buy/Sell Ratings', '{"audience": "investors", "format": "pdf"}', 'IND', 'system_admin', 'system_admin'),
(45, 'BOND_YIELD', 'Yield Curve', 'Inverted Curve', '{"duration": "macaulay", "convexity": "positive"}', 'IND', 'system_admin', 'system_admin'),
(46, 'DERIV_OPTIONS', 'Greeks', 'Delta Gamma Theta', '{"model": "black_scholes", "strategy": "hedging"}', 'IND', 'system_admin', 'system_admin'),
(47, 'VAR_CALC', 'Value at Risk', 'Monte Carlo', '{"confidence": "99%", "horizon": "1_day"}', 'IND', 'system_admin', 'system_admin'),
(48, 'PORTFOLIO_ALPHA', 'Alpha Beta', 'CAPM Model', '{"benchmark": "nifty50", "diversification": "high"}', 'IND', 'system_admin', 'system_admin'),
(49, 'LBO_DEBT', 'Debt Schedule', 'Tranches', '{"seniority": "secured", "covenants": "strict"}', 'IND', 'system_admin', 'system_admin'),
(50, 'FOREX_PAIRS', 'Major Pairs', 'USD/INR', '{"volatility": "med", "session": "overlap"}', 'IND', 'system_admin', 'system_admin'),

-- Personal Finance (IDs 51-60)
(51, 'ITR_FILING', 'ITR-1', 'Salaried Filing', '{"portal": "incometax.gov.in", "form": "16"}', 'IND', 'system_admin', 'system_admin'),
(52, 'MF_TYPES', 'Direct vs Regular', 'Expense Ratio', '{"category": "equity", "lock_in": "none"}', 'IND', 'system_admin', 'system_admin'),
(53, 'INS_TERM', 'Term Life', 'Pure Risk Cover', '{"riders": "critical_illness", "age_limit": "65"}', 'IND', 'system_admin', 'system_admin'),
(54, 'CANDLESTICKS', 'Patterns', 'Doji and Hammer', '{"timeframe": "daily", "indicator": "rsi"}', 'IND', 'system_admin', 'system_admin'),
(55, 'NPS_TIERS', 'Tier I vs II', 'Asset Classes E-C-G', '{"regulator": "PFRDA", "tax_benefit": "80CCD"}', 'IND', 'system_admin', 'system_admin'),
(56, 'CRYPTO_WALLET', 'Wallets', 'Hot vs Cold', '{"security": "seed_phrase", "chain": "eth"}', 'IND', 'system_admin', 'system_admin'),
(57, 'RE_YIELD', 'Rental Yield', 'Commercial vs Residential', '{"location": "metro", "roi": "3-5%"}', 'IND', 'system_admin', 'system_admin'),
(58, 'GOLD_SGB', 'Sovereign Bond', 'RBI Issue', '{"lock_in": "8_years", "interest": "2.5%"}', 'IND', 'system_admin', 'system_admin'),
(59, 'SNOWBALL', 'Debt Snowball', 'Paying smallest first', '{"psychology": "wins", "math": "suboptimal"}', 'IND', 'system_admin', 'system_admin'),
(60, 'CIBIL_REPORT', 'Report Analysis', 'Dispute Resolution', '{"range": "300-900", "impact": "high"}', 'IND', 'system_admin', 'system_admin'),

-- Interview Prep (IDs 61-70)
(61, 'LC_ARRAYS', 'Array Patterns', 'Sliding Window', '{"difficulty": "medium", "lang": "java"}', 'IND', 'system_admin', 'system_admin'),
(62, 'HLD_SCALING', 'Scaling', 'Load Balancers', '{"tier": "web", "availability": "99.99"}', 'IND', 'system_admin', 'system_admin'),
(63, 'LLD_PATTERNS', 'Design Patterns', 'Factory and Singleton', '{"principle": "SOLID", "uml": "class_diagram"}', 'IND', 'system_admin', 'system_admin'),
(64, 'HR_STRENGTH', 'Strengths/Weakness', 'Sample Answers', '{"tone": "humble", "strategy": "honest"}', 'IND', 'system_admin', 'system_admin'),
(65, 'SQL_JOINS', 'Joins', 'Inner vs Outer', '{"db": "postgres", "optimization": "indexes"}', 'IND', 'system_admin', 'system_admin'),
(66, 'LOGIC_RIVER', 'River Crossing', 'Standard Puzzle', '{"type": "lateral", "solution": "step_by_step"}', 'IND', 'system_admin', 'system_admin'),
(67, 'RESUME_ATS', 'Keywords', 'Action Verbs', '{"font": "sans-serif", "cols": "single"}', 'IND', 'system_admin', 'system_admin'),
(68, 'MOCK_WHITEBOARD', 'Whiteboarding', 'Communication', '{"tool": "excalidraw", "time": "45min"}', 'IND', 'system_admin', 'system_admin'),
(69, 'QUANT_TSD', 'Time Speed Dist', 'Trains and Boats', '{"formula": "d=s*t", "trick": "relative_speed"}', 'IND', 'system_admin', 'system_admin'),
(70, 'VERBAL_RC', 'Comprehension', 'Inference', '{"speed": "wpm", "vocab": "gre_level"}', 'IND', 'system_admin', 'system_admin'),

-- Prof Skills (IDs 71-80)
(71, 'BIZ_EMAIL', 'Formal Email', 'Subject Lines', '{"cc_bcc": "rules", "sign_off": "regards"}', 'IND', 'system_admin', 'system_admin'),
(72, 'EMAIL_COLD', 'Cold Outreach', 'Networking', '{"hook": "value_prop", "cta": "meeting"}', 'IND', 'system_admin', 'system_admin'),
(73, 'PPT_VISUALS', 'Visual Aids', 'Graphs vs Tables', '{"rule": "10-20-30", "animation": "minimal"}', 'IND', 'system_admin', 'system_admin'),
(74, 'LEAD_DELEGATE', 'Delegation', 'Trust building', '{"matrix": "eisenhower", "feedback": "loop"}', 'IND', 'system_admin', 'system_admin'),
(75, 'POMODORO', 'Focus Timer', '25-5 Intervals', '{"app": "focus_to_do", "break": "short"}', 'IND', 'system_admin', 'system_admin'),
(76, 'NEG_BATNA', 'BATNA', 'Best Alternative', '{"leverage": "assessment", "style": "win-win"}', 'IND', 'system_admin', 'system_admin'),
(77, 'CONFLICT_LIST', 'Listening', 'Active Listening', '{"technique": "mirroring", "empathy": "high"}', 'IND', 'system_admin', 'system_admin'),
(78, 'LINKEDIN_BIO', 'Headline', 'Keywords', '{"banner": "custom", "url": "vanity"}', 'IND', 'system_admin', 'system_admin'),
(79, 'SCRUM_STANDUP', 'Daily Standup', 'Update Format', '{"questions": "3", "limit": "15min"}', 'IND', 'system_admin', 'system_admin'),
(80, 'XLS_VLOOKUP', 'Lookups', 'VLOOKUP vs XLOOKUP', '{"error": "#N/A", "match": "exact"}', 'IND', 'system_admin', 'system_admin'),

-- Strategy (IDs 81-90)
(81, 'SEO_ONPAGE', 'On-Page SEO', 'Meta Tags', '{"tool": "ahrefs", "metric": "traffic"}', 'IND', 'system_admin', 'system_admin'),
(82, 'BRAND_ARCH', 'Brand Architecture', 'House of Brands', '{"equity": "measurement", "loyalty": "nps"}', 'IND', 'system_admin', 'system_admin'),
(83, 'SCM_JIT', 'Just in Time', 'Toyota Model', '{"inventory": "zero", "waste": "muda"}', 'IND', 'system_admin', 'system_admin'),
(84, 'BI_DASHBOARD', 'KPI Dashboard', 'Real-time Data', '{"refresh": "daily", "access": "role_based"}', 'IND', 'system_admin', 'system_admin'),
(85, 'SWOT_ANALYSIS', 'SWOT', 'Internal External', '{"quadrant": "4", "action": "strategic"}', 'IND', 'system_admin', 'system_admin'),
(86, 'KOTTER_MODEL', '8 Steps', 'Change Process', '{"urgency": "create", "vision": "communicate"}', 'IND', 'system_admin', 'system_admin'),
(87, 'SIX_SIGMA', 'DMAIC', 'Quality Control', '{"belt": "green", "defect": "3.4ppm"}', 'IND', 'system_admin', 'system_admin'),
(88, 'ESG_REPORTING', 'Sustainability', 'Carbon Footprint', '{"framework": "GRI", "scope": "1_2_3"}', 'IND', 'system_admin', 'system_admin'),
(89, 'SALES_FUNNEL', 'Pipeline', 'Prospecting to Close', '{"crm": "salesforce", "stage": "negotiation"}', 'IND', 'system_admin', 'system_admin'),
(90, 'PMP_PROCESS', 'Process Groups', 'Initiating to Closing', '{"knowledge_areas": "10", "exam": "mcq"}', 'IND', 'system_admin', 'system_admin'),

-- Startup (IDs 91-100)
(91, 'MVP_BUILD', 'Prototype', 'Minimum Viable', '{"fidelity": "low", "cost": "minimal"}', 'IND', 'system_admin', 'system_admin'),
(92, 'PITCH_SLIDES', 'The Deck', 'Storytelling', '{"slides": "10-12", "focus": "problem_solution"}', 'IND', 'system_admin', 'system_admin'),
(93, 'FIGMA_WIRE', 'Wireframing', 'Layouts', '{"components": "auto_layout", "collaboration": "real_time"}', 'IND', 'system_admin', 'system_admin'),
(94, 'VIRAL_LOOPS', 'Referrals', 'K-Factor', '{"incentive": "double_sided", "share": "easy"}', 'IND', 'system_admin', 'system_admin'),
(95, 'GST_REG', 'GST India', 'Compliance', '{"turnover": "20L", "filing": "monthly"}', 'IND', 'system_admin', 'system_admin'),
(96, 'EQUITY_SPLIT', 'Co-founder Split', 'Vesting', '{"cliff": "1_year", "period": "4_years"}', 'IND', 'system_admin', 'system_admin'),
(97, 'LTV_CAC', 'LTV:CAC Ratio', 'Health Metric', '{"ideal": "3:1", "payback": "12_months"}', 'IND', 'system_admin', 'system_admin'),
(98, 'LAUNCH_DAY', 'Product Hunt', 'Community', '{"asset": "video", "timing": "12am_pst"}', 'IND', 'system_admin', 'system_admin'),
(99, 'BUBBLE_APP', 'Web App', 'Database Logic', '{"workflow": "visual", "hosting": "cloud"}', 'IND', 'system_admin', 'system_admin'),
(100, 'IPO_DRHP', 'DRHP Filing', 'SEBI Norms', '{"bankers": "underwriters", "roadshow": "global"}', 'IND', 'system_admin', 'system_admin');