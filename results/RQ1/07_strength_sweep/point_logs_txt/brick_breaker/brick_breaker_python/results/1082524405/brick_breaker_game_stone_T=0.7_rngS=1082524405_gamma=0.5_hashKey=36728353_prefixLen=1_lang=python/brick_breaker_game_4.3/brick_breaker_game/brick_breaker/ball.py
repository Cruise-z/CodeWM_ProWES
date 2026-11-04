"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], velocity: Tuple[int, int], radius: int = 10):
        """
        Initialize the ball.

        Args:
            position: Initial position (x, y) of the ball
            velocity: Initial velocity (dx, dy) of the ball
            radius: Radius of the ball
        """
        self.radius = radius
        self.position = list(position)
        self.velocity = list(velocity)
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the ball.

        Returns:
            pygame.Rect representing the ball's position and size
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
        """
        Move the ball based on its velocity.
        Updates the position and rectangle.
        """
        self.position[0] += self.velocity[0]
        self.position[1] += self.velocity[1]
        self._rect = None  # Invalidate cached rect

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.velocity[0] = -self.velocity[0]
        if vertical:
            self.velocity[1] = -self.velocity[1]