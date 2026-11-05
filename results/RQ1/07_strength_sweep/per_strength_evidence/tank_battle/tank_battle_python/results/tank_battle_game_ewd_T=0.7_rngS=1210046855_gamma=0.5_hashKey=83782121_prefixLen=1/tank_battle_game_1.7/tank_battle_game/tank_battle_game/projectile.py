"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the projectile's initial position, velocity, and active state.
        """
        self._x_position = 0.0
        self._y_position = 0.0
        self._x_velocity = 0.0
        self._y_velocity = 0.0
        self._is_active = False
    
    def move(self) -> None:
        """
        Move the projectile within the game arena.
        
        This method updates the projectile's position based on its velocity
        and game physics rules.
        """
        # Update position based on velocity
        self._x_position += self._x_velocity
        self._y_position += self._y_velocity
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the game environment.
        
        This method manages what happens when the projectile interacts
        with other game objects or boundaries.
        """
        # In a more complex implementation, this would contain interaction logic
        # For now, we'll just indicate that interaction occurred
        if self._is_active:
            # Simulate some interaction behavior
            pass
    
    def activate(self, x: float, y: float, vx: float, vy: float) -> None:
        """
        Activate the projectile at a given position with velocity.
        
        Args:
            x (float): Initial x position
            y (float): Initial y position  
            vx (float): X velocity
            vy (float): Y velocity
        """
        self._x_position = x
        self._y_position = y
        self._x_velocity = vx
        self._y_velocity = vy
        self._is_active = True
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        Marks the projectile as inactive, typically after it has hit something
        or gone out of bounds.
        """
        self._is_active = False
    
    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._is_active
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the projectile.
        """
        return (self._x_position, self._y_position)
    
    def get_velocity(self) -> tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            tuple[float, float]: The x and y velocity components of the projectile.
        """
        return (self._x_velocity, self._y_velocity)