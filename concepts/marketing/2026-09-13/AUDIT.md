# BillMinder product-flow audit

## Audit scope

The Android 16 phone flow was exercised on an isolated headless emulator using the current debug APK. The run covered first launch, all four main tabs, adding a bill, opening its details, rotation, and process recreation.

User goal: add a recurring bill, understand what is due, and confirm that reminders and private data controls are easy to find.

## Steps

1. **Home, empty state: Healthy.** The monthly total, current week, and first-bill action are easy to find. The empty state explains what to do next without crowding the page. Evidence: `audit/01-home.png`.
2. **Calendar, empty state: Healthy.** Month navigation, status colors, selected date, and the add action are visible. The lower half is quiet when there is no data, but the state is clear. Evidence: `audit/02-calendar.png`.
3. **Insights, empty state: Needs attention.** The totals are legible, but most of the screen is unused and there is no path back to adding a bill. A short explanation and Add bill action would make this state more useful. Evidence: `audit/03-insights.png`.
4. **Settings: Healthy.** Privacy and reminder controls appear near the top, use plain labels, and provide short explanations. The page is long, which is reasonable for the number of controls. Evidence: `audit/04-settings.png`.
5. **Add bill: Healthy.** Quick templates reduce typing, the first due date is explicit, and advanced options stay collapsed. The numeric keyboard covers the lower form while entering an amount, but Save remains reachable at the top. Evidence: `audit/06-add-bill.png` and `audit/07-add-bill-filled.png`.
6. **Home with a bill: Fixed during this pass.** The bill appears immediately with its due date and amount. The fresh run exposed an empty category tile caused by a packed-color conversion error. The conversion now preserves the selected color. Evidence: `audit/08-home-with-bill.png`. Verification: `verified/08-home-with-bill.png`.
7. **Bill details: Fixed during this pass.** The primary Mark paid action dominates appropriately, and secondary actions are grouped below it. The same category-color defect affected this screen and now shares the fix. Evidence: `audit/09-detail.png`. Verification: `verified/09-detail.png`.
8. **Landscape: Functional, not a marketing view.** Navigation remains usable, but the summary consumes nearly the full height. Portrait is the stronger presentation and should remain the default documentation format. Evidence: `audit/11-landscape.png`.
9. **Process recreation: Healthy.** The app returns to Settings after Android recreates the activity, with no crash or lost navigation state. Evidence: `audit/13-after-recreation.png`.

## Accessibility notes

The screenshots show strong text contrast, large primary actions, visible selection states, and generously sized bottom navigation targets. Screenshot evidence cannot confirm TalkBack labels, focus order, dynamic-type behavior, or announcement of state changes. Those require device-level accessibility testing.

## Marketing decision

The populated Home, Calendar, and Insights screens communicate the product fastest. They are used in the selected hero. Empty and landscape states remain in the audit archive but are not part of the repository front page.
