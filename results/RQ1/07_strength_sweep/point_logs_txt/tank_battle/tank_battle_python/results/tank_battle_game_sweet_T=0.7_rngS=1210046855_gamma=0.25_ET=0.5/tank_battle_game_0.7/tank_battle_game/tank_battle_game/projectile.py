"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional


class Projectile:
    """
    Projectile domain entity representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 0.0, velocity_y: float = 0.0) -> None:
        """
        Initialize the projectile with optional starting position and velocity.
        
        Args:
            x (float): Initial x-coordinate of the projectile. Defaults to 0.0.
            y (float): Initial y-coordinate of the projectile. Defaults to 0.0.
            velocity_x (float): Initial x-velocity of the projectile. Defaults to 0.0.
            velocity_y (float): Initial y-velocity of the projectile. Defaults to 0.0.
        """
        self._x = x
        self._y = y
        self._velocity_x = velocity_x
        self._velocity_y = velocity_y
        self._active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        Updates the projectile's position according to its velocity components.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y
    
    def interact(self) -> Optional[bool]:
        """
        Handle interactions of the projectile with the game environment.
        
        This could include hitting targets, boundaries, or other game objects.
        
        Returns:
            Optional[bool]: True if interaction was processed, None otherwise.
        """
        # In a more complex implementation, this might check for collisions
        # or trigger effects when the projectile interacts with something
        return True
    
    @property
    def x(self) -> float:
        """Get the current x-coordinate of the projectile."""
        return self._x
    
    @property
    def y(self) -> float:
        """Get the current y-coordinate of the projectile."""
        return self._y
    
    @property
    def active(self) -> bool:
        """Get whether the projectile is currently active."""
        return self._active
    
    @active.setter
    def active(self, value: bool) -> None:
        """Set the active status of the projectile."""
        self._active = value
    
    @property
    def velocity_x(self) -> float:
        """Get the current x-velocity of the projectile."""
        return self._velocity_x
    
    @property
    def velocity_y(self) -> float:
        """Get the current y-velocity of the projectile."""
        return self._velocity_y