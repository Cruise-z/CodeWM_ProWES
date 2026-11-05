"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize the ball.

        Args:
            x: Initial x coordinate of the ball
            y: Initial y coordinate of the ball
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 0.0
        self.dy = 0.0
        self.speed = 5.0

    def move(self) -> None:
        """
        Move the ball based on its velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy

    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the ball.

        Returns:
            pygame.Rect: Rectangle representing the ball's position and size
        """
        return pygame.Rect(
            int(self.x - self.radius),
            int(self.y - self.radius),
            int(self.radius * 2),
            int(self.radius * 2)
        )

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position.

        Args:
            x: New x coordinate
            y: New y coordinate
        """
        self.x = x
        self.y = y

    def set_velocity(self, dx: float, dy: float) -> None:
        """
        Set the ball's velocity.

        Args:
            dx: Horizontal velocity
            dy: Vertical velocity
        """
        self.dx = dx
        self.dy = dy