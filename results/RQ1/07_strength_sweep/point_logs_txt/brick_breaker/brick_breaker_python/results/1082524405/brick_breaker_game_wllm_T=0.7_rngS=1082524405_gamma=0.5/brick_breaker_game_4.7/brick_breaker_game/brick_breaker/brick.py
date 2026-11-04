"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Initialize the brick with position, size, and color.

        Args:
            x: x-coordinate of the brick's top-left corner
            y: y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
            color: RGB color tuple of the brick (default: (255, 0, 0) - red)
        """
        self._width = width
        self._height = height
        self._position = pygame.Vector2(x, y)
        self._color = color
        self._rect = pygame.Rect(x, y, width, height)
        self._is_destroyed = False

    @property
    def position(self) -> pygame.Vector2:
        """Get the current position of the brick."""
        return self._position

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangle representation of the brick."""
        return self._rect

    @property
    def width(self) -> float:
        """Get the width of the brick."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the brick."""
        return self._height

    @property
    def color(self) -> Tuple[int, int, int]:
        """Get the color of the brick."""
        return self._color

    @property
    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._is_destroyed

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's destroyed flag to True, indicating
        that it should no longer be rendered or considered in collision detection.
        """
        self._is_destroyed = True