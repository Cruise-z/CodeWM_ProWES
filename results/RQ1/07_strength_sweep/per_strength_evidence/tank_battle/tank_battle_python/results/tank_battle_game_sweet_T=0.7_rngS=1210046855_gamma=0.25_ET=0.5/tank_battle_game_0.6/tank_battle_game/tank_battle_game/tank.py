"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple


class Tank:
    """
    Tank domain entity representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position at the origin (0, 0) and 
        initializes its firing state to False.
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._is_firing: bool = False
    
    def move(self) -> None:
        """
        Move the tank within the game world.
        
        This method updates the tank's position based on its current movement logic.
        In a more complex implementation, this might involve input handling or AI logic.
        """
        # For now, we'll just simulate movement by incrementing the x-coordinate
        # In a real implementation, this would likely involve input handling
        x, y = self._position
        self._position = (x + 1.0, y)
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method sets the tank's firing state to True, indicating that
        a projectile should be launched from its current position.
        """
        self._is_firing = True