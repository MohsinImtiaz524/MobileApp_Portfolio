package com.mohsin.portfolio.data;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.mohsin.portfolio.models.ContactChannel;
import com.mohsin.portfolio.models.EducationEntry;
import com.mohsin.portfolio.models.Profile;

import java.util.ArrayList;
import java.util.List;

/**
 * Data access for identity, education and contact channels.
 */
public class ContentDao {

    private final PortfolioDatabase database;

    public ContentDao(PortfolioDatabase database) {
        this.database = database;
    }

    /** @return the stored profile, or {@code null} when the row is missing. */
    public Profile findProfile() {
        SQLiteDatabase db = database.getReadableDatabase();
        Cursor cursor = db.query(PortfolioContract.TABLE_PROFILE, null, null, null,
                null, null, null, "1");
        Profile profile = null;
        try {
            if (cursor.moveToFirst()) {
                profile = new Profile(
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_NAME),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_INITIALS),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_HEADLINE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_INTRO),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_HERO_LINE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_AVAILABILITY),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_LOCATION),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_WORKING_PREFERENCE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_EMAIL),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_PHONE));
            }
        } finally {
            cursor.close();
        }
        return profile;
    }

    public List<EducationEntry> findEducation() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<EducationEntry> entries = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_EDUCATION, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                entries.add(new EducationEntry(
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EDUCATION_DEGREE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EDUCATION_INSTITUTION)));
            }
        } finally {
            cursor.close();
        }
        return entries;
    }

    public List<ContactChannel> findContactChannels() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<ContactChannel> channels = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_CONTACT_CHANNELS, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                channels.add(new ContactChannel(
                        cursor.getLong(cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID)),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_TYPE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_LABEL),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_VALUE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_LINK_KEY),
                        ProjectDao.getInt(cursor, PortfolioContract.COLUMN_CHANNEL_ICON)));
            }
        } finally {
            cursor.close();
        }
        return channels;
    }
}
