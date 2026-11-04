"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing behaviors within the game.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position and firing state.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._can_fire_flag: bool = True
        
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on its movement logic.
        For this implementation, we'll simulate basic movement.
        """
        # Simulate moving the tank forward
        self._y += 1.0
        
    def can_fire(self) -> bool:
        """
        Check if the tank is allowed to fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._can_fire_flag
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile if fired, None otherwise.
        """
        if self.can_fire():
            # Create a new projectile at the tank's position
            projectile = Projectile(self._x, self._y)
            
            # Disable firing until cooldown period
            self._can_fire_flag = False
            
            return projectile
            
        return None