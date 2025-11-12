package aniki.uz;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.*;
import java.io.File;

public class MyBotService {
    private TelegramLongPollingBot bot;
    private Map<Long, String> userLanguages = new HashMap<>();
    private Map<Long, String> userStates = new HashMap<>();
    private Map<Long, String> userFeedbackPhones = new HashMap<>();
    private Map<Long, String> userDoctorNotePhones = new HashMap<>();

    public MyBotService(TelegramLongPollingBot bot) {
        this.bot = bot;
    }

    public void sendLanguageMenu(Update update) {
        Long chatId = getChatId(update);

        String text = "Iltimos, tilni tanlang / Пожалуйста, выберите язык / Please select language:";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        // 1-qator
        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton btn1 = new InlineKeyboardButton("🇺🇿 O'zbekcha (lotin)");
        btn1.setCallbackData("uz_latin");
        row1.add(btn1);

        // 2-qator
        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn2 = new InlineKeyboardButton("🇷🇺 Русский");
        btn2.setCallbackData("ru");
        row2.add(btn2);

        // 3-qator
        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn3 = new InlineKeyboardButton("🇺🇿 Кирилча");
        btn3.setCallbackData("uz_cyrillic");
        row3.add(btn3);

        // 4-qator
        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton btn4 = new InlineKeyboardButton("🇬🇧 English");
        btn4.setCallbackData("en");
        row4.add(btn4);

        rows.add(row1);
        rows.add(row2);
        rows.add(row3);
        rows.add(row4);
        markup.setKeyboard(rows);

        sendInlineMenu(chatId, text, markup);
    }

    public void sendMainMenu(Update update) {
        Long chatId = getChatId(update);
        String lang = getUserLanguage(chatId);

        String text = getMainMenuText(lang);

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setResizeKeyboard(true);
        markup.setOneTimeKeyboard(false);

        List<KeyboardRow> keyboard = new ArrayList<>();

        // 1-qator
        KeyboardRow row1 = new KeyboardRow();
        row1.add("💳 Shox Med kartasi");
        row1.add("💬 Fikr-mulohaza");

        // 2-qator
        KeyboardRow row2 = new KeyboardRow();
        row2.add("🏥 Qabul natijalar");
        row2.add("📄 Shifokor yozuvini o'qib berish");

        // 3-qator
        KeyboardRow row3 = new KeyboardRow();
        row3.add("🔎 Xizmatlarni qidirish");
        row3.add("☎️ Qo'ng'iroq buyurtma qilish");

        // 4-qator
        KeyboardRow row4 = new KeyboardRow();
        row4.add("🚑 Tez yordam chaqirish");
        row4.add("📍 Biz bilan bog'lanish");

        // 5-qator
        KeyboardRow row5 = new KeyboardRow();
        row5.add("🏢 Bizning manzillarimiz");
        row5.add("🚚🔬 Ko'chib yuruvchi laboratoriya");

        // 6-qator
        KeyboardRow row6 = new KeyboardRow();
        row6.add("🌐 Tilni o'zgartirish");

        keyboard.add(row1);
        keyboard.add(row2);
        keyboard.add(row3);
        keyboard.add(row4);
        keyboard.add(row5);
        keyboard.add(row6);

        markup.setKeyboard(keyboard);

        sendMessage(chatId, text, markup);
    }

    public void sendShoxMedMenu(Update update) {
        Long chatId = getChatId(update);

        String text = "Shox Med karta menyusi:";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        // 1-qator
        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton btn1 = new InlineKeyboardButton("Tafsilotlar");
        btn1.setCallbackData("shox_med_details");
        row1.add(btn1);

        // 2-qator
        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn2 = new InlineKeyboardButton("Elektron karta");
        btn2.setCallbackData("shox_med_electronic");
        row2.add(btn2);

        // 3-qator
        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn3 = new InlineKeyboardButton("Hisobot");
        btn3.setCallbackData("shox_med_report");
        row3.add(btn3);

        // 4-qator
        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton btn4 = new InlineKeyboardButton("🔙 Qaytish");
        btn4.setCallbackData("back_main");
        row4.add(btn4);

        rows.add(row1);
        rows.add(row2);
        rows.add(row3);
        rows.add(row4);
        markup.setKeyboard(rows);

        sendInlineMenu(chatId, text, markup);
    }

