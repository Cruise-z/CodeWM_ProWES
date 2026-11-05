"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: The initial x-coordinate of the ball's center
            y: The initial y-coordinate of the ball's center
            radius: The radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = 4.0
        self.speed_y = -4.0
        self.color = (255, 255, 255)  # White color

    def move(self) -> None:
        """
        Update the ball's position based on its speed.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal speed
            vertical: If True, reverse the vertical speed
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the ball for collision detection.

        Returns:
            A pygame.Rect representing the ball's bounding box
        """
        return pygame.Rect(
            self.x - self.radius,
            self.y - self.radius,
            self.radius * 2,
            self.radius * 2
        )