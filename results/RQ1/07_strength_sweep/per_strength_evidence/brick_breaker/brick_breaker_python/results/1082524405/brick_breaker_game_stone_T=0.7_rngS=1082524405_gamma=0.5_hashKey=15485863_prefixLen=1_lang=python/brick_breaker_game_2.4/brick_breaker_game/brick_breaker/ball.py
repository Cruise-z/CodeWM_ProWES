"""
Ball implementation for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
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
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Move the ball according to its current speed.

        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.

        Args:
            direction: Direction of bounce ('horizontal', 'vertical', or 'both')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        elif direction == 'both':
            self.speed_x = -self.speed_x
            self.speed_y = -self.speed_y