package com.mohsin.portfolio.data;

/**
 * Central description of the local portfolio database schema.
 *
 * <p>Every table maps to one content area of the portfolio so that the UI
 * never hardcodes data and the repository stays the only place that knows
 * about SQLite.</p>
 */
public final class PortfolioContract {

    private PortfolioContract() {
    }

    // ============================== Table names ==============================

    public static final String TABLE_PROFILE = "profile";
    public static final String TABLE_EDUCATION = "education";
    public static final String TABLE_PROJECTS = "projects";
    public static final String TABLE_PROJECT_TAGS = "project_tags";
    public static final String TABLE_PROJECT_HIGHLIGHTS = "project_highlights";
    public static final String TABLE_SKILL_GROUPS = "skill_groups";
    public static final String TABLE_SKILLS = "skills";
    public static final String TABLE_CONTACT_CHANNELS = "contact_channels";

    // ============================== Shared columns ==========================

    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_POSITION = "position";

    // ============================== profile =================================

    public static final String COLUMN_PROFILE_NAME = "name";
    public static final String COLUMN_PROFILE_INITIALS = "initials";
    public static final String COLUMN_PROFILE_HEADLINE = "headline";
    public static final String COLUMN_PROFILE_INTRO = "intro";
    public static final String COLUMN_PROFILE_HERO_LINE = "hero_line";
    public static final String COLUMN_PROFILE_AVAILABILITY = "availability";
    public static final String COLUMN_PROFILE_LOCATION = "location";
    public static final String COLUMN_PROFILE_WORKING_PREFERENCE = "working_preference";
    public static final String COLUMN_PROFILE_EMAIL = "email";
    public static final String COLUMN_PROFILE_PHONE = "phone";

    // ============================== education ==============================

    public static final String COLUMN_EDUCATION_DEGREE = "degree";
    public static final String COLUMN_EDUCATION_INSTITUTION = "institution";

    // ============================== projects ===============================

    public static final String COLUMN_PROJECT_NAME = "name";
    public static final String COLUMN_PROJECT_CATEGORY = "category";
    public static final String COLUMN_PROJECT_SUMMARY = "summary";
    public static final String COLUMN_PROJECT_ROLE = "role";
    public static final String COLUMN_PROJECT_ENGAGEMENT = "engagement";
    public static final String COLUMN_PROJECT_ORGANIZATION = "organization";
    public static final String COLUMN_PROJECT_MARKET = "market";
    public static final String COLUMN_PROJECT_PRIVATE = "is_private";
    public static final String COLUMN_PROJECT_FEATURED = "is_featured";
    public static final String COLUMN_PROJECT_COMPACT = "is_compact";
    public static final String COLUMN_PROJECT_OVERVIEW = "overview";
    public static final String COLUMN_PROJECT_PROBLEM = "problem";
    public static final String COLUMN_PROJECT_APPROACH = "approach";
    public static final String COLUMN_PROJECT_DETAIL_NOTE = "detail_note";
    public static final String COLUMN_PROJECT_LINK_KEY = "link_key";

    // ============================== project children =======================

    public static final String COLUMN_PROJECT_ID = "project_id";
    public static final String COLUMN_TAG = "tag";
    public static final String COLUMN_HIGHLIGHT = "text";

    // ============================== skills =================================

    public static final String COLUMN_GROUP_TITLE = "title";
    public static final String COLUMN_GROUP_DESCRIPTION = "description";
    public static final String COLUMN_GROUP_ID = "group_id";
    public static final String COLUMN_SKILL_NAME = "name";

    // ============================== contact ================================

    public static final String COLUMN_CHANNEL_TYPE = "type";
    public static final String COLUMN_CHANNEL_LABEL = "label";
    public static final String COLUMN_CHANNEL_VALUE = "value";
    public static final String COLUMN_CHANNEL_LINK_KEY = "link_key";
    public static final String COLUMN_CHANNEL_ICON = "icon_res";

}
