"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement
and interaction with other game objects.
"""

from typing import Tuple, Optional


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a starting position.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
        """
        self._position: Tuple[float, float] = position
        self._velocity: Tuple[float, float] = (0.0, 0.0)
        self._is_active: bool = False
    
    def fire(self, start_position: Tuple[float, float]) -> None:
        """
        Fire the projectile from a given starting position.
        
        Args:
            start_position: The (x, y) coordinates where the projectile is fired from.
        """
        self._position = start_position
        self._velocity = (1.0, 0.0)  # Default velocity to the right
        self._is_active = True
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        """
        if not self._is_active:
            return
            
        new_x = self._position[0] + self._velocity[0]
        new_y = self._position[1] + self._velocity[1]
        self._position = (new_x, new_y)
    
    def interact(self, collision_result: Optional[bool]) -> None:
        """
        Handle interaction with other game objects (e.g., hit or miss).
        
        Args:
            collision_result: Indicates whether a collision occurred.
        """
        if collision_result:
            # Projectile hits something - deactivate it
            self._is_active = False
        elif self._is_active:
            # Move the projectile further
            self.move()
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile.
        """
        return self._position
    
    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._is_active
    
    def reset(self) -> None:
        """
        Reset the projectile to its inactive state at origin.
        """
        self._position = (0.0, 0.0)
        self._velocity = (0.0, 0.0)
        self._is_active = False