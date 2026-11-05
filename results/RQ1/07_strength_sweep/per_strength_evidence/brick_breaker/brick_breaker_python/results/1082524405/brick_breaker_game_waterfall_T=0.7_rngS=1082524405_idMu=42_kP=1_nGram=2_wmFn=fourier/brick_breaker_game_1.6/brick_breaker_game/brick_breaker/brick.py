"""
Brick module for the Brick Breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.

    Each brick has a position, dimensions, and a destruction state.
    """

    def __init__(self, x: float, y: float, width: float = 60.0, height: float = 20.0):
        """
        Initialize a new Brick instance.

        Args:
            x (float): Initial x-coordinate of the brick.
            y (float): Initial y-coordinate of the brick.
            width (float): Width of the brick (default: 60.0).
            height (float): Height of the brick (default: 20.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Once destroyed, the brick will not be rendered or interacted with
        during gameplay.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.

        Returns:
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.

        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the brick.

        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y

    def get_dimensions(self) -> Tuple[float, float]:
        """
        Get the dimensions of the brick.

        Returns:
            Tuple[float, float]: A tuple containing (width, height).
        """
        return (self.width, self.height)

    def set_dimensions(self, width: float, height: float) -> None:
        """
        Set the dimensions of the brick.

        Args:
            width (float): New width of the brick.
            height (float): New height of the brick.
        """
        self.width = width
        self.height = height

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.

        Returns:
            Tuple[float, float, float, float]: A tuple containing
            (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)