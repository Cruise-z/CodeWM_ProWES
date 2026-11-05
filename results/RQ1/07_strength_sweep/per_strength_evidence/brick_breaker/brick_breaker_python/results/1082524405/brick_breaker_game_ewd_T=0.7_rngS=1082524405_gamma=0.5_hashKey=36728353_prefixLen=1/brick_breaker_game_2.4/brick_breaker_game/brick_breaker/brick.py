"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the brick's top-left corner.
        y (float): The y-coordinate of the brick's top-left corner.
        width (float): The width of the brick.
        height (float): The height of the brick.
        destroyed (bool): Whether the brick has been destroyed.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, height: float = 20.0):
        """Initialize a new brick.
        
        Args:
            x (float): The initial x-coordinate of the brick's top-left corner.
            y (float): The initial y-coordinate of the brick's top-left corner.
            width (float): The width of the brick. Defaults to 75.0.
            height (float): The height of the brick. Defaults to 20.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True