"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents individual bricks
in the game that can be destroyed by the ball.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the brick breaker game.
    
    Bricks are positioned at the top of the screen and can be destroyed
    when hit by the ball. Each brick has a position and size.
    """

    def __init__(self, x: float, y: float, width: float, height: float, color: Tuple[int, int, int] = (255, 0, 0)):
        """
        Initialize a new Brick instance.
        
        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
            color: The RGB color tuple of the brick (default: red).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick should no longer be rendered or considered
        in collision detection.
        """
        self.destroyed = True