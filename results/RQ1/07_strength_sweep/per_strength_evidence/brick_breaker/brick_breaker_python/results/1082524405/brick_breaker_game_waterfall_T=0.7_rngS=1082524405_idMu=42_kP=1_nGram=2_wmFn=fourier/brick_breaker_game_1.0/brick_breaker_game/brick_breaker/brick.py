"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0, points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
            points: Points awarded when the brick is destroyed (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.destroyed = False

    def destroy(self) -> int:
        """
        Mark the brick as destroyed and return the points it awards.
        
        Returns:
            The number of points the destroyed brick awards
        """
        if not self.destroyed:
            self.destroyed = True
            return self.points
        return 0

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the brick's rectangle representation for collision detection.
        
        Returns:
            A tuple representing (x, y, width, height) of the brick
        """
        return (self.x, self.y, self.width, self.height)