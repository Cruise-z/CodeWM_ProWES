"""Paddle entity for the brick breaker game."""

from typing import Optional


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0

    def move(self, direction: float) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    def set_position(self, x: float) -> None:
        """Set the paddle's x-coordinate directly.
        
        Args:
            x: New x-coordinate for the paddle.
        """
        self.x = x

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the paddle.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        return (left, top, right, bottom)

    def is_colliding_with(self, other) -> bool:
        """Check if this paddle is colliding with another object.
        
        Args:
            other: Another object with a get_bounds method.
            
        Returns:
            True if there is a collision, False otherwise.
        """
        # This method would typically be used in collision detection
        # For now, we'll just return False as this is a stub implementation
        # In a full implementation, this would check actual collision
        return False


# Helper type alias for clarity
Tuple = tuple