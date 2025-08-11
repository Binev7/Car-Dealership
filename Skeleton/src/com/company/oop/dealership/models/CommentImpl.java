package com.company.oop.dealership.models;

import com.company.oop.dealership.models.contracts.Comment;
import com.company.oop.dealership.utils.ValidationHelpers;

import static java.lang.String.format;

public class CommentImpl implements Comment {

    public static final int CONTENT_LEN_MIN = 3;
    public static final int CONTENT_LEN_MAX = 200;
    private static final String CONTENT_LEN_ERR = format(
            "Content must be between %d and %d characters long!",
            CONTENT_LEN_MIN,
            CONTENT_LEN_MAX);

    public static final int AUTHOR_LEN_MIN = 2;
    public static final int AUTHOR_LEN_MAX = 15;
    private static final String AUTHOR_LEN_ERR = format(
            "Author must be between %d and %d characters long!",
            AUTHOR_LEN_MIN,
            AUTHOR_LEN_MAX);

    private final String content;
    private final String author;

    public CommentImpl(String content, String author) {
        ValidationHelpers.validateStringLength(content, CONTENT_LEN_MIN, CONTENT_LEN_MAX, CONTENT_LEN_ERR);
        ValidationHelpers.validateStringLength(author, AUTHOR_LEN_MIN, AUTHOR_LEN_MAX, AUTHOR_LEN_ERR);
        this.content = content;
        this.author = author;
    }

    @Override
    public String getAuthor() {
        return author;
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return String.format("----------\n" +
                "%s\n" +
                "User: %s\n" +
                "----------", content, author);
    }
}