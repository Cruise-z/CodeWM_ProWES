"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner
            y (float): Y-coordinate of the brick's top-left corner
            width (float): Width of the brick, defaults to 75.0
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
        
        Once destroyed, the brick should no longer be rendered or participate
        in collision detection.
        """
        self.destroyed = True
        
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the brick's bounding rectangle for collision detection.
        
        Returns:
            Tuple[float, float, float, float]: (x, y, width, height) 
            representing the brick's bounding box
        """
        return (self.x, self.y, self.width, self.height)
        
    def is_destroyed(self) -> bool:
        """
        Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise
        """
        return self.destroyed