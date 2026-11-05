"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction logic.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            points: Points awarded when this brick is destroyed
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.destroyed = False

    def destroy(self) -> bool:
        """
        Mark the brick as destroyed.
        
        Returns:
            bool: True if the brick was successfully destroyed, False if already destroyed
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple of (x, y, width, height) representing the brick's bounds
        """
        return (self.x, self.y, self.width, self.height)