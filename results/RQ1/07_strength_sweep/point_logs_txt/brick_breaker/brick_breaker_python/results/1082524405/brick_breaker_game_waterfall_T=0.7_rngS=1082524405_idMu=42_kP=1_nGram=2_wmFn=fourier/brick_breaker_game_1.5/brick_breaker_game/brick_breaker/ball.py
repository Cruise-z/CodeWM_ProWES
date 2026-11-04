"""
Ball module for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import math
from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.

    The ball moves around the screen and bounces off surfaces according to
    physics rules. It has position, velocity, and radius properties.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 velocity_x: float = 3.0, velocity_y: float = -3.0):
        """
        Initialize a new Ball instance.

        Args:
            x (float): Initial x-coordinate of the ball's center.
            y (float): Initial y-coordinate of the ball's center.
            radius (float): Radius of the ball. Defaults to 10.0.
            velocity_x (float): Initial horizontal velocity. Defaults to 3.0.
            velocity_y (float): Initial vertical velocity. Defaults to -3.0.
        """
        self._x = x
        self._y = y
        self._radius = radius
        self._velocity_x = velocity_x
        self._velocity_y = velocity_y

    @property
    def x(self) -> float:
        """Get the x-coordinate of the ball's center."""
        return self._x

    @x.setter
    def x(self, value: float) -> None:
        """Set the x-coordinate of the ball's center."""
        self._x = value

    @property
    def y(self) -> float:
        """Get the y-coordinate of the ball's center."""
        return self._y

    @y.setter
    def y(self, value: float) -> None:
        """Set the y-coordinate of the ball's center."""
        self._y = value

    @property
    def radius(self) -> float:
        """Get the radius of the ball."""
        return self._radius

    @property
    def velocity_x(self) -> float:
        """Get the horizontal velocity of the ball."""
        return self._velocity_x

    @velocity_x.setter
    def velocity_x(self, value: float) -> None:
        """Set the horizontal velocity of the ball."""
        self._velocity_x = value

    @property
    def velocity_y(self) -> float:
        """Get the vertical velocity of the ball."""
        return self._velocity_y

    @velocity_y.setter
    def velocity_y(self, value: float) -> None:
        """Set the vertical velocity of the ball."""
        self._velocity_y = value

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.

        This method should be called each frame to advance the ball's motion.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal (bool): If True, reverse the horizontal velocity.
            vertical (bool): If True, reverse the vertical velocity.
        """
        if horizontal:
            self._velocity_x = -self._velocity_x
        if vertical:
            self._velocity_y = -self._velocity_y

    def get_boundary_coordinates(self) -> Tuple[float, float, float, float]:
        """
        Get the ball's bounding box coordinates.

        Returns:
            Tuple[float, float, float, float]: Left, top, right, bottom coordinates
            of the ball's bounding box.
        """
        left = self._x - self._radius
        top = self._y - self._radius
        right = self._x + self._radius
        bottom = self._y + self._radius
        return left, top, right, bottom

    def is_colliding_with(self, other_x: float, other_y: float, 
                         other_radius: float) -> bool:
        """
        Check if this ball is colliding with another circular object.

        Args:
            other_x (float): X coordinate of the other object's center.
            other_y (float): Y coordinate of the other object's center.
            other_radius (float): Radius of the other object.

        Returns:
            bool: True if the balls are colliding, False otherwise.
        """
        distance_squared = (self._x - other_x)**2 + (self._y - other_y)**2
        radii_sum = self._radius + other_radius
        return distance_squared <= radii_sum**2