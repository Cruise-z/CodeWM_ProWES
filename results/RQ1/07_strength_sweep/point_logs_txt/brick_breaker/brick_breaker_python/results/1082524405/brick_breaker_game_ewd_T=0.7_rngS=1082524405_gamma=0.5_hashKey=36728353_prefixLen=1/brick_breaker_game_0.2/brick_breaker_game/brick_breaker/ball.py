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
        self._x = x
        self._y = y
        self._radius = radius
        self._speed_x = speed_x
        self._speed_y = speed_y

    @property
    def x(self) -> float:
        """Get the x-coordinate of the ball's center."""
        return self._x

    @property
    def y(self) -> float:
        """Get the y-coordinate of the ball's center."""
        return self._y

    @property
    def radius(self) -> float:
        """Get the radius of the ball."""
        return self._radius

    @property
    def speed_x(self) -> float:
        """Get the horizontal speed of the ball."""
        return self._speed_x

    @property
    def speed_y(self) -> float:
        """Get the vertical speed of the ball."""
        return self._speed_y

    def move(self) -> None:
        """
        Move the ball by its speed.

        Updates the ball's position based on its current speed.
        """
        self._x += self._speed_x
        self._y += self._speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.

        Args:
            direction (str): The direction to bounce - 'horizontal' or 'vertical'.
        """
        if direction == 'horizontal':
            self._speed_x = -self._speed_x
        elif direction == 'vertical':
            self._speed_y = -self._speed_y
        else:
            raise ValueError("Direction must be 'horizontal' or 'vertical'")