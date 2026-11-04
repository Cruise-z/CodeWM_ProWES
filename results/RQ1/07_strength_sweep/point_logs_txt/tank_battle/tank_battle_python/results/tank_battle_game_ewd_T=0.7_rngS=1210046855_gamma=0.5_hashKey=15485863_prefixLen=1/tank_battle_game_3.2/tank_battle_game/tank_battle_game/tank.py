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
        Initialize a new tank instance.
        
        Sets up the tank's initial position and state.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._health: int = 100
        self._can_fire_flag: bool = True
        
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method would contain logic for tank movement,
        such as changing position based on input or AI behavior.
        """
        # Example movement logic - in a real implementation this would be more complex
        self._x += 1.0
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
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        if self.can_fire():
            # Reset fire flag to prevent continuous firing
            self._can_fire_flag = False
            # Create and return a new projectile at the tank's position
            return Projectile(self._x, self._y)
        return None