"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: The x-coordinate of the projectile's position (default: 0.0)
            y: The y-coordinate of the projectile's position (default: 0.0)
            direction: The direction the projectile is traveling in degrees (default: 0.0)
            speed: The speed at which the projectile travels (default: 5.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its direction
        and speed. For simplicity, we're just printing a message here.
        """
        # In a real implementation, this would update the projectile's position
        # based on its direction and speed. For now, we just print a message
        # to indicate the action occurred.
        print(f"Projectile moved to position ({self._x}, {self._y})")
    
    def interact(self) -> Optional[str]:
        """
        Handle interactions when the projectile is fired or hits something.
        
        Returns:
            str: A message indicating the interaction result,
                 or None if no interaction occurred.
        """
        # In a real implementation, this would handle collision detection,
        # destruction of targets, etc. For now, we just print a message
        # to indicate the action occurred.
        print("Projectile interacted with environment")
        return "Interaction completed"