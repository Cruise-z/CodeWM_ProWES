"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up initial projectile properties like position, velocity, and status.
        """
        self._x_position = 0.0
        self._y_position = 0.0
        self._x_velocity = 0.0
        self._y_velocity = 0.0
        self._is_active = False
        
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position according to its current velocity.
        """
        # Update position based on velocity
        self._x_position += self._x_velocity
        self._y_position += self._y_velocity
        
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would typically check for collisions with walls or other objects
        and respond accordingly (e.g., bounce, stop, etc.).
        """
        # In a real implementation, this would contain logic for
        # handling interactions like hitting walls or obstacles
        # For now, we just check if the projectile is active
        if not self._is_active:
            return
            
        # Simple boundary checking - in a real game this would be more sophisticated
        # For now, we'll just deactivate if it goes off-screen
        if self._x_position < 0 or self._x_position > 100 or self._y_position < 0 or self._y_position > 100:
            self._is_active = False