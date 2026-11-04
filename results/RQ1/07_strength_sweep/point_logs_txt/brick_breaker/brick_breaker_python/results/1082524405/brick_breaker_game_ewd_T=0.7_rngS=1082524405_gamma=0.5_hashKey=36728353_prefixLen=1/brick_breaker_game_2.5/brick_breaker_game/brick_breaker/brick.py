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

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.
        
        Returns:
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the brick's top-left corner.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the brick.
        
        Args:
            x (float): The new x-coordinate.
            y (float): The new y-coordinate.
        """
        self.x = x
        self.y = y

    def get_dimensions(self) -> Tuple[float, float]:
        """Get the dimensions of the brick.
        
        Returns:
            Tuple[float, float]: The (width, height) of the brick.
        """
        return (self.width, self.height)

    def set_dimensions(self, width: float, height: float) -> None:
        """Set the dimensions of the brick.
        
        Args:
            width (float): The new width of the brick.
            height (float): The new height of the brick.
        """
        self.width = width
        self.height = height

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.
        
        Returns:
            Tuple[float, float, float, float]: The (left, top, right, bottom) coordinates
                                               of the brick's bounding box.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)