"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Projectile entity class representing a projectile fired by a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """

    def __init__(
        self, 
        position: Tuple[float, float] = (0.0, 0.0), 
        velocity: Tuple[float, float] = (0.0, 0.0),
        speed: float = 10.0
    ) -> None:
        """
        Initialize a projectile with a given position and velocity.
        
        Args:
            position: Tuple of (x, y) coordinates representing the projectile's position
            velocity: Tuple of (vx, vy) representing the projectile's velocity components
            speed: Speed of the projectile
        """
        self._position = position
        self._velocity = velocity
        self._speed = speed
        self._active = True

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position according to its velocity.
        """
        if not self._active:
            return
            
        x, y = self._position
        vx, vy = self._velocity
        new_x = x + vx
        new_y = y + vy
        self._position = (new_x, new_y)

    def interact(self, tank: Tank) -> None:
        """
        Handle interaction between the projectile and a tank.
        
        Args:
            tank: Tank instance that the projectile might interact with
        """
        if not self._active:
            return
            
        # Simple interaction logic - in a real implementation this would involve
        # more complex collision handling or game mechanics
        tank_pos = tank.get_position()
        proj_pos = self._position
        
        # Calculate distance between projectile and tank
        dx = proj_pos[0] - tank_pos[0]
        dy = proj_pos[1] - tank_pos[1]
        distance_squared = dx * dx + dy * dy
        
        # If close enough, mark projectile as inactive (hit)
        if distance_squared < 100:  # Threshold for hit detection
            self._active = False

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple of (x, y) coordinates representing the projectile's position
        """
        return self._position

    def get_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            Boolean indicating whether the projectile is active
        """
        return self._active

    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the projectile's position.
        
        Args:
            position: Tuple of (x, y) coordinates to set as the projectile's new position
        """
        self._position = position

    def set_active(self, active: bool) -> None:
        """
        Set the projectile's active status.
        
        Args:
            active: Boolean indicating whether the projectile should be active
        """
        self._active = active

    def set_velocity(self, velocity: Tuple[float, float]) -> None:
        """
        Set the projectile's velocity.
        
        Args:
            velocity: Tuple of (vx, vy) representing the new velocity components
        """
        self._velocity = velocity