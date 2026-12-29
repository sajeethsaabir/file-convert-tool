# File Convert Tool

A Java-based document converter that transforms files between Markdown, DOCX, and PDF formats. Runs as either a Swing desktop GUI or a command-line tool. Built for personal use, with security hardening to avoid leaking data.

## Features
- Convert **DOCX ↔ Markdown** and **PDF ↔ Markdown**
- Desktop GUI with drag-and-drop file pickers, progress bar, and dark mode
- Headless CLI for scripting/automation
- Security: path validation, extension allow-lists, magic-byte checks, 50MB size limit, XXE protection

## Requirements
- Java 21+
- Maven 3.8+ (for building)

## Build
```bash
mvn clean package
```
The shaded JAR is produced at `target/convertor-tool-0.1.4.1.jar`.

## Usage

### GUI mode
```bash
java -jar convertor-tool.jar
```

### CLI mode
```bash
java -jar convertor-tool.jar <mode> <input> <output>
```

Modes:
| Mode | Description |
|------|-------------|
| `docx2md` | DOCX → Markdown |
| `pdf2md`  | PDF → Markdown |
| `md2docx` | Markdown → DOCX |
| `md2pdf`  | Markdown → PDF |

Examples:
```bash
java -jar convertor-tool.jar docx2md doc.docx doc.md
java -jar convertor-tool.jar pdf2md  doc.pdf doc.md
java -jar convertor-tool.jar md2docx doc.md doc.docx
java -jar convertor-tool.jar md2pdf  doc.md doc.pdf
```

## Packaging
Build scripts are provided for multiple Linux distributions:
- `build-deb.sh` — Debian
- `build-rpm.sh` — RPM
- `build-pacman.sh` — Arch Linux
- `build-flatpak.sh` — Flatpak

## License
See [LICENSE](LICENSE). Code of conduct: [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md). Security policy: [SECURITY.md](SECURITY.md).
