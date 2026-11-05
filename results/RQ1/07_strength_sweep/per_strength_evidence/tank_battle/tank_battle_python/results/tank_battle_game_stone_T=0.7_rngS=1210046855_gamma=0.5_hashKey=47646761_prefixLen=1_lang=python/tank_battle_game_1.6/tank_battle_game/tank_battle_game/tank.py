"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing behavior,
which are core domain entities in the game.
"""

from typing import Tuple


class Tank:
    """
    Tank domain entity representing a player-controlled vehicle in the game.
    
    This class encapsulates the tank's position, direction, and behavior
    including movement and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and direction.
        
        Sets up the tank's initial state including position at (0, 0)
        and facing north (0 degrees).
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._direction: float = 0.0  # In degrees
    
    def move(self) -> None:
        """
        Move the tank forward in its current direction.
        
        This method updates the tank's position based on its current
        direction and a fixed movement speed.
        """
        # For simplicity, we'll just print a message indicating movement
        # In a real implementation, this would update position based on direction
        print("Tank moving forward")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method represents the action of launching a projectile
        from the tank's current position and direction.
        """
        # For simplicity, we'll just print a message indicating firing
        # In a real implementation, this would create a new projectile
        print("Tank firing projectile")