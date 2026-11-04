"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle that bounces the ball back to the bricks.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and bounces the ball back to the bricks.
    It has boundaries to prevent it from moving off-screen.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0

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
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)