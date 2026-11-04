"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: int, y: int, dx: int, dy: int) -> None:
        """
        Initialize the ball with position and velocity.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.rect = pygame.Rect(x, y, 10, 10)
        self.dx = dx
        self.dy = dy

    def move(self) -> None:
        """
        Move the ball according to its velocity.
        
        Updates the ball's position based on its horizontal and vertical
        velocities.
        """
        self.rect.x += self.dx
        self.rect.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy