"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile entity in the game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with position and velocity.
        
        Args:
            position: The initial position of the projectile as (x, y) coordinates.
            velocity: The initial velocity of the projectile as (vx, vy) components.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """Move the projectile.
        
        This method updates the projectile's position based on its velocity.
        """
        # Update position based on velocity
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)
    
    def interact(self) -> None:
        """Interact with the game environment.
        
        This method would contain logic for how the projectile interacts
        with other game elements, such as walls, targets, or other projectiles.
        """
        # In a more complex implementation, this would handle interactions
        # with game objects like walls, targets, etc.
        pass