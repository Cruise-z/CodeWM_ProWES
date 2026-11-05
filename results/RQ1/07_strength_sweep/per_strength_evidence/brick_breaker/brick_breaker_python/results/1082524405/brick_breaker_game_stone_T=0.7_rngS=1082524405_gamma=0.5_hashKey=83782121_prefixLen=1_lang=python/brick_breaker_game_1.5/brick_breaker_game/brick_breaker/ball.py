"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the ball with position, size, and initial velocity.

        Args:
            x (float): Initial x-coordinate of the ball center.
            y (float): Initial y-coordinate of the ball center.
            radius (int): Radius of the ball.
            speed_x (float): Initial horizontal speed of the ball.
            speed_y (float): Initial vertical speed of the ball.
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision.

        Args:
            direction (str): The direction of the bounce ('horizontal' or 'vertical').
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y