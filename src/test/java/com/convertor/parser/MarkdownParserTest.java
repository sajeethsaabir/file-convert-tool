package com.convertor.parser;

import com.convertor.model.MarkdownDocument;
import com.convertor.model.MarkdownDocument.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MarkdownParserTest {

    @Test
    void parsesHeading() {
        MarkdownDocument d = new MarkdownParser().parse("# Title");
        assertEquals(1, d.blocks().size());
        assertInstanceOf(Heading.class, d.blocks().get(0));
        assertEquals(1, ((Heading) d.blocks().get(0)).level());
    }

    @Test
    void parsesParagraph() {
        MarkdownDocument d = new MarkdownParser().parse("hello world");
        assertEquals(1, d.blocks().size());
        assertInstanceOf(Paragraph.class, d.blocks().get(0));
    }

    @Test
    void parsesCodeBlock() {
        MarkdownDocument d = new MarkdownParser().parse("```java\nint x=1;\n```");
        assertEquals(1, d.blocks().size());
        assertInstanceOf(CodeBlock.class, d.blocks().get(0));
        assertEquals("java", ((CodeBlock) d.blocks().get(0)).language());
    }

    @Test
    void parsesUnorderedList() {
        MarkdownDocument d = new MarkdownParser().parse("- a\n- b");
        assertEquals(1, d.blocks().size());
        assertInstanceOf(ListBlock.class, d.blocks().get(0));
        assertFalse(((ListBlock) d.blocks().get(0)).ordered());
        assertEquals(List.of("a", "b"), ((ListBlock) d.blocks().get(0)).items());
    }

    @Test
    void parsesOrderedList() {
        MarkdownDocument d = new MarkdownParser().parse("1. a\n2. b");
        assertEquals(1, d.blocks().size());
        assertTrue(((ListBlock) d.blocks().get(0)).ordered());
    }

    @Test
    void parsesTable() {
        MarkdownDocument d = new MarkdownParser().parse("| h1 | h2 |\n|---|---|\n| a | b |");
        assertEquals(1, d.blocks().size());
        assertInstanceOf(Table.class, d.blocks().get(0));
        assertEquals(2, ((Table) d.blocks().get(0)).headers().size());
    }

    @Test
    void parsesHorizontalRule() {
        MarkdownDocument d = new MarkdownParser().parse("---");
        assertEquals(1, d.blocks().size());
        assertInstanceOf(HorizontalRule.class, d.blocks().get(0));
    }

    @Test
    void emptyInputYieldsEmptyDoc() {
        MarkdownDocument d = new MarkdownParser().parse("");
        assertTrue(d.blocks().isEmpty());
    }

    @Test
    void nullInputYieldsEmptyDoc() {
        MarkdownDocument d = new MarkdownParser().parse(null);
        assertTrue(d.blocks().isEmpty());
    }
}
