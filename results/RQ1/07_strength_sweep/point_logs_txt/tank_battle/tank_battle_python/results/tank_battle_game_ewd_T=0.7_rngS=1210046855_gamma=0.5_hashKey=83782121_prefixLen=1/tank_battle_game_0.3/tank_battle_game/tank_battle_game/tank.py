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
        
        Sets up the tank's initial position at the origin (0, 0)
        and initializes its state.
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._is_firing: bool = False
    
    def move(self) -> None:
        """
        Move the tank within the game arena.
        
        Updates the tank's position based on its movement logic.
        This is a placeholder implementation that doesn't change
        the position but could be extended with actual movement
        mechanics in a full implementation.
        """
        # In a more complex implementation, this would update
        # the tank's position based on input or AI behavior
        pass
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        Sets the firing state to True, indicating that a projectile
        should be launched from the tank's current position.
        """
        self._is_firing = True