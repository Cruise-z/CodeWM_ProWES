"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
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
        Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive for forward, negative for backward)
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # to move in the direction the tank is facing
        self.x += distance * 0.1  # Example movement calculation
        self.y += distance * 0.1  # Example movement calculation
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            True if firing was successful, None otherwise
        """
        # In a more complex implementation, this would create a projectile
        # and set its initial position and velocity based on tank's position and direction
        print("Tank fired a projectile!")
        return True