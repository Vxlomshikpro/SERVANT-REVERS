# SERVANT-REVERS

Декомпилированные и деобфусцированные исходники **ServantMod 1.8.0** (Fabric, Minecraft 1.21.11) — результат реверс-инжиниринга.

## Содержимое репозитория

| Путь | Что |
|---|---|
| `deobfuscated/` | 175 Java-файлов; все 102 класса `internal/` получили читаемые имена |
| `raw-jadx/` | те же 175 файлов «как есть» после jadx 1.5.7 (до переименования) |
| `strings.json` | 866 расшифрованных строк (индексы 8192–12784) |
| `class-map.json` | карта `obfuscated → readable` для всех 102 классов |
| `mapping*.json`, `mapping*.txt` | автоматические карты и отчёты сопоставления |
| `build_mapping*.py`, `apply_deobf.py` | скрипты сопоставления и деобфускации |
| `srp-extract.log` | лог расшифровки SRP1-пака (6724 ассета, 0 ошибок) |
| `README.md` | полный технический отчёт |

В репозиторий **не включены** зашифрованный пак (`pack.srp`, 33 МБ), расшифрованные ассеты (`pack-plain/`, 56 МБ) и нативные библиотеки (1,4 МБ) — они остаются в локальном разборе `/home/vxlomshikpro/servan-revers/deobf-1.8.0/`.

---

# ServantMod 1.8.0 — разбор (дешифровка + деобфускация)

Источник: `/home/vxlomshikpro/Загрузки/servantmod(2).jar` (35 725 954 B, `fabric.mod.json` → `id=servantmod`, `version=1.8.0`, MC 1.21.11, Fabric Loader 0.19.5).

## Что сделано

| Артефакт | Путь | Результат |
|---|---|---|
| Распакованный JAR | `extracted/` (в `/tmp/opencode/servantmod-re/`) | 245 записей, 232 `.class` |
| Декомпиляция (jadx 1.5.7) | `jadx-sources/` | 175 `.java` |
| Зашифрованный пак | `pack.srp` | 34 274 049 B, `SRP1` |
| Расшифрованный пак | `pack-plain/` | **6724 ассета, 0 ошибок**, 33,6 МБ данных |
| Таблица строк | `strings.json` | **866 записей**, индексы 8192–12784 |
| Лог извлечения | `srp-extract.log` | `count 6724`, `extracted 6724 failed 0` |
| Нативные библиотеки | `native/` | 6 файлов (dll, 3 so, 2 dylib) |
| Карты имён | `mapping*.json` | см. ниже |

## Ключ и формат SRP1

Мастер-ключ (32 B, AES-256):

```
3d2a7673e536fc4bc5e94245bf12d5ab128e2d150b0199ac53012bf7211519cf
```

Он же лежит **в открытом виде** в нативках: DLL @ `0x19e50`, macOS dylib @ `0x195e0`/`0x13640`, Android .so @ `0x1a750`. В Linux `.so` константы нет — там key вычисляется иначе (Java-фолбэк использует `SHA-256(HWID || "SERVANT_MASTER_KEY_FALLBACK_SEED_2026_SECURE")` → `HMAC-SHA256(..., "servant_session_handshake_key_v2" || 0x01)`).

Структура файла:

```
[0:4]    "SRP1"
[4:6]    u16 BE = 1
[6]      u8 = 1
[7:19]   12-byte nonce индекса
[19:23]  u32 BE = длина зашифрованного индекса (565585)
[23:...] индекс: AES-256-GCM ciphertext + 16-byte tag
[565608:...] ассеты
```

Индекс (после расшифровки): `u32 BE count` + записи:

```
u16 BE len(name), name, u64 BE offset, u32 BE csize, u32 BE ptsize, 12-byte nonce
```

Каждый ассет — AES-256-GCM с собственным nonce, AAD = none. Скрипт извлечения: `/home/vxlomshikpro/servan-revers/tools17/srp_extract17.py`.

