"""Ball entity for the brick breaker game."""

from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""
    
    def __init__(self, x: float, y: float, radius: int = 10):
        """Initialize the ball with position and size.
        
        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 5.0  # Horizontal velocity
        self.dy = -5.0  # Vertical velocity
        
    def move(self) -> None:
        """Move the ball by its velocity."""
        self.x += self.dx
        self.y += self.dy
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy
            
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the ball.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.radius
        top = self.y - self.radius
        right = self.x + self.radius
        bottom = self.y + self.radius
        return (left, top, right, bottom)