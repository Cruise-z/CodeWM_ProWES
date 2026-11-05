"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
velocity, and rendering within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize the ball with position and dimensions.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            width: Width of the ball
            height: Height of the ball
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.velocity_x = 5.0
        self.velocity_y = -5.0
        self.rect = pygame.Rect(x, y, width, height)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.

        Moves the ball by adding its velocity to its current position
        and updates the underlying rectangle for collision detection.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
        self.rect.x = int(self.x)
        self.rect.y = int(self.y)

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.

        Args:
            direction: String indicating which axis to reverse ('x' or 'y')
        """
        if direction == 'x':
            self.velocity_x = -self.velocity_x
        elif direction == 'y':
            self.velocity_y = -self.velocity_y