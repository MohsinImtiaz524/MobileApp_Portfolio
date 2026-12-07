package com.mohsin.portfolio.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.mohsin.portfolio.R;
import com.mohsin.portfolio.models.ContactChannel;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

/** Identity comes from strings.xml; projects and individual skills from assets/portfolio.json. */
final class PortfolioSeeder {
    private PortfolioSeeder() { }
    static void seed(Context context, SQLiteDatabase db) {
        db.beginTransaction();
        try (InputStream input = context.getAssets().open("portfolio.json")) {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            JSONObject content = new JSONObject(output.toString(StandardCharsets.UTF_8.name()));
            seedProfile(context, db);
            seedEducation(context, db);
            JSONArray projects = content.getJSONArray("projects");
            for (int i = 0; i < projects.length(); i++) {
                JSONObject project = projects.getJSONObject(i);
                ContentValues values = new ContentValues();
                values.put("name", project.getString("name"));
                values.put("category", project.getString("category"));
                values.put("summary", project.getString("overview"));
                values.put("overview", project.getString("overview"));
                values.put("engagement", project.getString("engagement"));
                values.put("is_featured", project.getBoolean("featured") ? 1 : 0);
                values.put("position", i);
                long id = db.insertOrThrow(PortfolioContract.TABLE_PROJECTS, null, values);
                seedChildren(db, PortfolioContract.TABLE_PROJECT_TAGS, "tag", id, project.getJSONArray("technologies"));
                seedChildren(db, PortfolioContract.TABLE_PROJECT_HIGHLIGHTS, "text", id, project.getJSONArray("features"));
            }
            JSONArray skills = content.getJSONArray("skills");
            for (int i = 0; i < skills.length(); i++) {
                JSONObject skill = skills.getJSONObject(i);
                ContentValues values = new ContentValues();
                values.put("title", skill.getString("name"));
                values.put("description", skill.getString("description"));
                values.put("position", i);
                long id = db.insertOrThrow(PortfolioContract.TABLE_SKILL_GROUPS, null, values);
                ContentValues category = new ContentValues();
                category.put("group_id", id);
                category.put("name", skill.getString("category"));
                category.put("position", 0);
                db.insertOrThrow(PortfolioContract.TABLE_SKILLS, null, category);
            }
            insertChannel(context, db, ContactChannel.TYPE_EMAIL, R.string.contact_channel_email, R.string.profile_email, "", R.drawable.ic_mail, 0);
            insertChannel(context, db, ContactChannel.TYPE_WHATSAPP, R.string.contact_channel_phone, R.string.profile_phone, "link_whatsapp", R.drawable.ic_phone, 1);
            insertChannel(context, db, ContactChannel.TYPE_PROFILE, R.string.contact_channel_github, R.string.contact_channel_value_github, "link_github_profile", R.drawable.ic_code, 2);
            insertChannel(context, db, ContactChannel.TYPE_PROFILE, R.string.contact_channel_linkedin, R.string.contact_channel_value_linkedin, "link_linkedin_profile", R.drawable.ic_work, 3);
            insertChannel(context, db, ContactChannel.TYPE_LOCATION, R.string.contact_channel_location, R.string.profile_location, "", R.drawable.ic_location, 4);
            db.setTransactionSuccessful();
        } catch (Exception error) {
            throw new IllegalStateException("Unable to seed portfolio content", error);
        } finally {
            db.endTransaction();
        }
    }
    private static void seedChildren(SQLiteDatabase db, String table, String column, long id, JSONArray items) throws org.json.JSONException {
        for (int i = 0; i < items.length(); i++) {
            ContentValues value = new ContentValues();
            value.put("project_id", id);
            value.put(column, items.getString(i));
            value.put("position", i);
            db.insertOrThrow(table, null, value);
        }
    }
    private static void seedProfile(Context context, SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_PROFILE_NAME, context.getString(R.string.profile_name));
        values.put(PortfolioContract.COLUMN_PROFILE_INITIALS, context.getString(R.string.profile_initials));
        values.put(PortfolioContract.COLUMN_PROFILE_HEADLINE, context.getString(R.string.profile_headline));
        values.put(PortfolioContract.COLUMN_PROFILE_INTRO, context.getString(R.string.profile_intro));
        values.put(PortfolioContract.COLUMN_PROFILE_HERO_LINE, context.getString(R.string.profile_hero_line));
        values.put(PortfolioContract.COLUMN_PROFILE_AVAILABILITY, context.getString(R.string.profile_availability));
        values.put(PortfolioContract.COLUMN_PROFILE_LOCATION, context.getString(R.string.profile_location));
        values.put(PortfolioContract.COLUMN_PROFILE_WORKING_PREFERENCE, context.getString(R.string.profile_working_preference));
        values.put(PortfolioContract.COLUMN_PROFILE_EMAIL, context.getString(R.string.profile_email));
        values.put(PortfolioContract.COLUMN_PROFILE_PHONE, context.getString(R.string.profile_phone));
        db.insert(PortfolioContract.TABLE_PROFILE, null, values);
    }

    private static void seedEducation(Context context, SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_EDUCATION_DEGREE, context.getString(R.string.about_education_degree));
        values.put(PortfolioContract.COLUMN_EDUCATION_INSTITUTION, context.getString(R.string.about_education_institution));
        values.put(PortfolioContract.COLUMN_POSITION, 0);
        db.insert(PortfolioContract.TABLE_EDUCATION, null, values);
    }

    private static void insertChannel(Context context, SQLiteDatabase db, String type, int labelRes,
                                      int valueRes, String linkKey, int iconRes, int position) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_CHANNEL_TYPE, type);
        values.put(PortfolioContract.COLUMN_CHANNEL_LABEL, context.getString(labelRes));
        values.put(PortfolioContract.COLUMN_CHANNEL_VALUE, context.getString(valueRes));
        values.put(PortfolioContract.COLUMN_CHANNEL_LINK_KEY, linkKey);
        values.put(PortfolioContract.COLUMN_CHANNEL_ICON, iconRes);
        values.put(PortfolioContract.COLUMN_POSITION, position);
        db.insert(PortfolioContract.TABLE_CONTACT_CHANNELS, null, values);
    }

}
