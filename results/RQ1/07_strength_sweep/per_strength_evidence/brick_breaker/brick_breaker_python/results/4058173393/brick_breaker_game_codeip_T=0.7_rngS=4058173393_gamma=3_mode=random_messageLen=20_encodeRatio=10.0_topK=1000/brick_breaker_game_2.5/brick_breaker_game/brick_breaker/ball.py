"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """Initialize the ball.

        Args:
            x: Initial x-coordinate of the ball.
            y: Initial y-coordinate of the ball.
            radius: Radius of the ball.
            speed_x: Horizontal speed of the ball.
            speed_y: Vertical speed of the ball.
        """
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction.

        Args:
            horizontal: If True, reverse the horizontal speed.
            vertical: If True, reverse the vertical speed.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.

        Returns:
            A tuple containing the x and y coordinates of the ball's center.
        """
        return (self.rect.centerx, self.rect.centery)