### Смена ключей

Вερсия 1.8.0 по-прежнему использует тот же мастер-ключ, что и 1.7.0 — этот факт проверен реальной расшифровкой индекса и всех 6724 ассетов. Ключ из v1.1.1 (`9741de2d…`) **не подходит**.

## Содержимое пака

`pack.mcmeta`: `Servant Pack 1.21.11`, **версия 5.2.4** (в 1.7.0 была 5.2.3), `pack_format 75`, overlay `modelengine_1_21_6`.

Пространства имён: `aj`, `beerweeks`, `cetus`, `ecmounts`, `ecmounts3`, `em_bridday`, `jeqo`, `ksepsp`, `minecraft`, `modelengine`, `mythic`. 5157 JSON/TXT/LANG-файлов. Имена моделей подтверждают «лор» прошлых разборов: `cyberbird_red`, `cyberdog_blue`, `cetus_strike_5`, `blueballoon_em` и т. д.

## Строки (866)

Расшифрованы XOR-схемой из `tools17/dec_strings.py`. Ключевые:

- `8369` = `Servant Lore Pack (Encrypted)`, `8392` = `Servant Lore Pack (Protected)`
- `8361`/`12549` = `SERVANT_SALT_CONST_2026`, `12657` = `SERVANT_MASTER_KEY_FALLBACK_SEED_2026_SECURE`
- `8450` = `servant.launcher.token`, `8449` = `Servant-LiveScan`, `8464` = `Servant-DNS-Guard`
- `8373`/`12568` = `maskedKey`, `8382`/`8383` = `X-Servant-Timestamp` / `X-Servant-Signature`
- `8333` = `/servant png @a fixed %s …`, `8334` = `/servant png @a %s …`
- `12670` = `SHA256withRSA`; `12662` = встроенный X.509 RSA-публичный ключ (BASE64)

Публичный ключ подписи манифестов (из `ManifestSignatureVerifier.java`):

```
MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1hkqOyvGSU6pNJPDYhQkNtDIMDMMqAiID/zrN2DQLJjhLbBOBAQ4FFHzOFabA7Yqij+0g8zznd9cgHWocRCRT/LRaLWPFU8aN2k9BNjKIOPNhYDlmtwWhqXBfCF4Ezl6QTvGPE3gErvgZ6B6Lz25LYC8Auhop+jihHTWEg5Zz+IpIFGzpj3KDy+EetkPdiUVy3ZzjpVwlXuTnr9oT6QKnT8AR59MAoogaaKaDbo5yBpGkWK//au+9zPncWPwXlSSgYbdQMjXtV8kEs/APrprzMKuDVphFNFkH7wF+ssjCU8l5JXogNUKhRyxmJTBtJUeo2hf+D8QVUZON9GtuGpz/wIDAQAB
```

## Что изменилось по сравнению с 1.7.0 (проверено побайтово)

**Не изменилось:** список классов (105 читаемых + internal), таблица строк (866 записей, ни одной новой), все 6724 ассета пака (md5 обеих выборок совпадают), версия пака **5.2.4** (в 1.7.0 уже была 5.2.4), набор из 6 нативных библиотек и 41 JNI-экспорт. Проверка подписи `SHA256withRSA`, `maskedKey`, `X-Servant-Timestamp`/`X-Servant-Signature`, `SERVANT_MASTER_KEY_FALLBACK_SEED_2026_SECURE` — всё это уже было в 1.7.0, это **не** новшество 1.8.0.

**Реальные изменения:**

1. **Новые сетевые коды событий** (`EventActionType`, оба варианта — общий и v263; размер класса 1330→1485 и 1237→1392 байт):
   - `GUARDIAN_SYNC = 64`
   - `GUARDIAN_REMOVE = 65`
   - `GUARDIAN_CLEAR = 66`
   - `ELYTRA_NOISE_SYNC = 67`
