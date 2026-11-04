"""Projectile entity module for the tank battle game."""

from typing import Optional


class Projectile:
    """Represents a projectile entity in the tank battle game.
    
    This class handles projectile movement and interaction functionality.
    """

    def __init__(
        self, 
        x: float = 0.0, 
        y: float = 0.0, 
        velocity_x: float = 0.0, 
        velocity_y: float = 0.0
    ) -> None:
        """Initialize the projectile with optional starting position and velocity.
        
        Args:
            x: Initial x-coordinate of the projectile. Defaults to 0.0.
            y: Initial y-coordinate of the projectile. Defaults to 0.0.
            velocity_x: Initial horizontal velocity of the projectile. Defaults to 0.0.
            velocity_y: Initial vertical velocity of the projectile. Defaults to 0.0.
        """
        self._x = x
        self._y = y
        self._velocity_x = velocity_x
        self._velocity_y = velocity_y

    def move(self) -> None:
        """Move the projectile based on its velocity.
        
        This method updates the projectile's position by adding its velocity
        components to its current coordinates.
        """
        # Update position based on velocity
        self._x += self._velocity_x
        self._y += self._velocity_y

    def interact(self) -> None:
        """Interact with the environment.
        
        This method would contain logic for projectile interactions such as
        hitting targets, terrain effects, or boundary conditions.
        """
        # Placeholder implementation for projectile interaction
        # In a full implementation, this might check boundaries or hit targets
        pass