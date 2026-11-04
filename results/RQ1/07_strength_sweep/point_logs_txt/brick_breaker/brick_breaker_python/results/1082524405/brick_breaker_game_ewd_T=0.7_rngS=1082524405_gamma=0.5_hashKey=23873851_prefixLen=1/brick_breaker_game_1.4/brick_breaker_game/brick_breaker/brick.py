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

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10) -> None:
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
        self.width: float = width
        self.height: float = height
        self.points: int = points
        self.destroyed: bool = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick cannot be hit again and will not contribute
        to the score.
        """
        self.destroyed = True

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the brick.
        
        Returns:
            A tuple representing (x, y, width, height) of the brick
        """
        return (self.x, self.y, self.width, self.height)