"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle in the game. The paddle handles movement and boundary checks.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to bounce the ball back to the bricks.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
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
            delta_x: Distance to move the paddle horizontally
        """
        self.x += delta_x

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.
        
        Returns:
            A tuple containing (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)