"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behavior.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile in the tank battle game.
    
    Attributes:
        _position (Tuple[float, float]): The current position of the projectile (x, y).
        _velocity (Tuple[float, float]): The velocity vector (dx, dy) of the projectile.
        _active (bool): Whether the projectile is currently active (in flight).
    """
    
    def __init__(self, initial_position: Tuple[float, float] = (0.0, 0.0),
                 initial_velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize a new projectile.
        
        Args:
            initial_position (Tuple[float, float]): Initial position of the projectile.
            initial_velocity (Tuple[float, float]): Initial velocity vector of the projectile.
        """
        self._position: Tuple[float, float] = initial_position
        self._velocity: Tuple[float, float] = initial_velocity
        self._active: bool = False
    
    def move(self) -> None:
        """Update the projectile's position based on its velocity."""
        if self._active:
            self._position = (
                self._position[0] + self._velocity[0],
                self._position[1] + self._velocity[1]
            )
    
    def interact(self, tank: Tank) -> bool:
        """Interact with a tank (e.g., damage it when hit).
        
        Args:
            tank (Tank): The tank to interact with.
            
        Returns:
            bool: True if the interaction was successful (tank was damaged), False otherwise.
        """
        if not self._active:
            return False
            
        # Simple distance-based hit detection
        tank_pos = tank.get_position()
        distance_squared = (
            (self._position[0] - tank_pos[0]) ** 2 +
            (self._position[1] - tank_pos[1]) ** 2
        )
        
        # Assume a hit radius of 10 units
        hit_radius_squared = 100.0
        
        if distance_squared <= hit_radius_squared:
            tank.take_damage(25)  # Deal 25 damage to the tank
            self._active = False  # Projectile is destroyed on impact
            return True
            
        return False
    
    def set_active(self, active: bool) -> None:
        """Set the active state of the projectile.
        
        Args:
            active (bool): Whether the projectile should be active.
        """
        self._active = active
    
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The current position (x, y) of the projectile.
        """
        return self._position
    
    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the projectile.
        
        Returns:
            Tuple[float, float]: The current velocity vector (dx, dy) of the projectile.
        """
        return self._velocity
    
    def is_active(self) -> bool:
        """Check if the projectile is currently active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active