"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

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
            Tuple of (left, right, top, bottom) coordinates
        """
        left = self.x
        right = self.x + self.width
        top = self.y
        bottom = self.y + self.height
        
        return (left, right, top, bottom)