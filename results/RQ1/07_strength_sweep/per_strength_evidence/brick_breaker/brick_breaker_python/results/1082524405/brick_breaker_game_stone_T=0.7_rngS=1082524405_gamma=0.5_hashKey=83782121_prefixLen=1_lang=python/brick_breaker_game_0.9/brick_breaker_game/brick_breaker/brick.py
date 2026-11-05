"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed by the ball. Each brick has a position,
    dimensions, and a hit status to track whether it has been hit.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, 
                 height: float = 20.0, hits_to_destroy: int = 1):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (float): Width of the brick. Defaults to 75.0.
            height (float): Height of the brick. Defaults to 20.0.
            hits_to_destroy (int): Number of hits required to destroy the brick. 
                                 Defaults to 1.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.hits_to_destroy = hits_to_destroy
        self.hits_taken = 0

    def destroy(self) -> bool:
        """
        Attempt to destroy the brick by decrementing hit count.
        
        Returns:
            bool: True if the brick was destroyed, False otherwise.
        """
        self.hits_taken += 1
        return self.hits_taken >= self.hits_to_destroy