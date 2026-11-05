"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behavior.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the tank battle game.
    
    Attributes:
        _position (Tuple[float, float]): The current position of the tank (x, y).
        _health (int): The current health points of the tank.
        _max_health (int): The maximum health points of the tank.
    """
    
    def __init__(self, initial_position: Tuple[float, float] = (0.0, 0.0), 
                 max_health: int = 100) -> None:
        """Initialize a new tank.
        
        Args:
            initial_position (Tuple[float, float]): Initial position of the tank.
            max_health (int): Maximum health points for the tank.
        """
        self._position: Tuple[float, float] = initial_position
        self._health: int = max_health
        self._max_health: int = max_health
    
    def move(self, direction: Tuple[float, float]) -> None:
        """Move the tank in the specified direction.
        
        Args:
            direction (Tuple[float, float]): Direction vector (dx, dy) to move the tank.
        """
        self._position = (
            self._position[0] + direction[0],
            self._position[1] + direction[1]
        )
    
    def fire(self) -> Optional[Tuple[float, float]]:
        """Fire a projectile from the tank.
        
        Returns:
            Optional[Tuple[float, float]]: The position of the fired projectile,
            or None if the tank cannot fire (e.g., if it's destroyed).
        """
        if self._health <= 0:
            return None
        
        # Return the current position as the projectile start position
        return self._position
    
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            Tuple[float, float]: The current position (x, y) of the tank.
        """
        return self._position
    
    def get_health(self) -> int:
        """Get the current health of the tank.
        
        Returns:
            int: The current health points of the tank.
        """
        return self._health
    
    def take_damage(self, damage: int) -> None:
        """Apply damage to the tank.
        
        Args:
            damage (int): The amount of damage to apply.
        """
        self._health = max(0, self._health - damage)
    
    def is_destroyed(self) -> bool:
        """Check if the tank has been destroyed.
        
        Returns:
            bool: True if the tank's health is zero or less, False otherwise.
        """
        return self._health <= 0