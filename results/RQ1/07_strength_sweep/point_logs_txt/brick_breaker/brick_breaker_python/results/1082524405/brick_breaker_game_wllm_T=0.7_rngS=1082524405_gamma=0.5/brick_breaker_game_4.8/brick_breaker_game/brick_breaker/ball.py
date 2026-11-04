"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0, speed: Tuple[float, float] = (5.0, -5.0)) -> None:
        """
        Initialize the ball with position, size, and initial velocity.

        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
            speed: Initial velocity as (dx, dy) tuple (default: (5.0, -5.0))
        """
        self._radius = radius
        self._position = pygame.Vector2(x, y)
        self._velocity = pygame.Vector2(speed)
        self._rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    @property
    def position(self) -> pygame.Vector2:
        """Get the current position of the ball."""
        return self._position

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangle representation of the ball."""
        return self._rect

    @property
    def radius(self) -> float:
        """Get the radius of the ball."""
        return self._radius

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's position and rectangle representation
        according to its current velocity.
        """
        self._position += self._velocity
        self._rect.x = int(self._position.x - self._radius)
        self._rect.y = int(self._position.y - self._radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self._velocity.x *= -1
        if vertical:
            self._velocity.y *= -1