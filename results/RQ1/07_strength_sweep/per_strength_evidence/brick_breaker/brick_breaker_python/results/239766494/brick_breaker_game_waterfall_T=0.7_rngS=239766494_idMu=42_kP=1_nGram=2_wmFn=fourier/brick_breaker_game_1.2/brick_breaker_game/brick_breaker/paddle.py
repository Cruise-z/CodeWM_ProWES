"""Paddle entity for the brick breaker game."""

import pygame


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float) -> None:
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x coordinate of the paddle.
            y: Initial y coordinate of the paddle.
            width: Width of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = 10
        self.speed = 10
        self.rect = pygame.Rect(x, y, width, self.height)

    def move_left(self) -> None:
        """Move the paddle to the left."""
        self.x -= self.speed
        self.rect.x = int(self.x)

    def move_right(self) -> None:
        """Move the paddle to the right."""
        self.x += self.speed
        self.rect.x = int(self.x)