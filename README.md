# HCE Access Card

Proyecto Android HCE de demostración para usar un teléfono como credencial NFC.

## IMPORTANTE

El UID/NFCID1 de un teléfono Android HCE NO puede fijarse desde una aplicación.
Android puede presentar un UID aleatorio en cada acercamiento.

Este proyecto usa un identificador lógico fijo:

    A1B2C3D4

El lector debe:

1. Activar ISO-DEP (ISO/IEC 14443-4).
2. Seleccionar el AID:
   00 A4 04 00 07 F0 01 02 03 04 05 06 00
3. Esperar:
   90 00
4. Enviar GET ID:
   80 CA 00 00 00
5. La app responde:
   ASCII("A1B2C3D4") + 90 00

## RC522

Muchos ejemplos de MFRC522/RC522 solo hacen anticolisión y leen el UID
(PICC_ReadCardSerial). Ese enfoque no sirve para obtener el ID fijo de esta app.

Necesitas firmware que continúe hasta ISO-DEP y envíe APDUs. Si tu librería
RC522 no implementa ISO-DEP/APDU, un lector PN532/PN7150 suele ser más
adecuado para HCE.

## Cambiar ID

Edita:

app/src/main/java/com/example/hceaccess/AccessCardService.kt

y cambia:

const val FIXED_CARD_ID = "A1B2C3D4"

## Uso

- Abrir en Android Studio.
- Sincronizar Gradle.
- Instalar en un teléfono Android con NFC + HCE.
- Activar NFC.
- Acercar el teléfono al lector compatible con ISO-DEP/APDU.
