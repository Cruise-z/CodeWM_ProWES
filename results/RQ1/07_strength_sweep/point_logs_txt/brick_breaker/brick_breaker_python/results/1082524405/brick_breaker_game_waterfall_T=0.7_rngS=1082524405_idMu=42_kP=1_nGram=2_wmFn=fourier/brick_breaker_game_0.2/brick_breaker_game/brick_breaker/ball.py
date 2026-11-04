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

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal (bool): If True, reverse the horizontal direction.
            vertical (bool): If True, reverse the vertical direction.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the ball.

        Returns:
            Tuple[float, float, float, float]: A tuple representing
            (x, y, width, height) of the ball's bounding box.
        """
        width = self.radius * 2
        height = self.radius * 2
        return (self.x - self.radius, self.y - self.radius, width, height)