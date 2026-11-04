"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0) -> None:
        """
        Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular bounding box of the paddle.

        Returns:
            pygame.Rect representing the paddle's position and size
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.width // 2,
                self.y - self.height // 2,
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

    def clamp_to_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within screen boundaries.

        Args:
            screen_width: Width of the screen to constrain within
        """
        # Ensure paddle doesn't go beyond left edge
        if self.x - self.width // 2 < 0:
            self.x = self.width // 2
        # Ensure paddle doesn't go beyond right edge
        elif self.x + self.width // 2 > screen_width:
            self.x = screen_width - self.width // 2
        self._rect = None  # Invalidate cached rect