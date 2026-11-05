"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, position: Tuple[int, int], radius: int = 10,
                 color: Tuple[int, int, int] = (255, 255, 255),
                 speed: Tuple[float, float] = (4.0, -4.0)) -> None:
        """Initialize the ball.

        Args:
            position: Initial position of the ball (x, y).
            radius: Radius of the ball.
            color: RGB color tuple for the ball.
            speed: Initial velocity of the ball (dx, dy).
        """
        self.radius = radius
        self.color = color
        self.speed = list(speed)
        self.rect = pygame.Rect(position[0] - radius, position[1] - radius,
                               radius * 2, radius * 2)

    def move(self) -> None:
        """Update the ball's position based on its speed."""
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, direction: str) -> None:
        """Change the ball's direction upon collision.

        Args:
            direction: The direction of the bounce ('horizontal' or 'vertical').
        """
        if direction == 'horizontal':
            self.speed[0] = -self.speed[0]
        elif direction == 'vertical':
            self.speed[1] = -self.speed[1]