    public void sendReceptionMenu(Update update) {
        Long chatId = getChatId(update);

        String text = "Qabul natijalari menyusi:";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        // 1-qator
        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton btn1 = new InlineKeyboardButton("MMSKT");
        btn1.setCallbackData("reception_mmskt");
        row1.add(btn1);

        InlineKeyboardButton btn2 = new InlineKeyboardButton("UZI");
        btn2.setCallbackData("reception_uzi");
        row1.add(btn2);

        // 2-qator
        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn3 = new InlineKeyboardButton("MRT");
        btn3.setCallbackData("reception_mrt");
        row2.add(btn3);

        InlineKeyboardButton btn4 = new InlineKeyboardButton("RENTGEN");
        btn4.setCallbackData("reception_rentgen");
        row2.add(btn4);

        // 3-qator
        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn5 = new InlineKeyboardButton("MUTAXASSISLAR");
        btn5.setCallbackData("reception_specialists");
        row3.add(btn5);

        // 4-qator
        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton btn6 = new InlineKeyboardButton("🔙 Bekor qilish");
        btn6.setCallbackData("cancel");
        row4.add(btn6);

        rows.add(row1);
        rows.add(row2);
        rows.add(row3);
        rows.add(row4);
        markup.setKeyboard(rows);

        sendInlineMenu(chatId, text, markup);
    }


    public void sendFeedbackFlow(Update update) {
        Long chatId = getChatId(update);
        userStates.put(chatId, "WAITING_FOR_PHONE_FEEDBACK");

        String text = "Iltimos, telefon raqamingizni yuboring:";
        sendMessage(chatId, text, null);
    }



    public void processFeedbackPhone(Update update) {
        Long chatId = getChatId(update);
        String phone = update.getMessage().getText();

        userFeedbackPhones.put(chatId, phone);
        userStates.put(chatId, "WAITING_FOR_FEEDBACK");

        String text = "Fikr-mulohazangizni yozing:";
        sendMessage(chatId, text, null);
    }



    public void processFeedbackText(Update update) {
        Long chatId = getChatId(update);
        String feedback = update.getMessage().getText();



        System.out.println("Fikr-mulohaza: " + feedback + ", Telefon: " + userFeedbackPhones.get(chatId));

        userStates.remove(chatId);
        userFeedbackPhones.remove(chatId);

        String text = "Rahmat, fikringiz qabul qilindi!";
        sendMessage(chatId, text, null);



        sendMainMenu(update);
    }



    public void sendDoctorNoteFlow(Update update) {
        Long chatId = getChatId(update);
        userStates.put(chatId, "WAITING_FOR_PHONE_DOCTOR_NOTE");

        String text = "Iltimos, telefon raqamingizni yuboring:";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton btn = new InlineKeyboardButton("🔙 Bekor qilish");
        btn.setCallbackData("cancel");
        row.add(btn);

        rows.add(row);
        markup.setKeyboard(rows);

        sendInlineMenu(chatId, text, markup);
    }



    public void processDoctorNotePhone(Update update) {
        Long chatId = getChatId(update);
        String phone = update.getMessage().getText();

        userDoctorNotePhones.put(chatId, phone);
        userStates.put(chatId, "WAITING_FOR_DOCTOR_NOTE_PHOTO");

        String text = "Shifokor yozuvi tushurilgan rasmni yuboring.";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton btn = new InlineKeyboardButton("🔙 Bekor qilish");
        btn.setCallbackData("cancel");
        row.add(btn);

        rows.add(row);
        markup.setKeyboard(rows);

        sendInlineMenu(chatId, text, markup);
    }



    public void processDoctorNotePhoto(Update update) {
        Long chatId = getChatId(update);



        System.out.println("Shifokor yozuvi rasmi qabul qilindi. Telefon: " + userDoctorNotePhones.get(chatId));

        userStates.remove(chatId);
        userDoctorNotePhones.remove(chatId);

        String text = "Rasm qabul qilindi. Tez orada shifokor yozuvini o'qib beramiz.";
        sendMessage(chatId, text, null);

        sendMainMenu(update);
    }



