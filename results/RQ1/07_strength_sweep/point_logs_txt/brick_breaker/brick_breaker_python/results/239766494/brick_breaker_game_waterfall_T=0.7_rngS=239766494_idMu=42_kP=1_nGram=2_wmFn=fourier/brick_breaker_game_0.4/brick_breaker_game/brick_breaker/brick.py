"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the brick's center.
        y (float): The y-coordinate of the brick's center.
        width (float): The width of the brick.
        height (float): The height of the brick.
        is_alive (bool): Whether the brick is still present in the game.
    """

    def __init__(self, x: float, y: float, width: float = 60.0, height: float = 20.0):
        """Initialize a new brick.
        
        Args:
            x (float): The initial x-coordinate of the brick's center.
            y (float): The initial y-coordinate of the brick's center.
            width (float): The width of the brick. Defaults to 60.0.
            height (float): The height of the brick. Defaults to 20.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_alive = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_alive = False

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the brick's center.
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.
        
        Returns:
            Tuple[float, float, float, float]: The (left, top, right, bottom) coordinates.
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)