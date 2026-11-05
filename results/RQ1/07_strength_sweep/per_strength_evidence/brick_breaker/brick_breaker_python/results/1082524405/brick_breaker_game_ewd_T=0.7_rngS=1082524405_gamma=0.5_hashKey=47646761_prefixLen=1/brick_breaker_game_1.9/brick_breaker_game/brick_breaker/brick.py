"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """
    
    def __init__(self, x: float, y: float, width: int = 50, height: int = 20) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 50)
            height: Height of the brick (default: 20)
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.exists: bool = True
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's existence flag to False, indicating
        that it should no longer be rendered or considered in collision detection.
        """
        self.exists = False
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        
        return (left, top, right, bottom)