"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10):
        """Initialize the ball.

        Args:
            x: Initial x coordinate of the ball.
            y: Initial y coordinate of the ball.
            radius: Radius of the ball (default: 10).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = 5.0
        self.speed_y = -5.0
        self.color = (255, 255, 255)  # White color

    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """Bounce the ball off surfaces.

        Args:
            direction: Direction of bounce ('horizontal' or 'vertical').
        """
        if direction == 'horizontal':
            self.speed_x *= -1
        elif direction == 'vertical':
            self.speed_y *= -1

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular area of the ball.

        Returns:
            pygame.Rect: Rectangle representing the ball's position and size.
        """
        return pygame.Rect(
            int(self.x - self.radius),
            int(self.y - self.radius),
            self.radius * 2,
            self.radius * 2
        )