package kz.qazterm;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class TerminalActivity extends Activity {
    private static final int COLOR_BACKGROUND = Color.rgb(5, 11, 8);
    private static final int COLOR_ACCENT = Color.rgb(0, 232, 126);
    private static final int COLOR_TEXT = Color.rgb(218, 231, 222);
    private static final int COLOR_MUTED = Color.rgb(116, 142, 124);

    private LinearLayout output;
    private EditText commandInput;
    private ScrollView outputScroll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(COLOR_BACKGROUND);
        getWindow().setNavigationBarColor(COLOR_BACKGROUND);
        getWindow().getDecorView().setSystemUiVisibility(0);

        buildTerminal();
        addLine("QAZTERM session started", true);
        addLine("Басты экрандағы сағатты басып терминал ашылды.", false);
        addLine("Командалар: help, time, clear, exit", false);
    }

    private void buildTerminal() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(18), dp(20), dp(12));
        root.setBackgroundColor(COLOR_BACKGROUND);

        // Compact brand header and local-session status.
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        LinearLayout brand = new LinearLayout(this);
        brand.setGravity(Gravity.CENTER_VERTICAL);

        View brandDot = new View(this);
        brandDot.setBackground(rounded(COLOR_ACCENT, COLOR_ACCENT, 0, 8));
        brand.addView(brandDot, new LinearLayout.LayoutParams(dp(8), dp(8)));

        TextView brandName = new TextView(this);
        brandName.setText("QAZTERM");
        brandName.setTextColor(COLOR_TEXT);
        brandName.setTextSize(16);
        brandName.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        brandName.setLetterSpacing(0.12f);
        LinearLayout.LayoutParams brandNameParams =
                new LinearLayout.LayoutParams(-2, -2);
        brandNameParams.leftMargin = dp(10);
        brand.addView(brandName, brandNameParams);

        TextView status = new TextView(this);
        status.setText("●  READY");
        status.setTextColor(Color.rgb(143, 222, 170));
        status.setTextSize(9);
        status.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        status.setLetterSpacing(0.05f);
        status.setPadding(dp(11), dp(7), dp(11), dp(7));
        status.setBackground(rounded(
                Color.rgb(13, 31, 21),
                Color.rgb(35, 77, 49),
                1,
                18
        ));

        header.addView(brand, new LinearLayout.LayoutParams(0, dp(42), 1f));
        header.addView(status, new LinearLayout.LayoutParams(-2, -2));
        root.addView(header, new LinearLayout.LayoutParams(-1, dp(42)));

        // Screen title and a short explanation of the current session.
        TextView eyebrow = new TextView(this);
        eyebrow.setText("COMMAND LINE  /  LOCAL SESSION");
        eyebrow.setTextColor(COLOR_MUTED);
        eyebrow.setTextSize(9);
        eyebrow.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        eyebrow.setLetterSpacing(0.11f);
        LinearLayout.LayoutParams eyebrowParams =
                new LinearLayout.LayoutParams(-1, -2);
        eyebrowParams.topMargin = dp(22);
        root.addView(eyebrow, eyebrowParams);

        TextView heading = new TextView(this);
        heading.setText("Терминал");
        heading.setTextColor(Color.rgb(242, 248, 244));
        heading.setTextSize(25);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        LinearLayout.LayoutParams headingParams =
                new LinearLayout.LayoutParams(-1, -2);
        headingParams.topMargin = dp(5);
        root.addView(heading, headingParams);

        TextView description = new TextView(this);
        description.setText("Жергілікті командаларды енгізіңіз");
        description.setTextColor(COLOR_MUTED);
        description.setTextSize(12);
        LinearLayout.LayoutParams descriptionParams =
                new LinearLayout.LayoutParams(-1, -2);
        descriptionParams.topMargin = dp(3);
        descriptionParams.bottomMargin = dp(17);
        root.addView(description, descriptionParams);

        // Console heading.
        LinearLayout consoleHeader = new LinearLayout(this);
        consoleHeader.setGravity(Gravity.CENTER_VERTICAL);

        TextView consoleLabel = new TextView(this);
        consoleLabel.setText("ШЫҒЫС");
        consoleLabel.setTextColor(Color.rgb(154, 181, 163));
        consoleLabel.setTextSize(10);
        consoleLabel.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        consoleLabel.setLetterSpacing(0.1f);

        TextView sessionLabel = new TextView(this);
        sessionLabel.setText("SESSION 01");
        sessionLabel.setTextColor(Color.rgb(79, 111, 91));
        sessionLabel.setTextSize(9);
        sessionLabel.setTypeface(Typeface.MONOSPACE);

        consoleHeader.addView(consoleLabel, new LinearLayout.LayoutParams(0, -2, 1f));
        consoleHeader.addView(sessionLabel, new LinearLayout.LayoutParams(-2, -2));
        root.addView(consoleHeader, new LinearLayout.LayoutParams(-1, dp(25)));

        // Scrollable output panel takes the remaining screen height.
        outputScroll = new ScrollView(this);
        outputScroll.setFillViewport(true);
        outputScroll.setVerticalScrollBarEnabled(false);
        outputScroll.setClipToPadding(false);
        outputScroll.setBackground(rounded(
                Color.rgb(8, 17, 12),
                Color.rgb(28, 55, 38),
                1,
                16
        ));

        output = new LinearLayout(this);
        output.setOrientation(LinearLayout.VERTICAL);
        output.setPadding(dp(15), dp(15), dp(15), dp(8));
        outputScroll.addView(output, new ScrollView.LayoutParams(-1, -2));

        LinearLayout.LayoutParams consoleParams =
                new LinearLayout.LayoutParams(-1, 0, 1f);
        root.addView(outputScroll, consoleParams);

        // Rounded command bar with a dedicated send target.
        LinearLayout inputRow = new LinearLayout(this);
        inputRow.setGravity(Gravity.CENTER_VERTICAL);
        inputRow.setPadding(dp(13), dp(5), dp(6), dp(5));
        inputRow.setBackground(rounded(
                Color.rgb(11, 25, 17),
                Color.rgb(39, 78, 53),
                1,
                15
        ));

        TextView prompt = new TextView(this);
        prompt.setText("›");
        prompt.setTextColor(COLOR_ACCENT);
        prompt.setTextSize(23);
        prompt.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        inputRow.addView(prompt, new LinearLayout.LayoutParams(-2, -2));

        commandInput = new EditText(this);
        commandInput.setSingleLine(true);
        commandInput.setTextColor(COLOR_TEXT);
        commandInput.setHintTextColor(Color.rgb(92, 116, 100));
        commandInput.setHint("команда енгізіңіз");
        commandInput.setTextSize(14);
        commandInput.setTypeface(Typeface.MONOSPACE);
        commandInput.setPadding(dp(9), 0, dp(6), 0);
        commandInput.setBackgroundColor(Color.TRANSPARENT);
        commandInput.setImeOptions(EditorInfo.IME_ACTION_SEND);
        inputRow.addView(commandInput, new LinearLayout.LayoutParams(0, dp(48), 1f));

        TextView sendButton = new TextView(this);
        sendButton.setText("↵");
        sendButton.setTextColor(Color.rgb(4, 23, 13));
        sendButton.setTextSize(20);
        sendButton.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        sendButton.setGravity(Gravity.CENTER);
        sendButton.setContentDescription("Команданы орындау");
        sendButton.setFocusable(true);
        sendButton.setClickable(true);
        sendButton.setBackground(rounded(COLOR_ACCENT, COLOR_ACCENT, 0, 12));
        inputRow.addView(sendButton, new LinearLayout.LayoutParams(dp(42), dp(42)));

        LinearLayout.LayoutParams inputParams =
                new LinearLayout.LayoutParams(-1, dp(58));
        inputParams.topMargin = dp(13);
        root.addView(inputRow, inputParams);

        TextView shortcuts = new TextView(this);
        shortcuts.setText("help   ·   time   ·   clear   ·   exit");
        shortcuts.setTextColor(Color.rgb(82, 107, 90));
        shortcuts.setTextSize(10);
        shortcuts.setTypeface(Typeface.MONOSPACE);
        shortcuts.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams shortcutsParams =
                new LinearLayout.LayoutParams(-1, dp(27));
        root.addView(shortcuts, shortcutsParams);

        commandInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND
                    || actionId == EditorInfo.IME_ACTION_DONE
                    || actionId == EditorInfo.IME_ACTION_GO) {
                runCommand();
                return true;
            }
            return false;
        });
        sendButton.setOnClickListener(v -> runCommand());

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
                addLine("help  — командалар тізімі", false);
                addLine("time  — ағымдағы уақыт", false);
                addLine("clear — экранды тазалау", false);
                addLine("exit  — терминалды жабу", false);
                break;
            case "time":
            case "уақыт":
                addLine(new SimpleDateFormat(
                        "HH:mm:ss  dd.MM.yyyy",
                        Locale.getDefault()
                ).format(new Date()), true);
                break;
            case "clear":
            case "тазалау":
                output.removeAllViews();
                addLine("Консоль тазартылды.", true);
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
        line.setTextColor(bright ? COLOR_ACCENT : COLOR_TEXT);
        line.setTextSize(13);
        line.setTypeface(
                Typeface.MONOSPACE,
                bright ? Typeface.BOLD : Typeface.NORMAL
        );
        line.setLineSpacing(dp(3), 1f);
        line.setPadding(0, 0, 0, dp(9));
        output.addView(line, new LinearLayout.LayoutParams(-1, -2));
        if (outputScroll != null) {
            outputScroll.post(() -> outputScroll.fullScroll(View.FOCUS_DOWN));
        }
    }

    private GradientDrawable rounded(
            int fillColor,
            int strokeColor,
            int strokeWidthDp,
            int radiusDp
    ) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(fillColor);
        drawable.setCornerRadius(dp(radiusDp));
        if (strokeWidthDp > 0) {
            drawable.setStroke(dp(strokeWidthDp), strokeColor);
        }
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
