# Portfolio Update — Personal Information and Content

First, thoroughly analyze the existing portfolio project, including its folder structure, framework, components, data files, dependencies and existing functionality.

The objective of this phase is to replace the previous owner's information with my information and simplify the portfolio functionality.

**Do not redesign the overall UI, change the colour scheme, or modify existing animations at this stage. We will redesign the UI in a separate phase.**

## 1. Personal Information

Replace all existing personal information throughout the portfolio with the following:

- **Name:** Mohsin Imtiaz
- **Professional Title:** Full-Stack Developer | MERN Stack & SaaS Development
- **Education:** BS Software Engineering (Student)
- **Location:** Faisalabad, Pakistan
- **Email:** mohsinimtiaz524@gmail.com
- **WhatsApp:** +92 319 6820578
- **GitHub:** https://github.com/MohsinImtiaz524
- **LinkedIn Username:** MohsinImtiaz524

Use the following professional summary:

"I am a Software Engineering student and Full-Stack Developer focused on building scalable web applications, SaaS platforms, and business management systems. My work includes developing client-based solutions, retail management systems, healthcare applications, and AI-powered automation using modern web technologies."

## 2. Home Panel

Update the Home panel with:

- My name and professional title.
- Professional introduction.
- Focus on MERN Stack, full-stack development and SaaS platforms.
- Faisalabad, Pakistan.
- Relevant social and contact links.

Remove all information, images, statistics, achievements and references belonging to the previous portfolio owner. Use a placeholder for my profile picture if required.

Do not invent experience duration, client counts, project statistics or achievements.

## 3. Skills Panel

Display all relevant skills at the same time without category filters or filtering tabs.

Include the following skills where applicable:

**Frontend**
- HTML5
- CSS3
- JavaScript
- TypeScript
- React.js
- Next.js
- Tailwind CSS

**Backend**
- Node.js
- Express.js
- REST APIs
- FastAPI

**Databases**
- MongoDB
- PostgreSQL
- SQLite
- Prisma ORM

**AI and Automation**
- Retrieval-Augmented Generation (RAG)
- Pinecone Vector Database
- LLM Integration
- AI Agent Integration
- Voice Automation

**Development Tools**
- Git
- GitHub
- Postman
- VS Code

### Skills functionality

- Remove all skill filters and filtering controls.
- Display all skills in a single view.
- Add an expandable dropdown description to each skill card.
- Keep descriptions collapsed by default.
- When expanded, display a concise explanation of the technology and its relevance to my work.
- Do not add fake proficiency percentages or experience durations.
- Maintain responsiveness across desktop and mobile devices.

## 4. Projects Panel

Remove all previous owner's projects and replace them with the following five projects.

### Project 1 — Orbit OS

**Category:** SaaS Platform | Retail Management System  
**Project Type:** Client-Based Project

**Description:**  
A comprehensive business management platform designed to manage retail and restaurant operations through a centralized system. Orbit OS focuses on simplifying business workflows, managing multiple businesses and branches, and integrating business intelligence into daily operations.

**Key Features:**
- Retail management.
- Restaurant management.
- Inventory management.
- Order processing.
- Multi-business and multi-branch management.
- Centralized business operations.
- AI-powered business assistance where implemented.

### Project 2 — ZYRUS AI

**Category:** AI-Powered SaaS | Business Automation

**Description:**  
An AI-powered business automation platform designed to provide intelligent calling services and automated customer assistance for multiple businesses. The platform combines business-specific knowledge retrieval, conversational AI and operational automation.

**Key Features:**
- Automated calling services.
- Multi-tenant business management.
- Business-specific AI assistants.
- Retrieval-Augmented Generation (RAG).
- Business knowledge management.
- Appointment scheduling.
- Customer query handling.
- Voice-based AI interactions.

**Additional Technologies:**
- FastAPI
- PostgreSQL
- Pinecone
- RAG
- Groq
- LLM Integration
- Twilio

### Project 3 — E-Commerce Website

**Category:** Full-Stack Web Application | E-Commerce  
**Project Type:** Client-Based Project

**Description:**  
A full-stack e-commerce website developed for a client to provide an online shopping experience and streamline product and order management.

**Key Features:**
- Product catalog.
- Product management.
- Shopping cart.
- Order management.
- Customer-facing interface.
- Responsive design.

### Project 4 — Hospital Management System

**Category:** Healthcare Management | Full-Stack Application  
**Project Type:** Client-Based Project

**Description:**  
A LAN-based hospital management system designed to digitize hospital operations and manage healthcare records within a local network, allowing the system to operate without continuous internet access.

**Key Features:**
- Patient management.
- Healthcare record management.
- Hospital administration.
- Local network accessibility.
- Offline operation through a LAN.
- Centralized hospital information.

### Project 5 — Dental Clinic Management System

**Category:** Healthcare Management | Full-Stack Application  
**Project Type:** Client-Based Project

**Description:**  
A full-stack dental clinic management application developed for a client to simplify patient management, appointment scheduling and daily clinic operations.

**Key Features:**
- Patient registration.
- Appointment management.
- Patient records.
- Clinic administration.
- Digital record management.

### Project technologies and accuracy

My primary development focus is the MERN Stack and modern full-stack SaaS development, including React.js, Next.js, Node.js, Express.js, MongoDB and PostgreSQL.

Use project-specific technology tags where the technology is confirmed. Do not automatically assign every MERN technology to every project, particularly ZYRUS AI and the Hospital Management System.

Do not represent proposed or under-development features as completed functionality.

### Projects functionality

- Display all five projects simultaneously.
- Remove all project filters, categories used as filters and filtering tabs.
- Keep category labels and technology tags where useful.
- Add an expandable dropdown description to every project card.
- Keep descriptions collapsed by default.
- The expanded section should display the project overview, features and technologies.
- Highlight client-based projects with a subtle label.
- Remove previous owner's project screenshots and links.
- Do not invent GitHub repository links or live demonstration URLs.
- Hide unavailable project links until actual URLs are provided.

## 5. Contact and Social Information

Keep only the following contact options:

- Email
- WhatsApp
- GitHub
- LinkedIn
- Location

Remove the following completely from the portfolio:

- Instagram.
- X / Twitter.
- Personal website field.
- Collaboration section or collaboration status.
- Copy Email button.
- All previous owner's social media links.

Make the contact links functional:

- Email should use a mailto link.
- WhatsApp should link to https://wa.me/923196820578.
- GitHub should link to my profile.
- LinkedIn should link to my confirmed profile URL. Do not invent a different profile URL if the supplied username cannot be resolved.

## 6. Code Structure and Maintainability

- Centralize personal information, skills, projects and contact information in dedicated data or configuration files wherever appropriate.
- Avoid duplicating personal information across components.
- Preserve the existing framework and architecture.
- Reuse existing components wherever possible.
- Remove unused filtering logic, state, imports and components associated with removed features.
- Preserve working navigation, transitions, animations and responsiveness.
- Do not introduce unnecessary dependencies.
- Update page titles, metadata, SEO descriptions, footer information and other references to the previous owner.
- Check the entire project for remaining previous-owner information.

## 7. Final Instructions

- This phase is focused on content replacement and functionality simplification.
- Do not perform a complete UI redesign yet.
- Use professional, natural and concise English.
- Position my portfolio around Full-Stack Development, MERN Stack, SaaS platforms, client-based business solutions and AI automation.
- Ensure there are no broken links, missing imports, console errors or build errors.
- Run the available build, lint and type-check commands after implementation.
- Provide a concise report of modified files, removed functionality, completed changes and any information that still requires confirmation.

Complete the implementation using the existing project structure.