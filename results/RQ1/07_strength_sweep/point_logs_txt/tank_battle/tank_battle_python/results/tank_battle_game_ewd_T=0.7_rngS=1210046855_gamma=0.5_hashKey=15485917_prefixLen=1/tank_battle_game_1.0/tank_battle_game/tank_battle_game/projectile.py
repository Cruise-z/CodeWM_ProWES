"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """

    def __init__(self) -> None:
        """
        Initialize the projectile with default properties.
        """
        self._position_x = 0.0
        self._position_y = 0.0
        self._velocity_x = 0.0
        self._velocity_y = 0.0
        self._active = False

    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position according to its current velocity.
        """
        # In a real implementation, this would calculate new position based on velocity
        # For now, we'll just simulate movement
        self._position_x += self._velocity_x
        self._position_y += self._velocity_y

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the environment.
        
        This method would typically handle things like terrain interaction, 
        enemy collisions, or other environmental effects.
        """
        # In a real implementation, this would check for collisions or other interactions
        # For now, we'll just simulate some interaction
        if self._active:
            # Simulate some decay or effect
            self._velocity_x *= 0.99
            self._velocity_y *= 0.99

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the projectile's position.
        """
        return (self._position_x, self._position_y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the projectile.
        
        Args:
            x (float): The new x coordinate.
            y (float): The new y coordinate.
        """
        self._position_x = x
        self._position_y = y

    def get_velocity(self) -> tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            tuple[float, float]: The velocity in x and y directions.
        """
        return (self._velocity_x, self._velocity_y)

    def set_velocity(self, vx: float, vy: float) -> None:
        """
        Set the velocity of the projectile.
        
        Args:
            vx (float): The new velocity in x direction.
            vy (float): The new velocity in y direction.
        """
        self._velocity_x = vx
        self._velocity_y = vy

    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active

    def activate(self) -> None:
        """
        Activate the projectile.
        
        This method sets the projectile to an active state, enabling movement and interaction.
        """
        self._active = True

    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        This method sets the projectile to an inactive state, stopping movement and interaction.
        """
        self._active = False