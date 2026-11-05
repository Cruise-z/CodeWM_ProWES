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
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its velocity.
        """
        # Update position based on velocity
        self._x_position += self._x_velocity
        self._y_position += self._y_velocity
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method could implement behaviors like hitting targets, bouncing off walls,
        or disappearing after a certain time or distance.
        """
        # In a more complex implementation, this would contain interaction logic
        # such as checking for collisions with targets or boundaries
        if self._is_active:
            # Simulate some interaction behavior
            pass
    
    def activate(self, x_pos: float, y_pos: float, x_vel: float, y_vel: float) -> None:
        """
        Activate the projectile at a specific position with given velocity.
        
        Args:
            x_pos (float): Initial x position of the projectile
            y_pos (float): Initial y position of the projectile
            x_vel (float): X component of velocity
            y_vel (float): Y component of velocity
        """
        self._x_position = x_pos
        self._y_position = y_pos
        self._x_velocity = x_vel
        self._y_velocity = y_vel
        self._is_active = True
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        Marks the projectile as inactive, typically when it has hit something or gone out of bounds.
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
            tuple[float, float]: A tuple containing (x_position, y_position).
        """
        return (self._x_position, self._y_position)
    
    def get_velocity(self) -> tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            tuple[float, float]: A tuple containing (x_velocity, y_velocity).
        """
        return (self._x_velocity, self._y_velocity)