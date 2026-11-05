"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._can_fire_flag: bool = True
        self._last_fired_time: int = 0
    
    def move(self) -> None:
        """
        Move the tank.
        
        This method would contain the logic for moving the tank,
        such as changing its position based on input or AI decisions.
        """
        # Example movement logic - in a real implementation this might involve
        # processing input, physics calculations, etc.
        self._x += 1.0
        self._y += 1.0
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        # Simple cooldown mechanism
        return self._can_fire_flag
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile if fired, None otherwise.
        """
        if not self.can_fire():
            return None
        
        # Reset fire flag and set cooldown
        self._can_fire_flag = False
        self._last_fired_time = 0  # In a real game, this would be based on time
        
        # Create and return a new projectile at the tank's position
        return Projectile(self._x, self._y)