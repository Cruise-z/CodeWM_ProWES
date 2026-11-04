"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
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
    
    def move(self, time_delta: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.
        
        Args:
            time_delta: Time step for movement calculation
        """
        # Update position based on velocity and time
        x, y = self._position
        vx, vy = self._velocity
        new_x = x + vx * time_delta
        new_y = y + vy * time_delta
        self._position = (new_x, new_y)
    
    def interact(self, other_object) -> bool:
        """
        Handle interaction with another game object.
        
        Args:
            other_object: Another game object to interact with
            
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # In a real implementation, this would handle interactions like
        # hitting a tank or wall, but for now we'll just return True
        print(f"Projectile interacted with {type(other_object).__name__}")
        return True
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: Current position as (x, y) tuple
        """
        return self._position
    
    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            Tuple[float, float]: Current velocity as (vx, vy) tuple
        """
        return self._velocity
    
    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the projectile.
        
        Args:
            position: New position as (x, y) tuple
        """
        self._position = position
    
    def set_velocity(self, velocity: Tuple[float, float]) -> None:
        """
        Set the velocity of the projectile.
        
        Args:
            velocity: New velocity as (vx, vy) tuple
        """
        self._velocity = velocity