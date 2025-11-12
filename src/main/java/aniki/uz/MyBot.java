package aniki.uz;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;

public class MyBot extends TelegramLongPollingBot {
    private MyBotService botService = new MyBotService(this);

    @Override
    public void onUpdateReceived(Update update) {


        if (update.hasMessage() && update.getMessage().hasText()) {
            Message message = update.getMessage();
            String text = message.getText();
            Long chatId = message.getChatId();

            if (text.equals("/start")) {

                botService.sendLanguageMenu(update);
            }
            else if (text.equals("💳 Shox Med kartasi")) {

                botService.sendShoxMedMenu(update);
            }
            else if (text.equals("💬 Fikr-mulohaza")) {
                botService.sendFeedbackFlow(update);
            }
            else if (text.equals("🏥 Qabul natijalar")) {
                botService.sendReceptionMenu(update);
            }
            else if (text.equals("📄 Shifokor yozuvini o'qib berish")) {
                botService.sendDoctorNoteFlow(update);
            }
            else if (text.equals("🔎 Xizmatlarni qidirish")) {
                botService.sendServiceSearchFlow(update);
            }
            else if (text.equals("☎️ Qo'ng'iroq buyurtma qilish")) {
                botService.sendCallOrderFlow(update);
            }
            else if (text.equals("🚑 Tez yordam chaqirish")) {
                botService.sendAmbulanceFlow(update);
            }
            else if (text.equals("📍 Biz bilan bog'lanish")) {
                botService.sendContactInfo(update);
            }
            else if (text.equals("🏢 Bizning manzillarimiz")) {
                botService.sendBranchesInfo(update);
            }
            else if (text.equals("🚚🔬 Ko'chib yuruvchi laboratoriya")) {
                botService.sendMobileLabInfo(update);
            }
            else if (text.equals("🌐 Tilni o'zgartirish")) {
                botService.sendLanguageMenu(update);
            }
            else {
                String userState = botService.getUserState(chatId);

                if (userState != null) {
                    if (userState.equals("WAITING_FOR_PHONE_FEEDBACK")) {
                        botService.processFeedbackPhone(update);
                    }
                    else if (userState.equals("WAITING_FOR_FEEDBACK")) {
                        botService.processFeedbackText(update);
                    }
                    else if (userState.equals("WAITING_FOR_PHONE_DOCTOR_NOTE")) {
                        botService.processDoctorNotePhone(update);
                    }
                    else if (userState.equals("WAITING_FOR_CALL_ORDER_PHONE")) {

                        botService.processCallOrderPhone(update);
                    }
                    else if (userState.equals("WAITING_FOR_AMBULANCE_PHONE")) {

                        botService.processAmbulancePhone(update);
                    }
                    else {

                        botService.sendUnknownCommand(update);
                    }
                } else {

                    botService.sendUnknownCommand(update);
                }
            }
        }
        else if (update.hasCallbackQuery()) {

            CallbackQuery callbackQuery = update.getCallbackQuery();
            String data = callbackQuery.getData();

            if (data.equals("uz_latin")) {

                botService.changeLanguageTo(update, "uz");
            }
            else if (data.equals("ru")) {

                botService.changeLanguageTo(update, "ru");
            }
            else if (data.equals("uz_cyrillic")) {

                botService.changeLanguageTo(update, "uz_cyr");
            }
            else if (data.equals("en")) {

                botService.changeLanguageTo(update, "en");
            }
            else if (data.equals("shox_med_details")) {

                botService.sendShoxMedDetails(update);
            }
            else if (data.equals("shox_med_electronic")) {

                botService.sendShoxMedElectronic(update);
            }
            else if (data.equals("shox_med_report")) {

                botService.sendShoxMedReport(update);
            }
            else if (data.equals("back_main")) {

                botService.sendMainMenu(update);
            }
            else if (data.equals("reception_mmskt")) {

                botService.sendReceptionResult(update, "MMSKT");
            }
            else if (data.equals("reception_uzi")) {
                botService.sendReceptionResult(update, "UZI");
            }
            else if (data.equals("reception_mrt")) {

                botService.sendReceptionResult(update, "MRT");
            }
            else if (data.equals("reception_rentgen")) {

                botService.sendReceptionResult(update, "RENTGEN");
            }
            else if (data.equals("reception_specialists")) {

                botService.sendReceptionResult(update, "SPECIALISTS");
            }
            else if (data.equals("cancel")) {

                botService.cancelOperation(update);
            }
            else if (data.equals("search_service")) {
                botService.startServiceSearch(update);
            }
        }
        else if (update.hasMessage() && update.getMessage().hasPhoto()) {

            Message message = update.getMessage();
            Long chatId = message.getChatId();
            String userState = botService.getUserState(chatId);

            if (userState != null && userState.equals("WAITING_FOR_DOCTOR_NOTE_PHOTO")) {
                botService.processDoctorNotePhoto(update);
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "Shoxgroupbot";
    }

    @Override
    public String getBotToken() {
        return "YOUR_BOT_TOKEN";
    }
}