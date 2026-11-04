"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """
    
    def __init__(self, x: float, y: float, width: float = 60.0, height: float = 20.0) -> None:
        """
        Initialize a new brick.
        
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
        
        # Brick state - True if brick is still present, False if destroyed
        self.exists: bool = True
    
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.exists = False
    
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )