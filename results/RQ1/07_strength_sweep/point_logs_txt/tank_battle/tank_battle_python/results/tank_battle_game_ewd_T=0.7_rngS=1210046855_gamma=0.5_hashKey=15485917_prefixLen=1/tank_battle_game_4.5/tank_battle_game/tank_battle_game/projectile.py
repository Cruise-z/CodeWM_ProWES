"""
Projectile entity module for the tank battle game.

This module defines the Projectile class responsible for projectile movement
and interaction with the game environment.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up initial projectile properties including position and movement status.
        """
        self._x_position: float = 0.0
        self._y_position: float = 0.0
        self._is_active: bool = False

    def move(self) -> None:
        """
        Move the projectile within the game environment.
        
        This method updates the projectile's position based on its current movement logic.
        For this simplified implementation, we just print a movement action.
        """
        # In a more complex implementation, this would calculate new position
        # based on velocity, direction, and game physics
        self._x_position += 2.0
        self._y_position += 2.0
        print("Projectile moved")

    def interact(self) -> Optional[bool]:
        """
        Interact with the game environment.
        
        This method handles any interactions the projectile might have with
        other game objects or environmental factors.
        
        Returns:
            Optional[bool]: True if interaction occurred, None otherwise.
        """
        # Simplified interaction logic - in a real game this would handle
        # interactions with terrain, enemies, etc.
        self._is_active = True
        print("Projectile interacting with environment")
        return True