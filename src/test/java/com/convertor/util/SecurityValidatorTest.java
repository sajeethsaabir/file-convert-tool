package com.convertor.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SecurityValidatorTest {

    @TempDir
    Path tmp;

    @Test
    void validatePathRejectsNullAndBlank() {
        assertThrows(SecurityException.class, () -> SecurityValidator.validatePath(null, SecurityValidator.extMd()));
        assertThrows(SecurityException.class, () -> SecurityValidator.validatePath("   ", SecurityValidator.extMd()));
    }

    @Test
    void validatePathRejectsNullBytes() {
        assertThrows(SecurityException.class, () -> SecurityValidator.validatePath("a\0.md", SecurityValidator.extMd()));
    }

    @Test
    void validatePathRejectsBadExtension() {
        assertThrows(SecurityException.class, () -> SecurityValidator.validatePath("/tmp/x.txt", SecurityValidator.extMd()));
    }

    @Test
    void validateInputFileRejectsMissing() {
        assertThrows(SecurityException.class, () -> SecurityValidator.validateInputFile(tmp.resolve("nope.md").toString(), SecurityValidator.extMd()));
    }

    @Test
    void validateInputFileRejectsEmpty() throws Exception {
        Path f = tmp.resolve("empty.md");
        Files.writeString(f, "");
        assertThrows(SecurityException.class, () -> SecurityValidator.validateInputFile(f.toString(), SecurityValidator.extMd()));
    }

    @Test
    void validateInputFileAcceptsValid() throws Exception {
        Path f = tmp.resolve("ok.md");
        Files.writeString(f, "# hi");
        Path r = SecurityValidator.validateInputFile(f.toString(), SecurityValidator.extMd());
        assertTrue(Files.exists(r));
    }

    @Test
    void validateOutputFileAllowsNonexistent() throws Exception {
        Path out = tmp.resolve("new.md");
        Path r = SecurityValidator.validateOutputFile(out.toString(), SecurityValidator.extMd());
        assertEquals(out.toAbsolutePath().normalize(), r);
    }

    @Test
    void validateOutputFileRejectsMissingDir() {
        assertThrows(SecurityException.class, () -> SecurityValidator.validateOutputFile(tmp.resolve("nope/out.md").toString(), SecurityValidator.extMd()));
    }

    @Test
    void validateDocxMagicBytesRejectsBad() throws Exception {
        Path f = tmp.resolve("bad.docx");
        Files.write(f, "notzip".getBytes());
        assertThrows(SecurityException.class, () -> SecurityValidator.validateDocxMagicBytes(Files.newInputStream(f)));
    }

    @Test
    void validatePdfMagicBytesRejectsBad() throws Exception {
        Path f = tmp.resolve("bad.pdf");
        Files.write(f, "notpdf".getBytes());
        assertThrows(SecurityException.class, () -> SecurityValidator.validatePdfMagicBytes(Files.newInputStream(f)));
    }

    @Test
    void sanitizeRemovesControlChars() {
        assertEquals("ab", SecurityValidator.sanitize("a\0b\u0001"));
    }
}
