"""
Collision detection module for the tank battle game.

This module implements the logic for detecting collisions between game entities
such as tanks and projectiles.
"""

from typing import Optional, Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles the detection of collisions between different game entities
    and provides methods to determine when and where collisions occur.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        # Default collision radius for entities
        self._collision_radius: float = 10.0
    
    def detect(self) -> Optional[Tuple[str, Tuple[float, float]]]:
        """
        Detect collisions between game entities.
        
        This method checks for collisions between the tank and projectile
        and returns information about the collision if one occurs.
        
        Returns:
            Optional[Tuple[str, Tuple[float, float]]]: A tuple containing
            the type of collision detected and the collision coordinates,
            or None if no collision occurred.
        """
        # Get tank and projectile positions
        tank_position = self._get_tank_position()
        projectile_position = self._get_projectile_position()
        
        # Check if positions are valid
        if tank_position is None or projectile_position is None:
            return None
        
        # Calculate distance between tank and projectile
        tank_x, tank_y = tank_position
        proj_x, proj_y = projectile_position
        
        # Calculate squared distance to avoid sqrt computation
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        distance_squared = dx * dx + dy * dy
        
        # Compare with collision radius squared
        radius_squared = self._collision_radius * self._collision_radius
        
        # If distance is less than or equal to collision radius, collision detected
        if distance_squared <= radius_squared:
            # Return collision type and position
            return ("tank_projectile_collision", (tank_x, tank_y))
        
        # No collision detected
        return None
    
    def _get_tank_position(self) -> Optional[Tuple[float, float]]:
        """
        Get the current position of the tank.
        
        This is a helper method to retrieve the tank's position for collision checking.
        
        Returns:
            Optional[Tuple[float, float]]: The (x, y) coordinates of the tank's position,
            or None if tank is not available.
        """
        # In a full implementation, this would access the actual tank instance
        # For now, we'll create a temporary tank instance for testing purposes
        try:
            tank = Tank()
            return tank.get_position()
        except Exception:
            return None
    
    def _get_projectile_position(self) -> Optional[Tuple[float, float]]:
        """
        Get the current position of the projectile.
        
        This is a helper method to retrieve the projectile's position for collision checking.
        
        Returns:
            Optional[Tuple[float, float]]: The (x, y) coordinates of the projectile's position,
            or None if projectile is not available.
        """
        # In a full implementation, this would access the actual projectile instance
        # For now, we'll create a temporary projectile instance for testing purposes
        try:
            projectile = Projectile()
            return projectile.get_position()
        except Exception:
            return None