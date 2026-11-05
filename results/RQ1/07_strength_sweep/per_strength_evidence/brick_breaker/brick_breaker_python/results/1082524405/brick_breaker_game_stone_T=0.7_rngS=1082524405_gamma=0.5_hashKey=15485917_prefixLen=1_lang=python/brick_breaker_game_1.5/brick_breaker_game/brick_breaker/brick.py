"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0):
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_active = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's active status to False, indicating
        that it should no longer be rendered or considered in collision detection.
        """
        self.is_active = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple of (x_min, y_min, x_max, y_max) representing the brick's bounds
        """
        x_min = self.x
        y_min = self.y
        x_max = self.x + self.width
        y_max = self.y + self.height
        
        return (x_min, y_min, x_max, y_max)