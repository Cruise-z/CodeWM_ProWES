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
        # such as updating position based on velocity or physics
        if self._is_active:
            self._position = (self._position[0] + 2, self._position[1] + 2)
    
    def interact(self) -> None:
        """
        Interact with the game environment.
        
        This method handles interactions such as hitting walls or other objects.
        For this implementation, we'll simulate environment interaction.
        """
        # In a real implementation, this would contain logic for
        # handling collisions with walls, tanks, or other objects
        if self._is_active:
            # Simulate interaction with environment
            # For example, change direction or deactivate on wall hit
            pass
    
    def activate(self) -> None:
        """
        Activate the projectile for movement.
        
        This method sets the projectile's active state to True, allowing it
        to move and interact within the game environment.
        """
        self._is_active = True
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        This method sets the projectile's active state to False, stopping
        its movement and interactions.
        """
        self._is_active = False