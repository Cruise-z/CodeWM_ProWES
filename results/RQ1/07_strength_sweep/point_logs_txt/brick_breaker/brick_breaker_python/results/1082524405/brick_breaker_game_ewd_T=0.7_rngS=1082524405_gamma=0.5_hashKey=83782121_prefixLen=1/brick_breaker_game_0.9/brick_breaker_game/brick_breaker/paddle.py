"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Union


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize the Paddle.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: Union[int, float]) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        self.rect.x = int(self.x)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within screen boundaries.

        Args:
            screen_width: Width of the game screen
        """
        if self.x < 0:
            self.x = 0
        elif self.x > screen_width - self.width:
            self.x = screen_width - self.width
        self.rect.x = int(self.x)