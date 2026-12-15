package com.google.android.apps.ai.llmwidgets.backup;

import android.app.backup.BackupAgentHelper;
import android.app.backup.BackupDataInput;
import android.app.backup.BackupDataOutput;
import android.app.backup.BackupManager;
import android.app.backup.BackupRestoreEventLogger;
import android.content.Context;
import android.os.ParcelFileDescriptor;
import defpackage.bhe;
import defpackage.gli;
import defpackage.glk;
import defpackage.glm;
import defpackage.mdx;
import defpackage.mfd;
import defpackage.mhp;
import defpackage.msq;
import defpackage.msx;
import defpackage.mta;
import defpackage.pfy;
import defpackage.pio;
import defpackage.pit;
import defpackage.pla;
import defpackage.plb;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class LlmWidgetBackupAgent extends BackupAgentHelper {
    private static final mta a = mta.h("com/google/android/apps/ai/llmwidgets/backup/LlmWidgetBackupAgent");

    private final glm a() {
        try {
            Context applicationContext = getApplicationContext();
            if (applicationContext != null) {
                return ((glk) mhp.aa(applicationContext, glk.class)).B();
            }
            return null;
        } catch (IllegalStateException e) {
            e.getMessage();
            return null;
        } catch (Exception e2) {
            ((msx) ((msx) a.c()).h(e2).i("com/google/android/apps/ai/llmwidgets/backup/LlmWidgetBackupAgent", "getBackupDelegate", 103, "LlmWidgetBackupAgent.kt")).r("Failed to get LlmWidgetsBackupEntryPoint");
            return null;
        }
    }

    private static final void b(BackupDataInput backupDataInput, File file) {
        int dataSize = backupDataInput.getDataSize();
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                int i = 0;
                while (i < dataSize) {
                    int readEntityData = backupDataInput.readEntityData(bArr, 0, Math.min(8192, dataSize - i));
                    if (readEntityData <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, readEntityData);
                    i += readEntityData;
                }
                pfy.A(fileOutputStream, null);
                file.getPath();
            } finally {
            }
        } catch (IOException e) {
            ((msx) ((msx) a.b()).h(e).i("com/google/android/apps/ai/llmwidgets/backup/LlmWidgetBackupAgent", "stageDataToFile", 88, "LlmWidgetBackupAgent.kt")).t("Failed to write restored payload to staging file: %s", file.getPath());
        }
    }

    @Override // android.app.backup.BackupAgentHelper, android.app.backup.BackupAgent
    public final void onBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) {
        glm a2 = a();
        if (a2 != null) {
            mdx e = ((mfd) a2.d).e("LlmWidgetBackupAgent:onBackup", 8);
            try {
                pla.d(pit.a, new bhe(a2, backupDataOutput, (pio) null, 17));
                pfy.A(e, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    pfy.A(e, th);
                    throw th2;
                }
            }
        }
    }

    @Override // android.app.backup.BackupAgent
    public final void onCreate() {
        super.onCreate();
        glm a2 = a();
        if (a2 != null) {
            try {
                BackupRestoreEventLogger backupRestoreEventLogger = new BackupManager(this).getBackupRestoreEventLogger(this);
                backupRestoreEventLogger.getClass();
                ((gli) a2.b).c = backupRestoreEventLogger;
            } catch (Exception e) {
                ((msx) ((msx) ((msq) a2.f).c()).h(e).i("com/google/android/apps/ai/llmwidgets/backup/impl/LlmWidgetBackupDelegateImpl", "onCreate", 48, "LlmWidgetBackupDelegateImpl.kt")).r("Failed to initialize BackupRestoreEventLogger in BackupAgent");
            }
        }
    }

    @Override // android.app.backup.BackupAgentHelper, android.app.backup.BackupAgent
    public final void onRestore(BackupDataInput backupDataInput, int i, ParcelFileDescriptor parcelFileDescriptor) {
        File file = new File(getFilesDir(), "staged_restored_account_map.pb");
        File file2 = new File(getFilesDir(), "staged_restored_widgets.pb");
        while (backupDataInput != null && backupDataInput.readNextHeader()) {
            String key = backupDataInput.getKey();
            if (plb.d(key, "WIDGET_ACCOUNT_MAP")) {
                b(backupDataInput, file);
            } else if (plb.d(key, "WIDGET_INFO_PROTO_MAP")) {
                b(backupDataInput, file2);
            } else {
                ((msx) a.c().i("com/google/android/apps/ai/llmwidgets/backup/LlmWidgetBackupAgent", "onRestore", 61, "LlmWidgetBackupAgent.kt")).t("Unknown backup key encountered: %s", key);
                backupDataInput.skipEntityData();
            }
        }
    }
}
