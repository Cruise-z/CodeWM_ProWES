"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float = 400.0, y: float = 300.0, radius: int = 10):
        """
        Initialize the ball with position and size.

        Args:
            x: Initial x coordinate of the ball's center
            y: Initial y coordinate of the ball's center
            radius: Radius of the ball
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = 5.0
        self.speed_y = -5.0
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position and rectangle based on its velocity.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal direction
            vertical: If True, reverse the vertical direction
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y