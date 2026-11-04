"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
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

    def move(self, dx: float) -> None:
        """
        Move the paddle horizontally by the specified distance.
        
        Args:
            dx: Horizontal displacement amount
        """
        self.x += dx

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the paddle.
        
        Returns:
            A tuple representing (x, y, width, height) of the paddle
        """
        return (self.x, self.y, self.width, self.height)