2. **Нативные библиотеки выросли на 30–45%** (DLL 160 256→232 448 B, Linux .so 176 128→245 784 B и т. д.) при том же наборе экспортов. В macOS dylibs сохранились символы, которых не было в 1.7.0:
   - путь сборки `C:\Users\ivanb\.gemini\antigravity\worktrees\ServantMod\end_entity_elytra_guardian\native\...` (имя сборщика `ivanb`, инструмент Gemini Antigravity, ветка `end_entity_elytra_guardian`)
   - глобальные `g_guardians`, `g_elytra_noise`, `g_guardian_particles`, `g_guardian_rng`, `g_guardian_start_ms`, `g_guardian_last_frame_ms`, `g_guardian_displaced_point`
   - функции `guardian_update_frame_state`, `guardian_compute_local_wing_anchor`
   В DLL и `.so` символы вырезаны, но код, судя по размеру и общим константам, ориентирован на те же фичи.
3. **Bugfix в `NativeEngine`:** `FloatBuffer.flip()` → `rewind()` (одинаково в v121/v263/common), похоже, исправление переиспользования буфера между кадрами.
4. **Переобфускация** всех имён в `internal/`; 17 v121-миксинов изменились только потому, что в них подставлены новые имена internal-классов (байткод сравнен через `javap`).

Итог: 1.8.0 — это в первую очередь **обновление нативного движка с новой механикой «страж + элитра-шум»** плюс четыре новых кода событий; крипта, пак, строки и сетевой протокол остались теми же.

## Классы

Из 175 декомпилированных классов **105 уже имеют читаемые имена** (клиент, миксыны, сеть, ресурсы, безопасность). Обфусцированы только два пакета `internal/`: 30 классов в `v121` и 36 в `v263` (включая вложенные).

Инструменты сопоставления: `build_mapping.py` (по константам), `build_mapping2.py` (по токенам jadx 1.7 ↔ 1.8 ↔ deobf), `build_mapping3.py` (прямое сравнение 1.8 ↔ deobf-1.7). Отчёты: `mapping*-report.txt`.

### Итог деобфускации

**`deobfuscated/` — 175 `.java`, все 102 класса `internal/` получили читаемые имена** (47 в `v121`, 55 в `v263`). Карта: `class-map.json`, скрипт: `apply_deobf.py`.

Как строилась карта:
1. Порядок записей `.class` в JAR 1.8.0 полностью совпадает с 1.7.0 (проверено: размеры всех 102 классов совпадают со средним ratio 0.999) → соответствие `obf1.8 ↔ obf1.7` по индексу.
2. `obf1.7 ↔ читаемое имя` восстановлено из лога прошлой сессии (`ses_e05ab5e1cffedvSwCS2cVw0xt2`, сообщения 1258/1302/1356/1374) — исходный `/tmp/deobf_script.py` и последующие правки.
3. Не,name-ные классы опознаны по коду: `NativeLibraryLoader` (v121, пишет `servantmod_*` во временные каталоги), `GuiConstructorScreen` (v263, `extends Screen` с EditBox/Button), `HWIDCollector` (v263, рекорд `masterHwid/cpuHash/…/signature`).
4. Внутренние классы без точного исторического имени получили `Parent$InnerN`.

Перекрёстная проверка: `mapping2-*.json` дал 70 соответствий с оценкой 0.65–0.93; конфликты разрешались в пользу точной карты по индексу. `build_mapping3.py` успел выдать `v121` (28 из 33 совпали с финальной картой), на `v263` упёрся в лимит 280 с — его результат не использовался. Пример: 8-значный enum байтовых кодов `IlIIlIlIlIlllIllIIlIIIll` совпал со старым `DistortionType`.

Остаточные obf-идентификаторы (30) — это **имена полей и методов**, а не классы. Их семантическое переименование требует отдельного прохода; в старом разборе 1.7.0 они тоже остались.
