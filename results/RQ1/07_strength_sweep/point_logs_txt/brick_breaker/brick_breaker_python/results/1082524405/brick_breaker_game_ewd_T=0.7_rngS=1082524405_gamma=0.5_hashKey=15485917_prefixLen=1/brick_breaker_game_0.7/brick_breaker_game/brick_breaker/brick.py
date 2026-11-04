"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game world.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 30.0, points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 80.0)
            height: Height of the brick (default: 30.0)
            points: Points awarded when the brick is destroyed (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or considered
        in collision detection.
        """
        self.destroyed = True

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the brick.
        
        Returns:
            A tuple representing the brick's rectangle (x, y, width, height)
        """
        return (self.x, self.y, self.width, self.height)