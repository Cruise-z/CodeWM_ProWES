"""
Brick module for the Brick Breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.

    Each brick has a position, size, and a destroyed state. When hit by the ball,
    the brick can be marked as destroyed and removed from the game.
    """

    def __init__(self, x: float, y: float, width: float = 60.0, 
                 height: float = 20.0, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.

        Args:
            x (float): X-coordinate of the brick's center.
            y (float): Y-coordinate of the brick's center.
            width (float): Width of the brick. Defaults to 60.0.
            height (float): Height of the brick. Defaults to 20.0.
            color (Tuple[int, int, int]): RGB color tuple of the brick. 
                                          Defaults to red (255, 0, 0).
        """
        self._x = x
        self._y = y
        self._width = width
        self._height = height
        self._color = color
        self._destroyed = False

    @property
    def x(self) -> float:
        """Get the x-coordinate of the brick's center."""
        return self._x

    @x.setter
    def x(self, value: float) -> None:
        """Set the x-coordinate of the brick's center."""
        self._x = value

    @property
    def y(self) -> float:
        """Get the y-coordinate of the brick's center."""
        return self._y

    @y.setter
    def y(self, value: float) -> None:
        """Set the y-coordinate of the brick's center."""
        self._y = value

    @property
    def width(self) -> float:
        """Get the width of the brick."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the brick."""
        return self._height

    @property
    def color(self) -> Tuple[int, int, int]:
        """Get the RGB color of the brick."""
        return self._color

    @property
    def destroyed(self) -> bool:
        """Check if the brick has been destroyed."""
        return self._destroyed

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Once destroyed, the brick should no longer be rendered or considered
        in collision detection.
        """
        self._destroyed = True

    def get_boundary_coordinates(self) -> Tuple[float, float, float, float]:
        """
        Get the brick's bounding box coordinates.

        Returns:
            Tuple[float, float, float, float]: Left, top, right, bottom coordinates
            of the brick's bounding box.
        """
        left = self._x - self._width / 2
        top = self._y - self._height / 2
        right = self._x + self._width / 2
        bottom = self._y + self._height / 2
        return left, top, right, bottom