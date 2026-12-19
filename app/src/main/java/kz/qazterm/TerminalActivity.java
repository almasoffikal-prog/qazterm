package kz.qazterm;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class TerminalActivity extends Activity {
    private LinearLayout output;
    private EditText commandInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(3, 8, 5));
        getWindow().setNavigationBarColor(Color.rgb(3, 8, 5));
        getWindow().getDecorView().setSystemUiVisibility(0);
        buildTerminal();
        addLine("QAZTERM Terminal", true);
        addLine("Басты экрандағы сағат виджетінен ашылды.", false);
        addLine("Командалар: help, time, clear, exit", false);
    }

    private void buildTerminal() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(12));
        root.setBackgroundColor(Color.rgb(3, 8, 5));

        TextView title = new TextView(this);
        title.setText("QAZTERM");
        title.setTextColor(Color.rgb(0, 245, 138));
        title.setTextSize(23);
        title.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        title.setLetterSpacing(0.08f);
        root.addView(title, new LinearLayout.LayoutParams(-1, dp(42)));

        TextView subtitle = new TextView(this);
        subtitle.setText("TERMINAL  /  ANDROID");
        subtitle.setTextColor(Color.rgb(118, 145, 128));
        subtitle.setTextSize(11);
        subtitle.setTypeface(Typeface.MONOSPACE);
        root.addView(subtitle, new LinearLayout.LayoutParams(-1, dp(24)));

        ViewDivider divider = new ViewDivider(this);
        root.addView(divider, new LinearLayout.LayoutParams(-1, dp(1)));

        ScrollView scroll = new ScrollView(this);
        output = new LinearLayout(this);
        output.setOrientation(LinearLayout.VERTICAL);
        output.setPadding(0, dp(16), 0, dp(12));
        scroll.addView(output);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

        LinearLayout inputRow = new LinearLayout(this);
        inputRow.setGravity(Gravity.CENTER_VERTICAL);
        TextView prompt = new TextView(this);
        prompt.setText("qazterm $ ");
        prompt.setTextColor(Color.rgb(0, 245, 138));
        prompt.setTextSize(15);
        prompt.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        inputRow.addView(prompt);

        commandInput = new EditText(this);
        commandInput.setSingleLine(true);
        commandInput.setTextColor(Color.rgb(0, 245, 138));
        commandInput.setHintTextColor(Color.rgb(91, 110, 99));
        commandInput.setHint("команда");
        commandInput.setTextSize(15);
        commandInput.setTypeface(Typeface.MONOSPACE);
        commandInput.setPadding(dp(4), 0, dp(4), 0);
        commandInput.setBackgroundColor(Color.TRANSPARENT);
        commandInput.setImeOptions(EditorInfo.IME_ACTION_DONE);
        inputRow.addView(commandInput, new LinearLayout.LayoutParams(0, dp(52), 1f));
        root.addView(inputRow, new LinearLayout.LayoutParams(-1, dp(56)));

        commandInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_ACTION_GO) {
                runCommand();
                return true;
            }
            return false;
        });

        setContentView(root);
    }

    private void runCommand() {
        String command = commandInput.getText().toString().trim();
        commandInput.setText("");
        if (command.isEmpty()) return;
        addLine("qazterm $ " + command, false);
        String normalized = command.toLowerCase(Locale.ROOT);
        switch (normalized) {
            case "help":
            case "көмек":
                addLine("help — командалар тізімі", false);
                addLine("time — ағымдағы уақыт", false);
                addLine("clear — экранды тазалау", false);
                addLine("exit — терминалды жабу", false);
                break;
            case "time":
            case "уақыт":
                addLine(new SimpleDateFormat("HH:mm:ss  dd.MM.yyyy", Locale.getDefault()).format(new Date()), true);
                break;
            case "clear":
            case "тазалау":
                output.removeAllViews();
                break;
            case "exit":
            case "шығу":
                finish();
                break;
            default:
                addLine("Белгісіз команда. Көмек үшін help деп жазыңыз.", false);
        }
    }

    private void addLine(String text, boolean bright) {
        TextView line = new TextView(this);
        line.setText(text);
        line.setTextColor(bright ? Color.rgb(0, 245, 138) : Color.rgb(198, 215, 204));
        line.setTextSize(14);
        line.setTypeface(Typeface.MONOSPACE);
        line.setLineSpacing(dp(3), 1f);
        output.addView(line, new LinearLayout.LayoutParams(-1, -2));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private static final class ViewDivider extends TextView {
        ViewDivider(Activity activity) {
            super(activity);
            setBackgroundColor(Color.rgb(0, 130, 72));
        }
    }
}
