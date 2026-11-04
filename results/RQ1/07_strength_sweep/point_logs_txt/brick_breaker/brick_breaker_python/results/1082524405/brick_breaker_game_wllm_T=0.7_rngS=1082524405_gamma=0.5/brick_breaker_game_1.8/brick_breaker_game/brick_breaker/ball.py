"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (5.0, -5.0)) -> None:
        """
        Initialize the ball with position, size, and initial velocity.

        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed: Initial velocity as (dx, dy) tuple (default: (5.0, -5.0))
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed = list(speed)
        self._original_speed = speed

    def move(self) -> None:
        """
        Update the ball's position based on its current velocity.
        """
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, axis: str) -> None:
        """
        Reverse the ball's velocity along the specified axis.

        Args:
            axis: Either 'horizontal' or 'vertical'
        """
        if axis == 'horizontal':
            self.speed[0] = -self.speed[0]
        elif axis == 'vertical':
            self.speed[1] = -self.speed[1]

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball to a new position and restore original speed.

        Args:
            x: New x-coordinate for the ball center
            y: New y-coordinate for the ball center
        """
        self.rect.x = x - self.radius
        self.rect.y = y - self.radius
        self.speed[0], self.speed[1] = self._original_speed