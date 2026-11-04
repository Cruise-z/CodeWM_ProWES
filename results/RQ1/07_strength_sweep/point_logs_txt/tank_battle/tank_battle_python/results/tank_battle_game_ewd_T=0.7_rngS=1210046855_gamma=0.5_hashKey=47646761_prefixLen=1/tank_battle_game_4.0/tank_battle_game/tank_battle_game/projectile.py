"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interactions within the battle game.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Projectile domain entity class.
    
    This class represents a projectile in the battle game, handling its movement
    and interactions with other game entities.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with optional initial position and velocity.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            velocity: Initial (vx, vy) velocity components of the projectile
        """
        self._position = position
        self._velocity = velocity
        self._active = True
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity
        and handles any movement-related logic.
        """
        # Update position based on velocity
        new_x = self._position[0] + self._velocity[0]
        new_y = self._position[1] + self._velocity[1]
        self._position = (new_x, new_y)
        
        # Simple boundary check - deactivate if out of bounds
        # Assuming screen bounds are (0, 0) to (1000, 1000)
        if (new_x < 0 or new_x > 1000 or new_y < 0 or new_y > 1000):
            self._active = False
        
        # Print message indicating the action
        print(f"Projectile moving to position {self._position}")
    
    def interact(self) -> Optional[Tuple[float, float]]:
        """
        Handle projectile interactions with other game entities.
        
        This method manages what happens when the projectile interacts
        with tanks, walls, or other objects.
        
        Returns:
            The position where interaction occurred, or None if no interaction
            was detected.
        """
        # For simplicity, we'll just print a message indicating the action
        # In a full implementation, this would check for collisions with tanks
        # or other obstacles and potentially cause damage or destruction
        
        # Simulate some interaction with environment
        print("Projectile interacting with environment")
        
        # Return current position as interaction point
        return self._position
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Current (x, y) coordinates of the projectile
        """
        return self._position
    
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active
    
    def set_active(self, active: bool) -> None:
        """
        Set the activity status of the projectile.
        
        Args:
            active: New activity status
        """
        self._active = active