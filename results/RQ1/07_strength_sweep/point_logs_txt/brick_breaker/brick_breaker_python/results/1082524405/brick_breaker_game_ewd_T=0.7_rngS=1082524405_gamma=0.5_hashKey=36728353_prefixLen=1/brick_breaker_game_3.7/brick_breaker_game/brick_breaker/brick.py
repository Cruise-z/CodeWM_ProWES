"""Brick entity for the brick breaker game."""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""
    
    def __init__(self, x: float, y: float, width: int = 75, height: int = 20):
        """Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x coordinate of the brick center
            y: Initial y coordinate of the brick center
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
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
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed
        
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the brick.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)
        
    def get_width(self) -> int:
        """Get the width of the brick.
        
        Returns:
            Width of the brick
        """
        return self.width
        
    def get_height(self) -> int:
        """Get the height of the brick.
        
        Returns:
            Height of the brick
        """
        return self.height