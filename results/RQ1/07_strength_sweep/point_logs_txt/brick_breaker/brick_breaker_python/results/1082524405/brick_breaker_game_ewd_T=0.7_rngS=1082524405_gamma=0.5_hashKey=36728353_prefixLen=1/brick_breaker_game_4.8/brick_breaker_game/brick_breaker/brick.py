"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the brick's top-left corner.
        y (float): The y-coordinate of the brick's top-left corner.
        width (int): The width of the brick.
        height (int): The height of the brick.
        is_alive (bool): Whether the brick is still present in the game.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20):
        """Initialize a new brick.
        
        Args:
            x (float): The initial x-coordinate of the brick's top-left corner.
            y (float): The initial y-coordinate of the brick's top-left corner.
            width (int): The width of the brick. Defaults to 75.
            height (int): The height of the brick. Defaults to 20.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_alive = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_alive = False