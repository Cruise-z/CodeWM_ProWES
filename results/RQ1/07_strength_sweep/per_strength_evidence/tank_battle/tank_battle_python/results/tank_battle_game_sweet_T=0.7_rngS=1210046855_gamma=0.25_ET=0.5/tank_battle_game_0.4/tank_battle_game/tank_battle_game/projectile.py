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
        # In a real implementation, this would likely involve velocity and time-based calculations
        x, y = self._position
        self._position = (x + 2.0, y)
    
    def interact(self) -> None:
        """
        Handle interactions between the projectile and the game environment.
        
        This method could implement behaviors such as hitting targets, 
        bouncing off walls, or other environmental interactions.
        """
        # For now, we'll just simulate interaction by deactivating the projectile
        # after some time or distance traveled
        # In a real implementation, this would check for collisions or other conditions
        if self._is_active:
            # Simulate projectile becoming inactive after moving a certain distance
            x, _ = self._position
            if x > 100.0:  # Arbitrary threshold for projectile expiration
                self._is_active = False