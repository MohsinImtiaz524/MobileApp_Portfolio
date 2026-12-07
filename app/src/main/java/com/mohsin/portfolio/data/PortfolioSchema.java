package com.mohsin.portfolio.data;

import android.database.sqlite.SQLiteDatabase;

/**
 * Creates and drops the portfolio schema.
 *
 * <p>Projects and skill cards keep their repeating children in separate tables
 * with explicit display ordering.</p>
 */
final class PortfolioSchema {

    private PortfolioSchema() {
    }

    static void create(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROFILE + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROFILE_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_INITIALS + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_HEADLINE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_INTRO + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_HERO_LINE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_AVAILABILITY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_LOCATION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_WORKING_PREFERENCE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_EMAIL + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_PHONE + " TEXT NOT NULL)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_EDUCATION + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_EDUCATION_DEGREE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_EDUCATION_INSTITUTION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECTS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROJECT_CATEGORY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROJECT_SUMMARY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROJECT_ROLE + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_ENGAGEMENT + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_ORGANIZATION + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_MARKET + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_PRIVATE + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_PROJECT_FEATURED + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_PROJECT_COMPACT + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_PROJECT_OVERVIEW + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_PROBLEM + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_APPROACH + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_DETAIL_NOTE + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_LINK_KEY + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECT_TAGS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_TAG + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_PROJECT_ID + ") REFERENCES "
                + PortfolioContract.TABLE_PROJECTS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECT_HIGHLIGHTS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_HIGHLIGHT + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_PROJECT_ID + ") REFERENCES "
                + PortfolioContract.TABLE_PROJECTS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_SKILL_GROUPS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_GROUP_TITLE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_GROUP_DESCRIPTION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_SKILLS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_GROUP_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_SKILL_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_GROUP_ID + ") REFERENCES "
                + PortfolioContract.TABLE_SKILL_GROUPS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_CONTACT_CHANNELS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_CHANNEL_TYPE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_CHANNEL_LABEL + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_CHANNEL_VALUE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_CHANNEL_LINK_KEY + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_CHANNEL_ICON + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE INDEX idx_project_tags_project ON "
                + PortfolioContract.TABLE_PROJECT_TAGS + "(" + PortfolioContract.COLUMN_PROJECT_ID + ")");
        db.execSQL("CREATE INDEX idx_skills_group ON "
                + PortfolioContract.TABLE_SKILLS + "(" + PortfolioContract.COLUMN_GROUP_ID + ")");
    }

    static void drop(SQLiteDatabase db) {
        // Child tables must be dropped before their parents with foreign keys enabled.
        String[] tables = { "project_filters", "project_tags", "project_highlights",
                "skills", "experience_highlights", "experience_technologies", "service_deliverables",
                "profile", "quick_facts", "professional_values", "education", "approach_principles",
                "projects", "skill_groups", "experiences", "services", "testimonials", "contact_channels" };
        for (String table : tables) db.execSQL("DROP TABLE IF EXISTS " + table);
    }
}
