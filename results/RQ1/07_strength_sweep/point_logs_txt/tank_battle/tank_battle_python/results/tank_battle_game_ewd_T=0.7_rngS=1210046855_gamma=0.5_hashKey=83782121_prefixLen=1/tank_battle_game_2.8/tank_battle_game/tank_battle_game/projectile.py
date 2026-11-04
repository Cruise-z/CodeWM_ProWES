"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interactions within the game.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) position of the projectile.
            velocity: The initial (vx, vy) velocity of the projectile.
        """
        self._position = position
        self._velocity = velocity
        self._active = True
        
    def move(self, time_delta: float = 1.0) -> None:
        """Move the projectile based on its velocity.
        
        Args:
            time_delta: The time interval for the movement calculation.
        """
        if not self._active:
            return
            
        # Update position based on velocity and time
        new_x = self._position[0] + self._velocity[0] * time_delta
        new_y = self._position[1] + self._velocity[1] * time_delta
        self._position = (new_x, new_y)
        
        # In a real implementation, this might include gravity or other forces
        print(f"Projectile moved to position {self._position}")
        
    def interact(self) -> None:
        """Handle interactions of the projectile with game elements."""
        # In a real implementation, this could check for collisions
        # or trigger effects when the projectile hits something
        print("Projectile interacted with game elements")
        
    def deactivate(self) -> None:
        """Deactivate the projectile (e.g., when it hits something)."""
        self._active = False
        
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            The (x, y) position of the projectile.
        """
        return self._position
        
    @property
    def velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the projectile.
        
        Returns:
            The (vx, vy) velocity of the projectile.
        """
        return self._velocity
        
    @velocity.setter
    def velocity(self, value: Tuple[float, float]) -> None:
        """Set the velocity of the projectile.
        
        Args:
            value: The new velocity as (vx, vy).
        """
        self._velocity = value
        
    @property
    def active(self) -> bool:
        """Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active