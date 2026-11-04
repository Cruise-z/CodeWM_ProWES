"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: float, speed_x: float = 5.0, speed_y: float = -5.0) -> None:
        """
        Initialize the ball with position, size, and initial velocity.

        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball
            speed_x: Initial horizontal speed (positive = right, negative = left)
            speed_y: Initial vertical speed (positive = down, negative = up)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its current velocity.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Reverse the ball's velocity in the specified direction.

        Args:
            direction: Either 'horizontal' or 'vertical'
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y