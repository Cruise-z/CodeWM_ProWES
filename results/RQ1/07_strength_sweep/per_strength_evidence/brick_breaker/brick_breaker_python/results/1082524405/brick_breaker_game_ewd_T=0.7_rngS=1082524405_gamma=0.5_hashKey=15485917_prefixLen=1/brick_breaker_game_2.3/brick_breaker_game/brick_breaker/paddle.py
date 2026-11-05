"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move left and right
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle's top-left corner
            y: Initial y coordinate of the paddle's top-left corner
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            delta_x: Amount to move the paddle horizontally (positive = right, negative = left)
        """
        self.x += delta_x

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            A tuple containing (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)