"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize the paddle.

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
        self.speed = 8.0
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the paddle.

        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x,
                self.y,
                self.width,
                self.height
            )
        return self._rect

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self._rect = None  # Invalidate cached rect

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
        self._rect = None  # Invalidate cached rect