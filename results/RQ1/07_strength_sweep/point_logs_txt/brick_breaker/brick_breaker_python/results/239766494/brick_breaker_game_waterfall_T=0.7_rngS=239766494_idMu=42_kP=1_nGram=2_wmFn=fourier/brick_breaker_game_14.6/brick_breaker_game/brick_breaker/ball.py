"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], velocity: Tuple[int, int], radius: int = 10):
        """Initialize the ball.
        
        Args:
            position: Initial position of the ball (x, y).
            velocity: Initial velocity of the ball (dx, dy).
            radius: Radius of the ball.
        """
        self.radius = radius
        self.position = list(position)
        self.velocity = list(velocity)
        self.rect = pygame.Rect(
            self.position[0] - self.radius,
            self.position[1] - self.radius,
            self.radius * 2,
            self.radius * 2
        )

    def move(self) -> None:
        """Move the ball according to its velocity."""
        self.position[0] += self.velocity[0]
        self.position[1] += self.velocity[1]
        self.rect.x = self.position[0] - self.radius
        self.rect.y = self.position[1] - self.radius

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off a surface.
        
        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity[0] *= -1
        if vertical:
            self.velocity[1] *= -1