    public void sendServiceSearchFlow(Update update) {
        Long chatId = getChatId(update);

        String text = "Qidirish uchun quyidagi tugmachani bosing 👇";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton btn = new InlineKeyboardButton("🔍 Qidirish");
        btn.setCallbackData("search_service");
        row.add(btn);

        rows.add(row);
        markup.setKeyboard(rows);

        sendInlineMenu(chatId, text, markup);
    }



    public void startServiceSearch(Update update) {
        Long chatId = getChatId(update);

        String text = "Endi qidiruv so'zini kiriting. Masalan: @Shoxgroupbot МРТ головного мозга";
        sendMessage(chatId, text, null);
    }



    public void sendCallOrderFlow(Update update) {
        Long chatId = getChatId(update);
        userStates.put(chatId, "WAITING_FOR_CALL_ORDER_PHONE");

        String text = "Iltimos, telefon raqamingizni yuboring:";
        sendMessage(chatId, text, null);
    }



    public void processCallOrderPhone(Update update) {
        Long chatId = getChatId(update);
        String phone = update.getMessage().getText();



        System.out.println("Qo'ng'iroq buyurtma: " + phone);

        userStates.remove(chatId);

        String text = "Operator siz bilan tez orada bog'lanadi";
        sendMessage(chatId, text, null);

        sendMainMenu(update);
    }


    public void sendAmbulanceFlow(Update update) {
        Long chatId = getChatId(update);
        userStates.put(chatId, "WAITING_FOR_AMBULANCE_PHONE");

        String text = "Iltimos, telefon raqamingizni yuboring:";
        sendMessage(chatId, text, null);
    }

    public void processAmbulancePhone(Update update) {
        Long chatId = getChatId(update);
        String phone = update.getMessage().getText();

        System.out.println("Tez yordam chaqiruv: " + phone);

        userStates.remove(chatId);

        String text = "Tez yordam guruhi yo'lga chiqdi! Tez orada siz bilan bog'lanamiz";
        sendMessage(chatId, text, null);

        sendMainMenu(update);
    }




    public void sendContactInfo(Update update) {
        Long chatId = getChatId(update);

        String text = "✅ **SHOX MED CENTER**\n" +
                "📍 Toshkent shahar, Mirobod tumani, Oybek ko'chasi, 34\n" +
                "☎️ Call center: 1183\n" +
                "+998 (71) 202-02-12\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **SHOX INTERNATIONAL HOSPITAL**\n" +
                "📍 Toshkent shahar, Yakkasaroy tumani, Kichik Xalqa Yo'li ko'chasi, 70a\n" +
                "☎️ Call center: 1183\n" +
                "+998 (71) 207-00-17\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **MED ZDOROVAYA SEMYA CENTER**\n" +
                "📍 Toshkent, Chilonzor tumani 11-kvarta, Maqsud Shayx-Zoda ko'chasi, 31A\n" +
                "☎️ Call center: 1183\n" +
                "+998 (71) 207-10-51\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **SHOX MED PEDIATRIYA**\n" +
                "📍 Toshkent, 4-oʻtish Xushnava, 26/2\n" +
                "☎️ Call center: 1183\n" +
                "+998 (55) 519-11-83\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **SHOX MED REABILITATSIYA**\n" +
                "📍 Chashtepiskaya 9-tupik ko'chasi, 45\n" +
                "☎️ Call center: 1183\n" +
                "+998 (55) 512-11-83\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **SHOX MED CENTER ANDIJON**\n" +
                "📍 Andijon shahri, Y. Otabek ko'chasi 5\n" +
                "☎️ Call center: 1183\n" +
                "+998 (55) 201-03-00\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **SHOX MED CENTER ANDIJON MIKRORAYON**\n" +
                "📍 Andijon shahri, 2-mikrorayon, Evos kafesi yonida\n" +
                "☎️ Call center: 1183\n" +
                "+998 (55) 202-03-00\n" +
                "⏱ Ish vaqti: 24/7\n\n" +

                "✅ **SHOX MED CENTER FILIAL**\n" +
                "📍 Shaxrihon tumani, 5 yulduz, Shaxrihon 5 yulduz shifohonasi\n" +
                "☎️ Call center: 1183\n" +
                "+998 (93) 811-68-18\n" +
                "⏱ Ish vaqti: 07:00 - 16:00";

        sendMessage(chatId, text, null);
    }

