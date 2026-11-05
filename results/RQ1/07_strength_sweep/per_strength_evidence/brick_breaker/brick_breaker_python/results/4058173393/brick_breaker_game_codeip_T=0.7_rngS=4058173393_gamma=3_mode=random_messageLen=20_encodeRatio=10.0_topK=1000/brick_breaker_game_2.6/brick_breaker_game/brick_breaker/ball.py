"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """Initialize the ball.

        Args:
            x: Initial x-coordinate of the ball center.
            y: Initial y-coordinate of the ball center.
            radius: Radius of the ball.
            speed: Initial velocity of the ball as (dx, dy).
        """
        self.radius = radius
        self.speed = list(speed)
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Move the ball according to its speed."""
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction.

        Args:
            horizontal: If True, reverse the horizontal speed.
            vertical: If True, reverse the vertical speed.
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]