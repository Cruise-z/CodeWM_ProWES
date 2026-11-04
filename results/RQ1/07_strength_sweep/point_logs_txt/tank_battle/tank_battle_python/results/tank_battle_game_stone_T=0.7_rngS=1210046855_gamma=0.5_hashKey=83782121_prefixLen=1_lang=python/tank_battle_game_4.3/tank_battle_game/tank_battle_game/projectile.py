"""
Projectile domain entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple, Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial position of the projectile as (x, y) tuple.
            velocity: The initial velocity of the projectile as (vx, vy) tuple.
        """
        self._position = position
        self._velocity = velocity
        self._speed = 10.0  # Units per second
        self._active = True  # Whether the projectile is currently active
        
    def move(self, dt: float = 1.0) -> None:
        """Move the projectile based on its velocity and time delta.
        
        Args:
            dt: Time delta in seconds.
        """
        if not self._active:
            return
            
        # Update position based on velocity and time
        new_x = self._position[0] + self._velocity[0] * dt
        new_y = self._position[1] + self._velocity[1] * dt
        self._position = (new_x, new_y)
        
    def interact(self, collision_detector: Collision) -> None:
        """Interact with the environment, such as detecting collisions.
        
        Args:
            collision_detector: The collision detector to use for checking collisions.
        """
        if not self._active:
            return
            
        # In a real implementation, this would check for collisions
        # For simplicity, we're just showing the method signature
        # This could involve calling collision_detector.detect(self)
        pass
        
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            The position as (x, y) tuple.
        """
        return self._position
        
    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the projectile.
        
        Returns:
            The velocity as (vx, vy) tuple.
        """
        return self._velocity
        
    def set_active(self, active: bool) -> None:
        """Set whether the projectile is active.
        
        Args:
            active: True if the projectile should be active, False otherwise.
        """
        self._active = active
        
    def is_active(self) -> bool:
        """Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active