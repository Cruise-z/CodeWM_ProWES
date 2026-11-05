"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial position of the tank as (x, y) tuple.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
        self._speed = 5.0  # Units per second
        self._fire_cooldown = 0.0  # Cooldown time in seconds
        
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward or backward.
        
        Args:
            distance: Distance to move. Positive moves forward, negative moves backward.
        """
        # In a real implementation, this would update the position based on direction
        # For simplicity, we're just showing the method signature
        pass
        
    def fire(self) -> Optional[Tuple[float, float]]:
        """Fire a projectile from the tank.
        
        Returns:
            The position from which the projectile was fired, or None if on cooldown.
        """
        # In a real implementation, this would create and return a projectile
        # For simplicity, we're just showing the method signature
        return self._position