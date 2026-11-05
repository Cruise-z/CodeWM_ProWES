"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """Initialize the ball.

        Args:
            x: Initial x position of the ball center
            y: Initial y position of the ball center
            radius: Radius of the ball
            speed_x: Horizontal speed of the ball
            speed_y: Vertical speed of the ball
        """
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.color = (255, 255, 255)  # White color

    def move(self) -> None:
        """Move the ball according to its current speed."""
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """Change the ball's direction.

        Args:
            direction: Either 'horizontal' or 'vertical' to specify bounce direction
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y

    def reset_position(self, x: float, y: float) -> None:
        """Reset the ball's position.

        Args:
            x: New x position for the ball center
            y: New y position for the ball center
        """
        self.rect.x = x - self.radius
        self.rect.y = y - self.radius