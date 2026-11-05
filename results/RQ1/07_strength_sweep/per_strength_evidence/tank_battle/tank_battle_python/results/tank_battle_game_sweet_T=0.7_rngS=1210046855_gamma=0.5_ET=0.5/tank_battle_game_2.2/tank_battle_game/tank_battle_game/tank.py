"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default properties.
        
        Sets up the tank's initial position, direction, and other attributes.
        """
        self._x = 0.0
        self._y = 0.0
        self._direction = 0.0
    
    def move(self) -> None:
        """
        Move the tank in its current direction.
        
        Updates the tank's position based on its current direction and speed.
        """
        # In a real implementation, this would calculate new position
        # based on speed and direction, but for now we just print a message
        print("Tank moved")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's
        position and direction.
        """
        # In a real implementation, this would create a projectile
        # but for now we just print a message
        print("Tank fired projectile")