"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interactions.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction
    with other game entities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the initial position, direction, and other properties of the projectile.
        """
        self._x_position: float = 0.0
        self._y_position: float = 0.0
        self._direction: float = 0.0  # Angle in degrees
        self._is_active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its movement logic.
        In a more complex implementation, this might involve physics calculations
        or velocity considerations.
        """
        # Simple movement logic - move forward in current direction
        # In a real implementation, this would likely involve velocity and time steps
        speed: float = 2.0
        self._x_position += speed * self._direction
        self._y_position += speed * self._direction
    
    def interact(self) -> Optional[bool]:
        """
        Handle interactions of the projectile with other game elements.
        
        This method manages what happens when the projectile interacts with
        tanks, walls, or other obstacles. In a basic implementation, it might
        simply deactivate the projectile upon interaction.
        
        Returns:
            Optional[bool]: True if interaction was handled successfully, None otherwise.
        """
        # For simplicity, we'll just deactivate the projectile after interaction
        # In a real implementation, this would check for collisions and respond accordingly
        self._is_active = False
        return True