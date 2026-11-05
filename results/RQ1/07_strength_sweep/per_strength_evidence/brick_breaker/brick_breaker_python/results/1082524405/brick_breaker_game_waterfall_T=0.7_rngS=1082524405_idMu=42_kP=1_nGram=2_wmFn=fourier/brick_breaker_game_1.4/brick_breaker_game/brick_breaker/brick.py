"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score
    when broken.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, 
                 height: float = 20.0, points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick.
            y (float): Initial y-coordinate of the brick.
            width (float): Width of the brick (default: 80.0).
            height (float): Height of the brick (default: 20.0).
            points (int): Points awarded when brick is destroyed (default: 10).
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
            bool: True if the brick was successfully destroyed, False if already destroyed.
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height).
        """
        return (self.x, self.y, self.width, self.height)

    def get_points(self) -> int:
        """
        Get the points awarded for destroying this brick.
        
        Returns:
            int: Points awarded for destroying this brick.
        """
        return self.points