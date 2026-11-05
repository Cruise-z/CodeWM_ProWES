"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Projectile domain entity representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction with the game world.
    """
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the projectile's initial position at the origin (0, 0) and 
        initializes its active state to False.
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._is_active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile within the game world.
        
        This method updates the projectile's position based on its current movement logic.
        In a more complex implementation, this might involve velocity calculations or physics.
        """
        # For now, we'll just simulate movement by incrementing the x-coordinate
        # In a real implementation, this would likely involve velocity and time
        x, y = self._position
        self._position = (x + 2.0, y)
    
    def interact(self) -> None:
        """
        Handle interactions between the projectile and the game environment.
        
        This method could implement behaviors such as hitting targets, terrain interaction,
        or other environmental effects. For now, it simply deactivates the projectile after moving.
        """
        # In a more complex implementation, this might check for collisions or other interactions
        # For now, we'll just deactivate the projectile after one move cycle
        self._is_active = False