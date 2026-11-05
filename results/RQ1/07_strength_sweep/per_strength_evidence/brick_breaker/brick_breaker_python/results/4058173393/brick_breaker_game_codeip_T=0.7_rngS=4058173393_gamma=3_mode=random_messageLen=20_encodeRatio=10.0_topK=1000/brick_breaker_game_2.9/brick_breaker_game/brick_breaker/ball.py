"""Ball entity module for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """Initialize the ball with position, radius, and initial velocity.

        Args:
            x: Initial x-coordinate of the ball.
            y: Initial y-coordinate of the ball.
            radius: Radius of the ball (default: 10).
            speed: Initial velocity as (dx, dy) tuple (default: (4.0, -4.0)).
        """
        self.radius = radius
        self.rect = pygame.Rect(x, y, radius * 2, radius * 2)
        self.dx = speed[0]
        self.dy = speed[1]

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.rect.x += self.dx
        self.rect.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy