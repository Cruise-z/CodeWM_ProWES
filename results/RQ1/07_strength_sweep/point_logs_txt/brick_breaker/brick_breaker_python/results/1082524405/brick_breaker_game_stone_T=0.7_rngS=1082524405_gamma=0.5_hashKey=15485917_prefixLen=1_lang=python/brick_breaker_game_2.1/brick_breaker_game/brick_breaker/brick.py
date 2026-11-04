"""
Brick entity for the brick breaker game.

This module defines the Brick class which handles the brick's state
and destruction within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks are destroyed when hit by the ball. Each brick has a position,
    size, and a state indicating whether it's alive or destroyed.
    """

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0) -> None:
        """
        Initialize a new brick.
        
        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick (default: 50.0).
            height: The height of the brick (default: 20.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.alive = True

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        This method sets the brick's alive attribute to False,
        indicating that it should no longer be rendered or collided with.
        """
        self.alive = False