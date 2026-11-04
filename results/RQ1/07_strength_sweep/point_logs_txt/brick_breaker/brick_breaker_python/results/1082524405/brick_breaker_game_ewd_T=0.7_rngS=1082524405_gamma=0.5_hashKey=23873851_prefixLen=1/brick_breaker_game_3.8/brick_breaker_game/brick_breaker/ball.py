"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0,
                 speed_y: float = -5.0) -> None:
        """Initialize the ball.

        Args:
            x: Initial x-coordinate of the ball.
            y: Initial y-coordinate of the ball.
            radius: Radius of the ball.
            speed_x: Horizontal speed of the ball.
            speed_y: Vertical speed of the ball.
        """
        self.radius = radius
        self.rect = pygame.Rect(x, y, radius * 2, radius * 2)
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """Change the ball's direction.

        Args:
            direction: Direction to bounce ('horizontal', 'vertical', or 'both').
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        elif direction == 'both':
            self.speed_x = -self.speed_x
            self.speed_y = -self.speed_y