"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float = 400, y: float = 300, radius: int = 10):
        """Initialize the ball.
        
        Args:
            x: Initial x position of the ball.
            y: Initial y position of the ball.
            radius: Radius of the ball.
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed_x = 5.0
        self.speed_y = -5.0

    def move(self) -> None:
        """Move the ball according to its speed."""
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse the horizontal speed.
            vertical: If True, reverse the vertical speed.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y