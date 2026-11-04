"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction behavior within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: int, height: int, points: int = 10) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick
            y: Initial y-coordinate of the brick
            width: Width of the brick
            height: Height of the brick
            points: Points awarded when this brick is destroyed
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.points: int = points
        self.destroyed: bool = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or participate
        in collision detection.
        """
        self.destroyed = True

    def get_rect(self) -> Tuple[float, float, int, int]:
        """
        Get the rectangle representation of the brick.
        
        Returns:
            A tuple representing the brick's rectangle (x, y, width, height)
        """
        return (self.x, self.y, self.width, self.height)