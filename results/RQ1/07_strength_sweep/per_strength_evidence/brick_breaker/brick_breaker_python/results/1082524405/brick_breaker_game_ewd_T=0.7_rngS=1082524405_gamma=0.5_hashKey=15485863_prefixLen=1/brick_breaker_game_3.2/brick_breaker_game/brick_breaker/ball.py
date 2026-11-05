"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0) -> None:
        """
        Initialize the ball with position, size, and initial velocity.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        Updates the ball's rect for collision detection.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, axis: str) -> None:
        """
        Change the ball's direction based on the bounce axis.

        Args:
            axis: Either 'horizontal' or 'vertical' to specify bounce direction
        """
        if axis == 'horizontal':
            self.speed_x = -self.speed_x
        elif axis == 'vertical':
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.

        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)