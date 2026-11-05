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
    and provides methods to determine when interactions occur.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        # Default collision radius for entities
        self._collision_radius: float = 10.0
    
    def detect(self) -> Optional[Tuple[str, str]]:
        """
        Detect collisions between game entities.
        
        This method checks for collisions between the tank and projectile entities.
        In a more complex implementation, this might check for multiple collision types
        and return detailed collision information.
        
        Returns:
            Optional[Tuple[str, str]]: A tuple containing the types of colliding entities
                                      (e.g., ("tank", "projectile")) or None if no collision detected.
        """
        # Get positions of tank and projectile
        tank_position = self._get_tank_position()
        projectile_position = self._get_projectile_position()
        
        # Calculate distance between tank and projectile
        distance = self._calculate_distance(tank_position, projectile_position)
        
        # Check if collision occurred based on collision radius
        if distance <= self._collision_radius:
            return ("tank", "projectile")
        
        return None
    
    def _get_tank_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Note: In a real implementation, this would access the actual tank instance.
        For this simplified version, we'll return a default position.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the tank's position.
        """
        # This would normally be: return self._tank.get_position()
        # For now, returning a placeholder position
        return (0.0, 0.0)
    
    def _get_projectile_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Note: In a real implementation, this would access the actual projectile instance.
        For this simplified version, we'll return a default position.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the projectile's position.
        """
        # This would normally be: return self._projectile.get_position()
        # For now, returning a placeholder position
        return (5.0, 5.0)
    
    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate the Euclidean distance between two positions.
        
        Args:
            pos1 (Tuple[float, float]): First position as (x, y).
            pos2 (Tuple[float, float]): Second position as (x, y).
            
        Returns:
            float: The Euclidean distance between the two positions.
        """
        x1, y1 = pos1
        x2, y2 = pos2
        return ((x2 - x1) ** 2 + (y2 - y1) ** 2) ** 0.5