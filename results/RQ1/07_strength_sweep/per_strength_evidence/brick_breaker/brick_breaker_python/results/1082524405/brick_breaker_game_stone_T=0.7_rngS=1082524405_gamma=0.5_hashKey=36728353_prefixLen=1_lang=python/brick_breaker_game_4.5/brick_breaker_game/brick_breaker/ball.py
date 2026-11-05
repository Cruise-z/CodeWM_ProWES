"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """
        Initialize the ball.

        Args:
            x: Initial x coordinate
            y: Initial y coordinate
            radius: Radius of the ball
            speed: Initial velocity as (dx, dy)
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed = list(speed)
        self._color = (255, 255, 255)  # White color

    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse horizontal direction
            vertical: If True, reverse vertical direction
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]

    @property
    def color(self) -> Tuple[int, int, int]:
        """Get the color of the ball."""
        return self._color

    @color.setter
    def color(self, value: Tuple[int, int, int]) -> None:
        """Set the color of the ball."""
        self._color = value