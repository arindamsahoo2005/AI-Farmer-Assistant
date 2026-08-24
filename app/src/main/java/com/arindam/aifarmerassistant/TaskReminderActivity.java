package com.arindam.aifarmerassistant;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.arindam.aifarmerassistant.notifications.ReminderScheduler;
import com.arindam.aifarmerassistant.notifications.TaskReminderStore;
import java.text.SimpleDateFormat;
import java.util.*;

public class TaskReminderActivity extends BaseActivity {
    private LinearLayout list; private TextInputEditText title,crop; private TextView selectedDate;
    private long selectedWhen=0;
    private final SimpleDateFormat fmt=new SimpleDateFormat("EEE, dd MMM yyyy • hh:mm a", Locale.getDefault());
    private static final int NOTIFICATION_PERMISSION_REQUEST = 9101;
    @Override protected void onCreate(@Nullable Bundle b){super.onCreate(b);setContentView(R.layout.activity_task_reminders);
        title=findViewById(R.id.reminderTitle); crop=findViewById(R.id.reminderCrop); selectedDate=findViewById(R.id.selectedDate); list=findViewById(R.id.reminderList);
        requestNotificationPermissionIfNeeded();
        findViewById(R.id.pickDateTime).setOnClickListener(v->pickDateTime());
        findViewById(R.id.addReminder).setOnClickListener(v->addReminder());
        render();
    }

    private void requestNotificationPermissionIfNeeded(){
        if(android.os.Build.VERSION.SDK_INT >= 33 &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFICATION_PERMISSION_REQUEST);
        }
    }

    private void pickDateTime(){Calendar now=Calendar.getInstance(); DatePickerDialog dp=new DatePickerDialog(this,(d,y,m,day)->{
        Calendar c=Calendar.getInstance(); c.set(y,m,day); TimePickerDialog tp=new TimePickerDialog(this,(tv,h,min)->{c.set(Calendar.HOUR_OF_DAY,h);c.set(Calendar.MINUTE,min);c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);selectedWhen=c.getTimeInMillis();selectedDate.setText(fmt.format(c.getTime()));},now.get(Calendar.HOUR_OF_DAY),now.get(Calendar.MINUTE),false);tp.show();},now.get(Calendar.YEAR),now.get(Calendar.MONTH),now.get(Calendar.DAY_OF_MONTH));dp.getDatePicker().setMinDate(System.currentTimeMillis());dp.show();}
    private void addReminder(){String t=title.getText()==null?"":title.getText().toString().trim(); if(t.isEmpty()){title.setError("Enter a task");return;} if(selectedWhen<=System.currentTimeMillis()){Toast.makeText(this,"Choose a future date and time",Toast.LENGTH_SHORT).show();return;} String id=TaskReminderStore.add(this,t,crop.getText()==null?"":crop.getText().toString().trim(),selectedWhen); ReminderScheduler.schedule(this,id,selectedWhen); title.setText("");crop.setText("");selectedWhen=0;selectedDate.setText("Choose date & time");Toast.makeText(this,"Reminder saved",Toast.LENGTH_SHORT).show();render();}
    private void render(){list.removeAllViews(); List<TaskReminderStore.Task> tasks=TaskReminderStore.all(this); if(tasks.isEmpty()){TextView e=new TextView(this);e.setText("No reminders yet. Add watering, spraying, fertilizer, harvesting or other farm tasks.");e.setTextColor(getColor(com.arindam.aifarmerassistant.R.color.app_text_secondary));e.setTextSize(16);e.setPadding(8,28,8,28);list.addView(e);return;} for(TaskReminderStore.Task t:tasks){MaterialCardView card=new MaterialCardView(this);card.setRadius(22);card.setCardBackgroundColor(getColor(R.color.app_surface));card.setUseCompatPadding(true); LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(20,18,20,18); TextView a=new TextView(this);a.setText("🌾 "+t.title);a.setTextColor(getColor(R.color.app_text_primary));a.setTextSize(18);a.setTypeface(null,1); TextView b=new TextView(this);b.setText((t.crop.isEmpty()?"":"Crop: "+t.crop+"\n")+fmt.format(new Date(t.when)));b.setTextColor(getColor(R.color.app_text_secondary));b.setTextSize(14);b.setPadding(0,8,0,10);Button del=new Button(this);del.setText("Delete");del.setOnClickListener(v->{ReminderScheduler.cancel(this,t.id);TaskReminderStore.remove(this,t.id);render();});box.addView(a);box.addView(b);box.addView(del);card.addView(box);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,0,0,14);list.addView(card,lp);} }
    @Override protected void onResume(){super.onResume();render();}
}