    public void sendBranchesInfo(Update update) {
        Long chatId = getChatId(update);

        String text = "Shox Med O'zbekistonning 12 ta viloyatida va Toshkentda 2 ta filial bilan faoliyat yuritmoqda.";


        sendMessage(chatId, text, null);
    }

    public void sendMobileLabInfo(Update update) {
        Long chatId = getChatId(update);

        String text = "Bizda ko'chib yuruvchi laboratoriya mavjud!\n" +
                "U sizning manzilingizga kelib tahlillarni joyida oladi.\n" +
                "24/7 xizmatda.";

        sendMessage(chatId, text, null);
    }

    public void changeLanguageTo(Update update, String lang) {
        Long chatId = getChatId(update);
        userLanguages.put(chatId, lang);

        String text = "Til muvaffaqiyatli o'zgartirildi!";
        sendMessage(chatId, text, null);

        sendMainMenu(update);
    }


    public void sendShoxMedDetails(Update update) {
        Long chatId = getChatId(update);
        String text = "Shox Med karta tafsilotlari...";
        sendMessage(chatId, text, null);
    }

    public void sendShoxMedElectronic(Update update) {
        Long chatId = getChatId(update);
        String text = "Elektron karta ma'lumotlari...";
        sendMessage(chatId, text, null);
    }

    public void sendShoxMedReport(Update update) {
        Long chatId = getChatId(update);
        String text = "Hisobot ma'lumotlari...";
        sendMessage(chatId, text, null);
    }

    public void sendReceptionResult(Update update, String type) {
        Long chatId = getChatId(update);
        String text = type + " natijalari...";


        sendMessage(chatId, text, null);
    }

    public void cancelOperation(Update update) {
        Long chatId = getChatId(update);
        userStates.remove(chatId);
        userFeedbackPhones.remove(chatId);
        userDoctorNotePhones.remove(chatId);

        String text = "Amal bekor qilindi.";
        sendMessage(chatId, text, null);

        sendMainMenu(update);
    }

    public void sendUnknownCommand(Update update) {
        Long chatId = getChatId(update);
        String text = "Noma'lum buyruq. Iltimos, menyudan foydalaning.";
        sendMessage(chatId, text, null);
    }

    private Long getChatId(Update update) {
        if (update.hasMessage()) {
            return update.getMessage().getChatId();
        } else if (update.hasCallbackQuery()) {
            return update.getCallbackQuery().getMessage().getChatId();
        }
        return null;
    }

    private String getUserLanguage(Long chatId) {
        return userLanguages.getOrDefault(chatId, "uz");
    }

    public String getUserState(Long chatId) {
        return userStates.get(chatId);
    }

    private String getMainMenuText(String lang) {
        if (lang.equals("ru")) {
            return "Главное меню:";
        } else if (lang.equals("en")) {
            return "Main menu:";
        } else if (lang.equals("uz_cyr")) {
            return "Асосий меню:";
        } else {
            return "Asosiy menyu:";
        }
    }

    public void sendMessage(Long chatId, String text, ReplyKeyboardMarkup markup) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);

        if (markup != null) {
            message.setReplyMarkup(markup);
        }

        try {
            bot.execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    public void sendInlineMenu(Long chatId, String text, InlineKeyboardMarkup markup) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);

        if (markup != null) {
            message.setReplyMarkup(markup);
        }

        try {
            bot.execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    public void sendPhoto(Long chatId, String photoPath, String caption) {
        SendPhoto photo = new SendPhoto();
        photo.setChatId(chatId.toString());
        photo.setPhoto(new InputFile(new File(photoPath)));
        photo.setCaption(caption);

        try {
            bot.execute(photo);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}