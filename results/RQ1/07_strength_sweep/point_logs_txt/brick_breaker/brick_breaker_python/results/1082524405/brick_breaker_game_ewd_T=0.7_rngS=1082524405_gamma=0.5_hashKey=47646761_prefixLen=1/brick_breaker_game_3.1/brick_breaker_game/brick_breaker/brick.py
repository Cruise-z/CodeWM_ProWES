"""
Brick module for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """
    
    def __init__(self, x: float, y: float, width: float = 60.0,
                 height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 60.0)
            height: Height of the brick (default: 20.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.exists: bool = True
    
    def destroy(self) -> None:
        """
        Destroy the brick.
        
        Marks the brick as non-existent so it can be removed from the game.
        """
        self.exists = False
    
    def get_bounds(self) -> tuple:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple of (left, right, top, bottom) coordinates
        """
        left = self.x
        right = self.x + self.width
        top = self.y
        bottom = self.y + self.height
        
        return (left, right, top, bottom)