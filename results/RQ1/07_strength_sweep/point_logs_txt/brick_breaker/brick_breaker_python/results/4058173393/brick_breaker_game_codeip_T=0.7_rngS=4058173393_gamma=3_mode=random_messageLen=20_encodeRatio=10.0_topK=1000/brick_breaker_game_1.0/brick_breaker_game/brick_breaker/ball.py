"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (5.0, -5.0)):
        """Initialize the ball.

        Args:
            x: Initial x position of the ball.
            y: Initial y position of the ball.
            radius: Radius of the ball.
            speed: Initial speed as (x_speed, y_speed).
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed[0]
        self.speed_y = speed[1]
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Move the ball according to its speed."""
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse the horizontal direction.
            vertical: If True, reverse the vertical direction.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y