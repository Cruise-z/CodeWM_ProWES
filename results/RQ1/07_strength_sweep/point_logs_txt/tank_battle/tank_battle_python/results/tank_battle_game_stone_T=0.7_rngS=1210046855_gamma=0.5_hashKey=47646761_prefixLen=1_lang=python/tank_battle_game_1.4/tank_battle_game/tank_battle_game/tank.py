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
        # In a real implementation, this would move the tank based on
        # its direction and speed. For now, we'll just print a message
        # to indicate the action occurred.
        print("Tank moved forward")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method represents the tank's ability to launch a projectile
        in its current direction.
        """
        # In a real implementation, this would create a new projectile
        # at the tank's position and direction. For now, we'll just
        # print a message to indicate the action occurred.
        print("Tank fired projectile")