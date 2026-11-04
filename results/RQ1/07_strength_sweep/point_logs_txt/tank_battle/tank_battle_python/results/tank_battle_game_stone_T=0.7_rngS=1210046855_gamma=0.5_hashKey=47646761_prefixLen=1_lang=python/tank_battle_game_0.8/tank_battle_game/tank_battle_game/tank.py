"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behaviors.
"""

from typing import Optional


class Tank:
    """
    Tank entity class representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a new tank with optional starting position and direction.
        
        Args:
            x (float): Initial X coordinate of the tank. Defaults to 0.0.
            y (float): Initial Y coordinate of the tank. Defaults to 0.0.
            direction (float): Initial direction of the tank in degrees. Defaults to 0.0.
        """
        self.x = x
        self.y = y
        self.direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            distance (float): Distance to move. Positive values move forward,
                              negative values move backward. Defaults to 1.0.
        """
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self.x += distance * 0.1
        self.y += distance * 0.1
    
    def fire(self) -> Optional[str]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[str]: A message indicating the firing action, or None if no projectile
                          can be fired. In this simplified implementation, always returns a message.
        """
        # In a more complex implementation, this might check ammo or cooldown
        return "Tank fired a projectile"