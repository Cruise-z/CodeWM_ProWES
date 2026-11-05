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
        Initialize the ball.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = 5.0
        self.speed_y = -5.0
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the ball.

        Returns:
            pygame.Rect: Rectangle representing the ball's position and size
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.radius,
                self.y - self.radius,
                self.radius * 2,
                self.radius * 2
            )
        return self._rect

    def move(self) -> None:
        """
        Move the ball according to its current speed.

        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect = None  # Invalidate cached rect

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.

        Args:
            direction: Direction of bounce ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y