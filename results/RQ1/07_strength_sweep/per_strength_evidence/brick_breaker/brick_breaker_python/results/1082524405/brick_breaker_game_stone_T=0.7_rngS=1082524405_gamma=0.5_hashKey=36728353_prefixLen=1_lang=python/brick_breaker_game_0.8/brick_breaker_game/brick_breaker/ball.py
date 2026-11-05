"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize the ball with position and size.

        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 0.0
        self.velocity_y = 0.0
        self._rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the ball.

        Returns:
            A pygame.Rect representing the ball's bounding box
        """
        return self._rect

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
        self._rect.x = int(self.x - self.radius)
        self._rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's direction based on the bounce parameters.

        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y