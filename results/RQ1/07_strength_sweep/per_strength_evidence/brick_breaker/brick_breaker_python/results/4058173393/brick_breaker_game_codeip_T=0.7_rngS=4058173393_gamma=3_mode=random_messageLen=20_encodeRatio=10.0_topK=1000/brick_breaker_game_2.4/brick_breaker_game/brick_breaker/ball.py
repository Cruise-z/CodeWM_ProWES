"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (5.0, -5.0)):
        """Initialize the ball.

        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball
            speed: Initial speed as (dx, dy) tuple
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.dx = speed[0]
        self.dy = speed[1]
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Update the ball position based on its velocity."""
        self.x += self.dx
        self.y += self.dy
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction.

        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy