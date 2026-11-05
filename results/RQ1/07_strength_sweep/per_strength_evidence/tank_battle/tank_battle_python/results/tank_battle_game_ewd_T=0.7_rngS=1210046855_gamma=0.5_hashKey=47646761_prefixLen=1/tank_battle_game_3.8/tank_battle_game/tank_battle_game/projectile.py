"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Optional, Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction with game elements.
    """
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the initial position, velocity, and other properties of the projectile.
        """
        self._x_position: float = 0.0
        self._y_position: float = 0.0
        self._velocity_x: float = 0.0
        self._velocity_y: float = 0.0
        self._is_active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its movement physics.
        In a more complex implementation, this might involve acceleration or other forces.
        """
        # Update position based on velocity
        self._x_position += self._velocity_x
        self._y_position += self._velocity_y
        
        # Simple decay - reduce velocity over time to simulate friction
        self._velocity_x *= 0.99
        self._velocity_y *= 0.99
    
    def interact(self) -> Optional[str]:
        """
        Handle interactions of the projectile with game elements.
        
        This method processes what happens when the projectile interacts with other objects
        such as tanks, walls, or other obstacles.
        
        Returns:
            Optional[str]: A message describing the interaction result or None if no interaction occurred.
        """
        # For simplicity, assume the projectile can interact with something
        # In a real implementation, this would check for collisions with other objects
        
        # If projectile is no longer active, return None
        if not self._is_active:
            return None
            
        # Simple interaction - deactivate projectile after some time or distance
        # This is a placeholder for more complex interaction logic
        if abs(self._x_position) > 1000 or abs(self._y_position) > 1000:
            self._is_active = False
            return "Projectile went out of bounds"
        
        return "Projectile interacting with environment"
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the projectile's position.
        """
        return (self._x_position, self._y_position)
    
    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            tuple[float, float]: The (vx, vy) velocity components of the projectile.
        """
        return (self._velocity_x, self._velocity_y)
    
    def set_position(self, x: float, y: float) -> None:
        """
        Set the projectile's position to specified coordinates.
        
        Args:
            x (float): The new x-coordinate.
            y (float): The new y-coordinate.
        """
        self._x_position = x
        self._y_position = y
    
    def set_velocity(self, vx: float, vy: float) -> None:
        """
        Set the projectile's velocity to specified values.
        
        Args:
            vx (float): The new x-velocity.
            vy (float): The new y-velocity.
        """
        self._velocity_x = vx
        self._velocity_y = vy
    
    def activate(self) -> None:
        """
        Activate the projectile to begin its movement.
        
        This method sets the projectile to an active state where it can move and interact.
        """
        self._is_active = True
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        This method stops the projectile from moving or interacting with game elements.
        """
        self._is_active = False
    
    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._is_active