"""Brick entity for the Brick Breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game.
    
    Attributes:
        x (float): The x-coordinate of the brick's top-left corner.
        y (float): The y-coordinate of the brick's top-left corner.
        width (float): The width of the brick.
        height (float): The height of the brick.
        is_destroyed (bool): Whether the brick has been destroyed.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize a new Brick instance.
        
        Args:
            x (float): The initial x-coordinate of the brick's top-left corner.
            y (float): The initial y-coordinate of the brick's top-left corner.
            width (float): The width of the brick.
            height (float): The height of the brick.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the brick.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height)
                                               representing the brick's bounds.
        """
        return (self.x, self.y, self.width, self.height)