"""
Tank domain entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets initial position at origin (0, 0) and default firing state.
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._is_firing: bool = False
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method would typically update the tank's position based on
        user input or AI behavior. For this implementation, it remains
        a placeholder that can be extended in future versions.
        """
        # In a more complete implementation, this would update self._position
        # based on movement logic
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        Sets the firing state to True, indicating that a projectile
        should be created or activated.
        """
        self._is_firing = True