"""Paddle entity for the brick breaker game."""

import pygame


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x coordinate of the paddle.
            y: Initial y coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 10

    def move_left(self) -> None:
        """Move the paddle to the left."""
        self.x -= self.speed

    def move_right(self) -> None:
        """Move the paddle to the right."""
        self.x += self.speed

    def get_rect(self) -> pygame.Rect:
        """Get the pygame rectangle representation of the paddle.
        
        Returns:
            A pygame.Rect object representing the paddle's position and size.
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)