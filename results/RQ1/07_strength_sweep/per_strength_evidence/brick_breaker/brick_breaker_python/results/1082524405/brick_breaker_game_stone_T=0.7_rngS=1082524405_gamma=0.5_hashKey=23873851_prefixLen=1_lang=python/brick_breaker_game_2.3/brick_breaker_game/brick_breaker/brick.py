"""Brick entity for the Brick Breaker game."""

from typing import Optional


class Brick:
    """Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball.
    """

    def __init__(self, x: float, y: float, health: int = 1, color: Optional[tuple] = None):
        """Initialize the brick with position, health, and visual properties.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            health: Number of hits required to destroy the brick (default: 1)
            color: RGB color tuple for the brick (default: None)
        """
        self.x = x
        self.y = y
        self.health = health
        self.color = color
        self.width = 75.0
        self.height = 20.0

    def destroy(self) -> bool:
        """Reduce brick health and determine if it should be removed.
        
        Returns:
            bool: True if the brick was destroyed, False otherwise
        """
        self.health -= 1
        return self.health <= 0