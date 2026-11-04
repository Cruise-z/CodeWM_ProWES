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

    def __init__(self, x: float = 0.0, y: float = 0.0, width: float = 75.0, height: float = 20.0) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: X coordinate of the brick's top-left corner
            y: Y coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True
        self.color = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be active in the game.
        """
        self.alive = False