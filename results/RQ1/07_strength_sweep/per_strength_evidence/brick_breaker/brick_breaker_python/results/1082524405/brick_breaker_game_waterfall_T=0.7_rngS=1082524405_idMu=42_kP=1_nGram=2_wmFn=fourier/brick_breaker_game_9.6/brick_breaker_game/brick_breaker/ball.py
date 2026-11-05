"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, position: Tuple[float, float], velocity: Tuple[float, float], 
                 radius: int = 10, color: Tuple[int, int, int] = (255, 255, 255)):
        """Initialize the ball.
        
        Args:
            position: Initial position of the ball (x, y).
            velocity: Initial velocity of the ball (dx, dy).
            radius: Radius of the ball.
            color: RGB color tuple of the ball.
        """
        self.position = list(position)
        self.velocity = list(velocity)
        self.radius = radius
        self.color = color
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
        
        # Update the rect position
        self.rect.x = self.position[0] - self.radius
        self.rect.y = self.position[1] - self.radius

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity[0] *= -1
        if vertical:
            self.velocity[1] *= -1

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.
        
        Returns:
            The (x, y) position of the ball.
        """
        return tuple(self.position)

    def set_position(self, position: Tuple[float, float]) -> None:
        """Set the position of the ball.
        
        Args:
            position: The new (x, y) position of the ball.
        """
        self.position[:] = position
        self.rect.x = position[0] - self.radius
        self.rect.y = position[1] - self.radius

    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the ball.
        
        Returns:
            The (dx, dy) velocity of the ball.
        """
        return tuple(self.velocity)

    def set_velocity(self, velocity: Tuple[float, float]) -> None:
        """Set the velocity of the ball.
        
        Args:
            velocity: The new (dx, dy) velocity of the ball.
        """
        self.velocity[:] = velocity