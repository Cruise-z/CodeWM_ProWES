"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state
and destruction mechanics.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball, and they have a
    position and size on the screen.
    """

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10):
        """
        Initialize a new Brick instance.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick
            height: Height of the brick
            points: Points awarded when this brick is destroyed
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
        
        Once destroyed, the brick should no longer be rendered or collide
        with the ball.
        """
        self.destroyed = True