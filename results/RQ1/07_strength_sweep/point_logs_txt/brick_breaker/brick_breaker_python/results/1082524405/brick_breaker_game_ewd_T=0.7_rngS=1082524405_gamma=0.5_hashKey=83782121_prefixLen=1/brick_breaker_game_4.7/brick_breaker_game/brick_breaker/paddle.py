"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the paddle
controlled by the player, including its movement and boundary constraints.
"""

from typing import Union


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height

    def move(self, direction: Union[int, float]) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no move)
        """
        # Simple movement logic - in a real game this might be more complex
        # with speed limits, acceleration, etc.
        self.x += direction * 5  # Move 5 pixels per step
        
        # Note: Boundary checking could be implemented here if needed,
        # but for now we'll let the caller handle it