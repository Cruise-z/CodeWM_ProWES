"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, position: Tuple[int, int] = (400, 300),
                 velocity: Tuple[int, int] = (5, -5),
                 radius: int = 10,
                 color: Tuple[int, int, int] = (255, 255, 255)):
        """Initialize the ball.

        Args:
            position: Initial position of the ball (x, y).
            velocity: Initial velocity of the ball (dx, dy).
            radius: Radius of the ball.
            color: RGB color tuple for the ball.
        """
        self.position = list(position)
        self.velocity = list(velocity)
        self.radius = radius
        self.color = color
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular bounding box of the ball.

        Returns:
            pygame.Rect: The rectangle representing the ball's position and size.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.position[0] - self.radius,
                self.position[1] - self.radius,
                self.radius * 2,
                self.radius * 2
            )
        return self._rect

    def move(self) -> None:
        """Move the ball according to its velocity."""
        self.position[0] += self.velocity[0]
        self.position[1] += self.velocity[1]
        self._rect = None  # Invalidate cached rect

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity[0] = -self.velocity[0]
        if vertical:
            self.velocity[1] = -self.velocity[1]
        self._rect = None  # Invalidate cached rect