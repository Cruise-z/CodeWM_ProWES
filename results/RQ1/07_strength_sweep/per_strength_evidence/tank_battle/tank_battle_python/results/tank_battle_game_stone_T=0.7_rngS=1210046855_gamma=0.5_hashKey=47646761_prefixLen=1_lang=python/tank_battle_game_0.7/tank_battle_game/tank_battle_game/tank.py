"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple


class Tank:
    """
    Tank entity class representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and
    projectile firing capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a given position.
        
        Args:
            position: Initial position of the tank as (x, y) tuple.
                      Defaults to (0.0, 0.0).
        """
        self._position = position
        self._health = 100

    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on its movement logic.
        """
        # In a real implementation, this would contain actual movement logic
        # For now, we'll just print a message to indicate the action
        print("Tank is moving")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing of a projectile from the tank's position.
        """
        # In a real implementation, this would create a new projectile
        # For now, we'll just print a message to indicate the action
        print("Tank is firing")
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The tank's current position as (x, y) tuple.
        """
        return self._position
        
    def get_health(self) -> int:
        """
        Get the current health of the tank.
        
        Returns:
            The tank's current health points.
        """
        return self._health