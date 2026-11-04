"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing behavior,
representing a key domain entity in the game.
"""

from typing import Tuple


class Tank:
    """
    Tank domain entity representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement
    and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position at the origin (0, 0) and
        initializes its firing state.
        """
        self._position: Tuple[int, int] = (0, 0)
        self._is_firing: bool = False
    
    def move(self) -> None:
        """
        Move the tank within the game environment.
        
        This method updates the tank's position based on its movement logic.
        For this implementation, we'll simulate movement by updating position.
        """
        # In a real implementation, this would contain actual movement logic
        # such as changing position based on input or physics
        self._position = (self._position[0] + 1, self._position[1] + 1)
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method sets the firing state to True, indicating that a
        projectile should be launched from the tank's current position.
        """
        self._is_firing = True