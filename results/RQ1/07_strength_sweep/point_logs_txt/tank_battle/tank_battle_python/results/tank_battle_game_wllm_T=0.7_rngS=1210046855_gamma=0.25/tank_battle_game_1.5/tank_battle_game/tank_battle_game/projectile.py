"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with the game environment.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank with movement and interaction capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.

        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial velocity (dx, dy) of the projectile.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        # Update position based on velocity
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )

    def interact(self) -> None:
        """
        Process interactions of the projectile with the game environment.
        
        This method could handle things like terrain interaction, 
        boundary checking, or other environmental effects.
        """
        # In a real implementation, this might check boundaries or interact with terrain
        pass