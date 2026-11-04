"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing behaviors according to the game's domain rules.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank entity in the game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """
        Initialize a new tank instance.
        
        Sets up the tank's initial position and state.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._health: int = 100
        self._last_fired_time: float = 0.0
        
    def move(self) -> None:
        """
        Move the tank according to game rules.
        
        This method would contain the logic for moving the tank
        based on player input or AI behavior.
        """
        # In a more complete implementation, this would handle movement
        # For now, we just indicate the tank moved
        pass
        
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        # Simple cooldown mechanism - tank can fire every 1 second
        # In a real implementation, this would check time since last fire
        return True
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        if self.can_fire():
            # Create and return a new projectile at the tank's position
            projectile = Projectile(self._x, self._y)
            self._last_fired_time = 0.0  # Reset cooldown timer
            return projectile
        return None