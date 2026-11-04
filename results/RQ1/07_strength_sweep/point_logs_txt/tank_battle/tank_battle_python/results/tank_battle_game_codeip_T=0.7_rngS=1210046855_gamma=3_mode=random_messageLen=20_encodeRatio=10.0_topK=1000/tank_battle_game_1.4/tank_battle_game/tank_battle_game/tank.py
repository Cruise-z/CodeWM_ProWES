"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing behaviors
as specified in the game's domain model.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position (default: 0.0)
            y: Y coordinate of the tank's position (default: 0.0)
            direction: Direction the tank is facing in degrees (default: 0.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward (default: 1.0)
        """
        # In a real implementation, this would calculate new position
        # based on direction and distance
        pass
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            True if projectile was fired successfully, None otherwise.
        """
        # In a real implementation, this would create and launch a projectile
        return True