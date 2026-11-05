"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.

    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling off the screen.
    """

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0):
        """
        Initialize a new Paddle instance.

        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (float): Width of the paddle.
            height (float): Height of the paddle.
            speed (float): Horizontal movement speed of the paddle. Defaults to 8.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction (int): Direction to move the paddle.
                           -1 for left, 1 for right, 0 for no movement.
        """
        self.x += self.speed * direction

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the paddle.

        Returns:
            Tuple[float, float, float, float]: A tuple representing
            (x, y, width, height) of the paddle's bounding box.
        """
        return (self.x, self.y, self.width, self.height)