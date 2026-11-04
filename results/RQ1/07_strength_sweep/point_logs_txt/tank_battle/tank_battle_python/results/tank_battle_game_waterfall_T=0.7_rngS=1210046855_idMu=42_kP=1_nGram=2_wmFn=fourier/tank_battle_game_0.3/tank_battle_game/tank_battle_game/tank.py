"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing behaviors within the game.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self.x += distance * 0.1
        self.y += distance * 0.1
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            True if projectile was fired successfully, None otherwise
        """
        # In a more complex implementation, this might create a projectile object
        # and return it or handle projectile creation
        return True