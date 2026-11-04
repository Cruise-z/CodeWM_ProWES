"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can exist or be destroyed. When destroyed, they disappear from play.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 20) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 80)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

    def destroy(self) -> None:
        """
        Destroy the brick.
        
        Marks the brick as non-existent, removing it from play.
        """
        self.exists = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding coordinates of the brick.
        
        Returns:
            A tuple containing (left, right, top, bottom) coordinates
        """
        left = self.x
        right = self.x + self.width
        top = self.y
        bottom = self.y + self.height
        
        return (left, right, top, bottom)