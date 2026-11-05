"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which represents the bricks that the player
must break using the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    The brick has a position and dimensions. It can be destroyed by the ball
    and contributes to the player's score when broken.
    """

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0) -> None:
        """
        Initialize a new Brick instance.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 50.0)
            height: Height of the brick (default: 20.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the exists attribute to False, indicating that
        the brick is no longer active in the game.
        """
        self.exists = False