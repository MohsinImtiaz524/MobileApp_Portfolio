# Portfolio UI Refinement — Theme Guidelines

## 1. Scope and non-negotiable requirements

Analyze the existing portfolio and apply the following design guidelines to its current components. This is a UI refinement, not a complete redesign.

- Do not change, rewrite, add or remove any existing personal information, descriptions, skills, projects, technology tags, contact details, links or metadata content.
- Treat the current implemented content as the source of truth. Do not replace it with sample content from this document or the earlier `information.md`.
- Preserve existing functionality, navigation, routes, data structures, expandable skill/project descriptions and working animations.
- Keep all skills and projects visible without filters. Do not introduce project logos or project illustrations.
- Focus primarily on the global colour scheme and the Home page. Other panels should receive only the visual adjustments necessary for consistency.
- Retain the existing framework, component architecture and dependencies wherever possible.

## 2. Visual direction

Use a Forest Green, Warm Ivory and Amber visual identity. The portfolio should feel modern, mature, minimal and suitable for a full-stack developer building SaaS platforms and business applications.

Avoid the previous blue/purple theme, pure monochrome styling, excessive gradients, neon glows, heavy shadows, glassmorphism and unnecessary decorations.

Use generous but balanced spacing, clear visual hierarchy, restrained rounded corners and subtle borders. Colour should highlight important content rather than dominate every surface.

## 3. Global colour system

| Design token | Light mode | Dark mode |
| --- | --- | --- |
| Page background | `#F7F8F2` | `#101714` |
| Card / surface | `#FFFFFF` | `#1B2520` |
| Primary green | `#245C43` | `#86C89A` |
| Amber accent | `#B7791F` | `#E5B76B` |
| Primary text | `#182A21` | `#F1F5EC` |
| Secondary text | `#66756B` | `#A0B1A5` |
| Border | `#DCE4D9` | `#2C3931` |
| Soft green background | `#E6EEE3` | `#25372C` |
| Primary button background | `#245C43` | `#86C89A` |
| Primary button text | `#FFFFFF` | `#101714` |
| Secondary button border | `#DCE4D9` | `#425448` |

### Colour usage

- Primary green: main buttons, active navigation, links, important headings, icons and selected states.
- Amber: small highlights, location icons, project numbering if already appropriate, and secondary accents.
- Soft green: subtle backgrounds for existing tags, badges and selected navigation states.
- Use neutral surface colours for cards, dropdowns and menus.
- Use amber decoratively; for small text in light mode use a darker accessible amber such as `#925610` if necessary.
- Ensure readable contrast in both themes, including buttons, muted text, borders, focus states and disabled controls.
- Centralize colours using semantic CSS variables or the existing theme configuration. Replace obsolete hardcoded theme colours consistently across the application.
- Preserve meaningful status colours and recognizable technology icons where already present; do not introduce project logos.

## 4. Home page — primary redesign focus

Refine the existing Home panel without changing its content. Keep its existing overall structure where practical, but improve alignment, hierarchy and spacing.

- Give the current name the strongest visual emphasis with a large, bold heading.
- Use the existing professional title and key positioning text with primary green accents. Do not create new slogans or rewrite the introduction.
- Keep the current introduction readable, with a comfortable line length and secondary text colour.
- Present existing location information with a small amber accent or location icon, if appropriate.
- Style existing primary actions as solid green buttons and secondary actions as outlined buttons. Preserve all existing destinations and functionality.
- Present existing social/contact icons in compact, consistent controls with subtle hover effects. Do not add new links.
- If a profile image is already present, retain it and improve its presentation only as needed. Do not add a new image, logo or illustration.
- Keep the hero balanced and visually engaging without unnecessary statistics, badges, feature cards or duplicated information. Existing Home content may be rearranged, but not changed.
- Use responsive spacing and fluid heading sizes. On mobile, stack content naturally, maintain readable text and avoid horizontal overflow.

## 5. Navigation and other panels

### Navigation

- Retain the existing navigation structure, labels and routes.
- Use primary green for active states, with a subtle background or underline where appropriate.
- Make inactive links muted but readable. Refine spacing, alignment and hover states.
- Integrate the light/dark toggle into the existing navigation without unnecessarily changing its layout.

### Skills

- Keep all existing skills visible together, with no filters.
- Preserve every skill name, description and existing icon.
- Keep expandable descriptions and their current behaviour.
- Apply the new card backgrounds, border colours, text hierarchy and subtle hover/expanded states.

### Projects

- Display all existing projects together, with no filters.
- Preserve project names, descriptions, features, technologies, labels and links exactly as currently implemented.
- Keep the expandable description functionality. Style the expand/collapse indicator using primary green.
- Use clean, text-first project cards with subtle borders, consistent spacing and readable technology tags.
- Do not add project logos, banners, illustrations or decorative image placeholders.

### Contact and remaining components

- Preserve all existing contact information and functional links.
- Apply the same theme to contact cards, footer, tooltips, menus, inputs and interactive components wherever present.
- Do not restore removed fields, collaboration features, filters or copy-email controls.
- Avoid changing the layout of these panels unless needed to correct visual inconsistencies or responsiveness.

## 6. Light and dark mode functionality

- Support both themes across the complete portfolio.
- Use an accessible sun/moon toggle with an appropriate label and visible keyboard focus.
- On the first visit, use the device's preferred colour scheme.
- Persist the user's explicit theme choice in local storage and restore it on subsequent visits.
- If no explicit preference exists, follow changes to the system preference.
- Prevent flashing of the incorrect theme during initial loading. Use a framework-appropriate, hydration-safe approach if server rendering is involved.
- Keep the layout, dimensions, content and functionality consistent between modes.
- Use short, smooth colour transitions (approximately 150–250ms). Respect `prefers-reduced-motion` and preserve existing animations.
- Ensure dropdowns, mobile navigation, icons, links, cards and focus states work in both modes.

## 7. Typography and component styling

- Retain the current font family if it suits the design; do not add font dependencies unnecessarily.
- Improve the hierarchy between hero headings, section headings, descriptions and small labels using existing typography tools.
- Use consistent spacing, border radius and button sizes across components.
- Prefer subtle borders over heavy shadows. Keep hover effects restrained and avoid layout shifts.
- Maintain accessible touch targets, keyboard navigation and readable text on small screens.

## 8. Implementation and verification

1. Inspect the current implementation and identify the shared theme tokens, global styles, navigation and Home components.
2. Implement the global colour system and functional light/dark mode using the existing theme mechanism where possible.
3. Refine the Home page, preserving its exact content and working functionality.
4. Apply consistent styling to the remaining panels without rebuilding them.
5. Review the changes against the existing content and functionality to confirm that nothing was changed unintentionally.
6. Test both themes on desktop, tablet and mobile, including reload persistence, first-visit system preference, navigation, social links and expandable descriptions.
7. Run the project's available build, lint and type-check commands. Fix issues introduced by this refinement.

At the end, provide a concise summary of modified files, theme implementation, Home page refinements and verification results. Report any existing issues or limitations separately.

**Final instruction: Change only the UI and theme-related functionality. Preserve the current information and every existing working feature. Do not perform a complete redesign.**
