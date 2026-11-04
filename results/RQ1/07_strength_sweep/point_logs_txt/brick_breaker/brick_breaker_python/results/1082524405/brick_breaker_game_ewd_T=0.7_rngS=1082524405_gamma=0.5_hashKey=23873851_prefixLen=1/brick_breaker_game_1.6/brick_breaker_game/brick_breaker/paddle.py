"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int, height: int, speed: int = 5) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
            speed: Speed at which the paddle moves
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.speed: int = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def get_rect(self) -> Tuple[float, float, int, int]:
        """
        Get the rectangle representation of the paddle.
        
        Returns:
            A tuple representing the paddle's rectangle (x, y, width, height)
        """
        return (self.x, self.y, self.width, self.height)