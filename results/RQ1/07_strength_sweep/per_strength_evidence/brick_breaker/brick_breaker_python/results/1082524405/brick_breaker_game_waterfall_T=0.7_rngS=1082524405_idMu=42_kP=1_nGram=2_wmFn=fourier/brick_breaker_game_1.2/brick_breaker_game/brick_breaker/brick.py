"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 60.0, height: float = 20.0):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): Initial x-coordinate of the brick's top-left corner
            y (float): Initial y-coordinate of the brick's top-left corner
            width (float): Width of the brick, defaults to 60.0
            height (float): Height of the brick, defaults to 20.0
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False
        
    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or considered
        in collision detection.
        """
        self.destroyed = True
        
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise
        """
        return self.destroyed
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates of the brick's top-left corner
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height)
        """
        return (self.x, self.y, self.width, self.height)