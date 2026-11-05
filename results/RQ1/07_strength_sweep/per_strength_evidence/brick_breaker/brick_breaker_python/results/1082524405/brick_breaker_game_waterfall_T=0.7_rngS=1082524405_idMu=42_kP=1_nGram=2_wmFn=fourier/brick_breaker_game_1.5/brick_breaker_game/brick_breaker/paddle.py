"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

from typing import Union


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.

    The paddle is controlled by the player and moves horizontally
    within the game boundaries. It has position, size, and speed properties.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, 
                 height: float = 10.0, speed: float = 5.0):
        """
        Initialize a new Paddle instance.

        Args:
            x (float): Initial x-coordinate of the paddle's center.
            y (float): Initial y-coordinate of the paddle's center.
            width (float): Width of the paddle. Defaults to 80.0.
            height (float): Height of the paddle. Defaults to 10.0.
            speed (float): Speed of the paddle movement. Defaults to 5.0.
        """
        self._x = x
        self._y = y
        self._width = width
        self._height = height
        self._speed = speed

    @property
    def x(self) -> float:
        """Get the x-coordinate of the paddle's center."""
        return self._x

    @x.setter
    def x(self, value: float) -> None:
        """Set the x-coordinate of the paddle's center."""
        self._x = value

    @property
    def y(self) -> float:
        """Get the y-coordinate of the paddle's center."""
        return self._y

    @y.setter
    def y(self, value: float) -> None:
        """Set the y-coordinate of the paddle's center."""
        self._y = value

    @property
    def width(self) -> float:
        """Get the width of the paddle."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the paddle."""
        return self._height

    @property
    def speed(self) -> float:
        """Get the speed of the paddle."""
        return self._speed

    def move_left(self) -> None:
        """
        Move the paddle to the left.

        This method updates the paddle's x-coordinate to move it leftward
        by its speed amount.
        """
        self._x -= self._speed

    def move_right(self, max_x: float) -> None:
        """
        Move the paddle to the right.

        Args:
            max_x (float): The maximum x-coordinate the paddle can reach.
        """
        self._x += self._speed
        # Ensure the paddle doesn't move beyond the right boundary
        if self._x + self._width / 2 > max_x:
            self._x = max_x - self._width / 2

    def get_boundary_coordinates(self) -> tuple[float, float, float, float]:
        """
        Get the paddle's bounding box coordinates.

        Returns:
            tuple[float, float, float, float]: Left, top, right, bottom coordinates
            of the paddle's bounding box.
        """
        left = self._x - self._width / 2
        top = self._y - self._height / 2
        right = self._x + self._width / 2
        bottom = self._y + self._height / 2
        return left, top, right, bottom

    def is_colliding_with(self, other_x: float, other_y: float, 
                         other_radius: float) -> bool:
        """
        Check if this paddle is colliding with a circular object.

        Args:
            other_x (float): X coordinate of the other object's center.
            other_y (float): Y coordinate of the other object's center.
            other_radius (float): Radius of the other object.

        Returns:
            bool: True if the paddle and the other object are colliding, False otherwise.
        """
        # Calculate the closest point on the paddle to the other object
        closest_x = max(self._x - self._width / 2, 
                       min(other_x, self._x + self._width / 2))
        closest_y = max(self._y - self._height / 2, 
                       min(other_y, self._y + self._height / 2))
        
        # Calculate the distance between the other object and this closest point
        distance_x = other_x - closest_x
        distance_y = other_y - closest_y
        
        # Check if the distance is less than or equal to the other object's radius
        distance_squared = distance_x**2 + distance_y**2
        return distance_squared <= other_radius**2