"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing logic.
"""

class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up initial tank properties such as position and direction.
        """
        self._x_position = 0.0
        self._y_position = 0.0
        self._direction = 0.0
    
    def move(self) -> None:
        """
        Move the tank in its current direction.
        
        Updates the tank's position based on its direction and speed.
        """
        # In a real implementation, this would calculate new position
        # based on speed and direction, but for now we'll just print a message
        print("Tank moved")
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile object
        at the tank's current position and direction.
        """
        # In a real implementation, this would create a projectile
        # at the tank's position and direction, but for now we'll just print a message
        print("Tank fired projectile")