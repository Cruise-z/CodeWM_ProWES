"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """Initialize the ball.

        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed: Initial velocity as (x_speed, y_speed) tuple (default: (4.0, -4.0))
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed = list(speed)
        self.original_speed = speed

    def move(self) -> None:
        """Update the ball's position based on its speed."""
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal speed
            vertical: If True, reverse the vertical speed
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]

    def reset(self, x: float, y: float) -> None:
        """Reset the ball to initial position and speed.

        Args:
            x: New x coordinate for the ball center
            y: New y coordinate for the ball center
        """
        self.rect.x = x - self.radius
        self.rect.y = y - self.radius
        self.speed[0] = self.original_speed[0]
        self.speed[1] = self.original_speed[1]