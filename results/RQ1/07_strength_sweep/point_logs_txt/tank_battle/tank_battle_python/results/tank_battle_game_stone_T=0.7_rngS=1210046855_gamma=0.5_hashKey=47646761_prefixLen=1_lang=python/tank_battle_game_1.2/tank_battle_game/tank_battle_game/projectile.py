"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement and interaction behavior,
representing a key domain entity in the game.
"""

from typing import Tuple


class Projectile:
    """
    Projectile domain entity representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with the game environment.
    """
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the projectile's initial position at the origin (0, 0) and
        initializes its active state.
        """
        self._position: Tuple[int, int] = (0, 0)
        self._is_active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile within the game environment.
        
        This method updates the projectile's position based on its movement logic.
        For this implementation, we'll simulate movement by updating position.
        """
        # In a real implementation, this would contain actual movement logic
        # such as velocity, direction, physics calculations, etc.
        if self._is_active:
            self._position = (self._position[0] + 2, self._position[1] + 2)
    
    def interact(self) -> None:
        """
        Interact with the game environment.
        
        This method handles interactions such as hitting walls or other objects.
        For this implementation, we'll simulate environment interaction.
        """
        # In a real implementation, this would check for collisions with
        # boundaries, obstacles, or other entities and respond accordingly
        if self._position[0] > 100 or self._position[1] > 100:
            self._is_active = False