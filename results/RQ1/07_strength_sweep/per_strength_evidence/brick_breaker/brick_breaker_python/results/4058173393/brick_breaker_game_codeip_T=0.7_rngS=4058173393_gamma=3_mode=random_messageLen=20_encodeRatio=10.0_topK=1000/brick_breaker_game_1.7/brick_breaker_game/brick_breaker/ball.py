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
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed = list(speed)
        self.color = (255, 255, 255)  # White color

    def move(self) -> None:
        """Move the ball according to its speed."""
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal speed.
            vertical: If True, reverse the vertical speed.
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]