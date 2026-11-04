"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """Initialize the ball with position, size, and initial velocity.
        
        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y