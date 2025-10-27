package com.send.message.entity;

import java.time.LocalDateTime;

public record Message(String content, LocalDateTime timestamp)
{}
