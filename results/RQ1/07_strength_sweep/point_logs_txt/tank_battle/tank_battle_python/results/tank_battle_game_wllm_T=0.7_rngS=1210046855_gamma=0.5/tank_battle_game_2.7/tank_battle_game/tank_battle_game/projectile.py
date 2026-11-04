"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behavior.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile entity in the game."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a starting position.
        
        Args:
            position: The initial position of the projectile as (x, y) coordinates.
        """
        self._position = position
    
    def move(self) -> None:
        """Move the projectile.
        
        This method would contain the logic for moving the projectile,
        such as updating its position based on velocity or trajectory.
        """
        # In a more complete implementation, this would update the projectile's position
        # For now, we just print a message to indicate movement
        print("Projectile moved")
    
    def interact(self) -> None:
        """Interact with the game environment.
        
        This method would contain the logic for what happens when the projectile
        interacts with other game elements, such as hitting a wall or tank.
        """
        # In a more complete implementation, this would handle interactions
        # For now, we just print a message to indicate interaction
        print("Projectile interacted with environment")