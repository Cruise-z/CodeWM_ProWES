"""
Tank entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._is_firing: bool = False
        
    def move(self) -> None:
        """Move the tank based on current state.
        
        This method would typically update the tank's position based on input controls.
        For this implementation, we'll simulate simple movement.
        """
        # In a real implementation, this would handle input and update position
        # For now, we just print a message to indicate movement
        print("Tank moving...")
        
    def fire(self) -> Optional[Projectile]:
        """Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile instance if fired, None otherwise.
        """
        if self._is_firing:
            # Create and return a new projectile at the tank's position
            projectile = Projectile(self._x, self._y)
            print("Tank fired a projectile!")
            return projectile
            
        return None
        
    def should_fire(self) -> bool:
        """Check if the tank should fire a projectile.
        
        Returns:
            bool: True if the tank should fire, False otherwise.
        """
        # In a real implementation, this would check input state
        # For now, we'll simulate firing based on some condition
        return self._is_firing
        
    def set_firing_state(self, firing: bool) -> None:
        """Set the firing state of the tank.
        
        Args:
            firing (bool): True if tank should fire, False otherwise.
        """
        self._is_firing = firing
        
    def get_position(self) -> tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the tank.
        """
        return (self._x, self._y)
        
    def set_position(self, x: float, y: float) -> None:
        """Set the position of the tank.
        
        Args:
            x (float): The new x coordinate.
            y (float): The new y coordinate.
        """
        self._x = x
        self._y = y