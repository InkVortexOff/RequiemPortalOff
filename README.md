# RequiemPortalOff

[![Paper](https://img.shields.io/badge/Paper-26.2-2f6fb3?style=flat-square)](https://papermc.io/)
![Minecraft](https://img.shields.io/badge/Minecraft-26.2-3fa34d?style=flat-square)
![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Version](https://img.shields.io/badge/version-1.0.1-blue?style=flat-square)

Disable Nether/End portal teleportation

[Скачать последний релиз](https://github.com/InkVortexOff/RequiemPortalOff/releases/latest) · [Все релизы](https://github.com/InkVortexOff/RequiemPortalOff/releases) · [Сообщить о проблеме](https://github.com/InkVortexOff/RequiemPortalOff/issues)

## Возможности

- **Disable Nether/End portal teleportation**
- Команда `/rpf` — Toggle portal access
- Гибкая конфигурация (`config.yml`): разделы `messages`, `status`.

## Команды

| Команда | Описание |
| --- | --- |
| `/rpf` | Toggle portal access · `/rpf <end|nether> <on|off|status>` |

## Права

| Право | Назначение |
| --- | --- |
| `rpf.onoff` | Allows toggling portals on/off |
| `rpf.status` | Allows checking portal status |

## Установка

1. Скачайте `RequiemPortalOff-1.0.1.jar` со страницы релизов.
2. Положите jar в папку `plugins/` сервера Paper.
3. Запустите сервер — конфигурация появится в `plugins/RequiemPortalOff/config.yml`.

## Сборка из исходников

```bash
mvn clean package
```

## Автор

Разработано студией **InkVortexOff**.

## Лицензия

MIT — см. файл [LICENSE](LICENSE).
