"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize a projectile with position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple
            velocity: Initial velocity of the projectile as (vx, vy) tuple
        """
        self._position = position
        self._velocity = velocity
        self._active = True
    
    def move(self, time_step: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.
        
        Args:
            time_step: Time step for the movement calculation
        """
        if not self._active:
            return
            
        x, y = self._position
        vx, vy = self._velocity
        
        # Update position based on velocity and time step
        self._position = (x + vx * time_step, y + vy * time_step)
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game world.
        
        This could include collision with objects, terrain effects, etc.
        """
        if not self._active:
            return
            
        # In a real implementation, this might check for collisions
        # or apply physics effects like gravity
        print("Projectile interacting with environment")
    
    def hit_target(self) -> None:
        """
        Mark the projectile as hitting a target and deactivate it.
        """
        self._active = False
        print("Projectile hit target and deactivated")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: Current (x, y) position
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            Tuple[float, float]: Current (vx, vy) velocity
        """
        return self._velocity
    
    @velocity.setter
    def velocity(self, value: Tuple[float, float]) -> None:
        """
        Set the velocity of the projectile.
        
        Args:
            value: New velocity as (vx, vy) tuple
        """
        self._velocity = value
    
    @property
    def active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if projectile is active, False otherwise
        """
        return self._active