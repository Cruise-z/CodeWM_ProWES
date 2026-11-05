"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

from typing import Optional


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.

    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 7.0):
        """
        Initialize a new Paddle instance.

        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle (default: 80.0).
            height (float): Height of the paddle (default: 10.0).
            speed (float): Speed of the paddle movement (default: 7.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: Optional[str] = None) -> None:
        """
        Move the paddle left or right.

        Args:
            direction (Optional[str]): Direction to move ('left' or 'right').
                                       If None, no movement occurs.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the paddle.

        Returns:
            tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the paddle.

        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y

    def get_dimensions(self) -> tuple[float, float]:
        """
        Get the dimensions of the paddle.

        Returns:
            tuple[float, float]: A tuple containing (width, height).
        """
        return (self.width, self.height)

    def set_dimensions(self, width: float, height: float) -> None:
        """
        Set the dimensions of the paddle.

        Args:
            width (float): New width of the paddle.
            height (float): New height of the paddle.
        """
        self.width = width
        self.height = height

    def get_bounds(self) -> tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.

        Returns:
            tuple[float, float, float, float]: A tuple containing
            (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)