"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.

    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float, speed_x: float = 5.0, speed_y: float = 5.0):
        """
        Initialize a new Ball instance.

        Args:
            x (float): Initial x-coordinate of the ball's center.
            y (float): Initial y-coordinate of the ball's center.
            radius (float): Radius of the ball.
            speed_x (float): Horizontal speed of the ball. Defaults to 5.0.
            speed_y (float): Vertical speed of the ball. Defaults to 5.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.

        Args:
            direction (str): The direction of the bounce ('horizontal' or 'vertical').
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y