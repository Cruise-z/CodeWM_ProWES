"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self) -> None:
        """
        Initialize the tank with default properties.
        
        Sets up the tank's position, direction, and other attributes.
        """
        self._x = 0.0
        self._y = 0.0
        self._direction = 0.0  # In degrees

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        Updates the tank's position according to its direction and speed.
        """
        # In a real implementation, this would update position based on direction and speed
        # For now, we'll just print a message to indicate the action
        print("Tank moved")

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create a new projectile at the tank's position
        and set its initial trajectory based on the tank's direction.
        """
        # In a real implementation, this would create and launch a projectile
        # For now, we'll just print a message to indicate the action
        print("Tank fired projectile")