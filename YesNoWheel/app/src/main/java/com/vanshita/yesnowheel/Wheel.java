package com.vanshita.yesnowheel;

import android.content.Context;
import android.graphics.*;

/** Draws the whole widget face: ivory card, wheel, pointer and message. */
final class Wheel {
    static final int SIZE = 360;
    private static final int PINK = 0xFFF6BBCB, WHITE = 0xFFFFFDFD, INK = 0xFF3B2A31;
    private static Typeface font;

    private static Typeface font(Context c) {
        if (font == null) {
            try { font = Typeface.createFromAsset(c.getAssets(), "AmaticSC-Bold.ttf"); }
            catch (RuntimeException e) { font = Typeface.create("sans-serif-condensed", Typeface.BOLD); }
        }
        return font;
    }

    static Bitmap draw(Context c, float angle, String message) {
        Bitmap bitmap = Bitmap.createBitmap(SIZE, SIZE, Bitmap.Config.ARGB_8888);
        Canvas v = new Canvas(bitmap);
        v.scale(SIZE / 400f, SIZE / 400f);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setColor(0xFFF0EEE7);
        v.drawRoundRect(0, 0, 400, 400, 52, 52, p);

        float s = 150f / 97f;
        v.save();
        v.translate(200 - 100 * s, 184 - 100 * s);
        v.scale(s, s);

        v.save();
        v.rotate(angle, 100, 100);
        p.setColor(PINK);
        v.drawCircle(100, 100, 97, p);
        p.setTypeface(font(c));
        p.setTextSize(16);
        p.setLetterSpacing(0.05f);
        for (int i = 0; i < 16; i++) {
            v.save();
            v.rotate(i * 22.5f, 100, 100);
            if (i % 2 == 0) {
                p.setColor(WHITE);
                v.drawArc(17, 17, 183, 183, -101.25f, 22.5f, true, p);
            }
            // text starts at the rim and runs towards the centre
            v.rotate(90, 95, 21);
            p.setColor(INK);
            v.drawText(i % 2 == 0 ? "YES" : "NO", 95, 21, p);
            v.restore();
        }
        p.setColor(WHITE);
        for (int i = 0; i < 32; i++) {
            double a = Math.toRadians(i * 11.25 + 5.625);
            v.drawCircle((float) (100 + 90 * Math.sin(a)), (float) (100 - 90 * Math.cos(a)), 3, p);
        }
        v.restore();

        p.setColor(WHITE);
        v.drawCircle(100, 100, 26, p);
        p.setColor(INK);
        for (int i = 0; i < 40; i++) {
            double a = Math.toRadians(i * 9);
            v.drawCircle((float) (100 + 23 * Math.sin(a)), (float) (100 - 23 * Math.cos(a)), 0.6f, p);
        }
        Path heart = new Path();
        heart.moveTo(100, 113);
        heart.cubicTo(88, 105, 84, 98, 86, 92);
        heart.cubicTo(89, 84, 97, 85, 100, 91);
        heart.cubicTo(103, 85, 111, 84, 114, 92);
        heart.cubicTo(116, 98, 112, 105, 100, 113);
        p.setColor(PINK);
        v.drawPath(heart, p);
        p.setColor(INK);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        v.drawPath(heart, p);
        p.setStyle(Paint.Style.FILL);
        v.restore();

        Path pointer = new Path();
        pointer.moveTo(182, 22);
        pointer.lineTo(218, 22);
        pointer.lineTo(200, 62);
        pointer.close();
        v.drawPath(pointer, p);

        p.setTextSize(36);
        p.setTextAlign(Paint.Align.CENTER);
        v.drawText(message, 200, 380, p);
        return bitmap;
    }
}
