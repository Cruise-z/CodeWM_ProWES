"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing functionality.
"""

from typing import Tuple


class Tank:
    """Represents a tank in the battle game."""
    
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
        a placeholder that can be extended later.
        """
        # In a real implementation, this would update the tank's position
        # based on movement logic (e.g., keyboard input, AI decisions)
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method sets the firing state to True, indicating that
        a projectile should be launched from the tank's current position.
        """
        self._is_firing = True