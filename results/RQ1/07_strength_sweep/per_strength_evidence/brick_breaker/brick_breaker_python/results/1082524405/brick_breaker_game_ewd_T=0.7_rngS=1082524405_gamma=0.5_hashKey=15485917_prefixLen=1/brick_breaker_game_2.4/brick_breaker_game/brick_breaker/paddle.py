"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle at the bottom of the screen.
"""

from typing import Optional


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: The initial x-coordinate of the paddle.
            y: The initial y-coordinate of the paddle.
            width: The width of the paddle.
            height: The height of the paddle.
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally by the given amount.

        Args:
            delta_x: The amount to move the paddle horizontally.
        """
        self.x += delta_x

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position explicitly.

        Args:
            x: The new x-coordinate.
            y: The new y-coordinate.
        """
        self.x = x
        self.y = y

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.

        Returns:
            A tuple representing (x, y, width, height) of the paddle.
        """
        return (self.x, self.y, self.width, self.height)

    def is_colliding_with(self, other: 'Paddle') -> bool:
        """
        Check if this paddle collides with another object.
        Note: This method is a placeholder and would typically be
        implemented in a more complex collision system.

        Args:
            other: Another object to check collision with.

        Returns:
            Always returns False as a placeholder.
        """
        return False


# Helper type alias for clarity
Tuple = tuple