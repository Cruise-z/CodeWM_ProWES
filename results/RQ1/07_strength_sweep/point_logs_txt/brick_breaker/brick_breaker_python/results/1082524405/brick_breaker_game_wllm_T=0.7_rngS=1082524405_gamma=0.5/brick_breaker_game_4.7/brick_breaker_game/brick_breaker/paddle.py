"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 8.0) -> None:
        """
        Initialize the paddle with position, size, and movement speed.

        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 15.0)
            speed: Movement speed of the paddle in pixels per frame (default: 8.0)
        """
        self._width = width
        self._height = height
        self._position = pygame.Vector2(x, y)
        self._speed = speed
        self._rect = pygame.Rect(x, y, width, height)

    @property
    def position(self) -> pygame.Vector2:
        """Get the current position of the paddle."""
        return self._position

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangle representation of the paddle."""
        return self._rect

    @property
    def width(self) -> float:
        """Get the width of the paddle."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the paddle."""
        return self._height

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self._position.x += direction * self._speed
        self._rect.x = int(self._position.x)