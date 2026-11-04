"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing logic.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the tank with a starting position.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
        """
        self._position: Tuple[float, float] = position
        self._health: int = 100
        self._is_firing: bool = False
    
    def move(self, direction: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Move the tank by updating its position.
        
        Args:
            direction: The movement vector (delta_x, delta_y) to apply to the tank's position.
        """
        new_x = self._position[0] + direction[0]
        new_y = self._position[1] + direction[1]
        self._position = (new_x, new_y)
    
    def can_fire(self) -> bool:
        """
        Determine if the tank can fire a projectile.
        
        Returns:
            True if the tank can fire, False otherwise.
        """
        return self._health > 0
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            The (x, y) coordinates of the tank.
        """
        return self._position
    
    def get_health(self) -> int:
        """
        Get the current health of the tank.
        
        Returns:
            The health value of the tank.
        """
        return self._health
    
    def take_damage(self, damage: int) -> None:
        """
        Apply damage to the tank.
        
        Args:
            damage: The amount of damage to inflict.
        """
        self._health = max(0, self._health - damage)
    
    def fire(self, target_position: Tuple[float, float]) -> Optional[Tuple[float, float]]:
        """
        Fire a projectile from the tank towards a target position.
        
        Args:
            target_position: The (x, y) coordinates of the target.
            
        Returns:
            The starting position of the projectile, or None if the tank cannot fire.
        """
        if not self.can_fire():
            return None
            
        self._is_firing = True
        return self._position