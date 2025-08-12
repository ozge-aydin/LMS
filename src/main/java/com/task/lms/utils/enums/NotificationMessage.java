package com.task.lms.utils.enums;

import com.sun.net.httpserver.Authenticator;
import lombok.Getter;

import static com.task.lms.utils.enums.NotificationType.*;

public enum NotificationMessage {
    FAILED_TO_SIGN_IN(WARNING,"Kullanıcı adı veya şifresi hatalı! Lütfen tekrar deneyiniz."),
    ACCESS_FORBIDDEN(ERROR,"Erişim Yetkiniz Yoktur"),
    FIELD_ALREADY_USED(WARNING, "Geçersiz token  "),
    USER_NOT_FOUND(WARNING,"Kullanıcı bulunamadı!"),
    BRAND_NOT_FOUND(WARNING,"Marka bulunamadı!"),
    CLASSROOM_NOT_FOUND(WARNING,"Sınıf bulunamadı!"),
    COURSE_NOT_FOUND(WARNING,"Kurs bulunamadı!"),
    PROFILE_NOT_FOUND(WARNING,"Profil bulunamadı!"),
    ORGANIZATION_NOT_FOUND(WARNING,"Organizasyon bulunamadı!"),
    BRAND_HAS_ORGANIZATION(WARNING,"Bu markanın ilişkili organizasyonları vardır ve silinemez."),
    ORGANIZATION_HAS_USER(WARNING,"Bu organizasyonla ilişkili kullanıcılar vardır ve silinemez."),
    ORGANIZATION_HAS_CLASSROOM(WARNING,"Bu organizasyonla ilişkili sınıflar vardır ve silinemez."),
    ACCESS_DENIED(ERROR,"Bu işlemi yapma yetkiniz yok."),
    AUTHENTICATION_ENTRY_POINT (ERROR,"Kimlik doğrulaması gerekli."),
    INVALID_REFRESH_TOKEN(WARNING,"Geçersiz refresh token"),
    NO_SESSION(ERROR,"Kullanıcı oturumu bulunamadı!"),
    WRONG_PASSWORD(WARNING,"Şifrenizi yanlış girdiniz. Lütfen tekrar deneyiniz."),
    INVALID_OLD_PASSWORD(WARNING,"Mevcut şifrenizi girdiniz. Şifrenizi değiştirmek için lütfen yeni bir şifre belirleyiniz."),
    PASSWORD_CHANGED_SUCCESSFULLY(SUCCESS,"Şifre başarıyla değiştirildi.");



    @Getter
    private NotificationType type;
    @Getter
    private String message;


    NotificationMessage(NotificationType type, String message) {
        this.type = type;
        this.message = message;
    }

}
