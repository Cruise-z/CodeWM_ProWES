"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0,
                 speed_x: float = 5.0, speed_y: float = -5.0,
                 color: Tuple[int, int, int] = (255, 255, 255)):
        """Initialize the ball.

        Args:
            x: Initial x position of the ball.
            y: Initial y position of the ball.
            radius: Radius of the ball.
            speed_x: Initial horizontal speed of the ball.
            speed_y: Initial vertical speed of the ball.
            color: RGB color tuple of the ball.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = color
        self._rect = None

    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse horizontal direction.
            vertical: If True, reverse vertical direction.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the ball.

        Returns:
            pygame.Rect representing the ball's boundaries.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.radius,
                self.y - self.radius,
                self.radius * 2,
                self.radius * 2
            )
        else:
            self._rect.centerx = self.x
            self._rect.centery = self.y
        return self._rect

    def reset_position(self, x: float, y: float) -> None:
        """Reset the ball to a new position.

        Args:
            x: New x position.
            y: New y position.
        """
        self.x = x
        self.y = y
        self._rect = None