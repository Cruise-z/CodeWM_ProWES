"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: int, y: int, radius: int = 10, speed_x: int = 5, speed_y: int = 5):
        """Initialize the ball.

        Args:
            x: Initial x coordinate of the ball's center.
            y: Initial y coordinate of the ball's center.
            radius: Radius of the ball (default: 10).
            speed_x: Horizontal speed of the ball (default: 5).
            speed_y: Vertical speed of the ball (default: 5).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Move the ball by its speed."""
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = self.x - self.radius
        self.rect.y = self.y - self.radius

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse horizontal direction.
            vertical: If True, reverse vertical direction.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y