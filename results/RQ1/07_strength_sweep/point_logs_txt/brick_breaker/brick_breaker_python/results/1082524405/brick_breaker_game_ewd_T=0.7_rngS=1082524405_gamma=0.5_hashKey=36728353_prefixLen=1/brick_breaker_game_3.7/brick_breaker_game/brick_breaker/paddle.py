"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""
    
    def __init__(self, x: float, y: float, width: int = 100, height: int = 15):
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0  # Movement speed
        
    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += direction * self.speed
        
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)
        
    def set_x(self, x: float) -> None:
        """Set the x coordinate of the paddle.
        
        Args:
            x: New x coordinate
        """
        self.x = x
        
    def get_width(self) -> int:
        """Get the width of the paddle.
        
        Returns:
            Width of the paddle
        """
        return self.width
        
    def get_height(self) -> int:
        """Get the height of the paddle.
        
        Returns:
            Height of the paddle
        """
        return self.height