"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the brick's top-left corner.
        y (float): The y-coordinate of the brick's top-left corner.
        width (float): The width of the brick.
        height (float): The height of the brick.
        exists (bool): Whether the brick currently exists (is visible and active).
    """

    def __init__(self, x: float, y: float, width: float = 50.0, height: float = 20.0):
        """Initialize a new brick.
        
        Args:
            x (float): The initial x-coordinate of the brick.
            y (float): The initial y-coordinate of the brick.
            width (float): The width of the brick. Defaults to 50.0.
            height (float): The height of the brick. Defaults to 20.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

    def destroy(self) -> None:
        """Mark the brick as destroyed.
        
        After calling this method, the brick will no longer be visible or active.
        """
        self.exists = False

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates of the top-left corner.
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height).
        """
        return (self.x, self.y, self.width, self.height)