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
    
    def __init__(self, x: float, y: float, width: int = 60, height: int = 20) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 60)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        
        # Brick state - True if the brick is still present, False if destroyed
        self.exists = True
    
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's existence status to False,
        effectively removing it from the game.
        """
        self.exists = False
    
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )