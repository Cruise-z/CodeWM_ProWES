"""
Brick module for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and rendering properties within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 20.0) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 80.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        
        # Brick state - whether it's destroyed or not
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
        Get the bounding rectangle of the brick.
        
        Returns:
            A tuple representing (left, top, width, height) of the brick's bounding box
        """
        return (self.x, self.y, self.width, self.height)

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the brick.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick's top-left corner
        """
        return (self.x, self.y)