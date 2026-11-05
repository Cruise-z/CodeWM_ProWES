"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

import pygame


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.x += self.speed * direction

    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the paddle.

        Returns:
            A pygame.Rect representing the paddle's current position and size
        """
        return pygame.Rect(
            int(self.x),
            int(self.y),
            int(self.width),
            int(self.height)
        )

    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.

        Args:
            screen_width: The width of the game screen
        """
        # Prevent paddle from going off the left side
        if self.x < 0:
            self.x = 0
        # Prevent paddle from going off the right side
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width