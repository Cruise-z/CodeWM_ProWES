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
    dimensions, and a destroyed state.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, 
                 height: float = 20.0):
        """
        Initialize a new Brick instance.
        
        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (float): Width of the brick. Defaults to 75.0.
            height (float): Height of the brick. Defaults to 20.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should not be rendered or collide
        with the ball anymore.
        """
        self.destroyed = True