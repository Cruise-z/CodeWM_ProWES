"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing behaviors.
"""

class Tank:
    """
    Tank domain entity class.
    
    This class represents a tank in the game and handles its movement and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position at (0, 0) and default firing state.
        """
        self._x_position = 0
        self._y_position = 0
        self._is_firing = False
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on its movement logic.
        In a more complex implementation, this might handle acceleration, direction,
        or other movement parameters.
        """
        # For simplicity, we'll just increment the position
        self._x_position += 1
        self._y_position += 1
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method sets the tank's firing state to True, indicating that
        a projectile should be created or launched.
        """
        self._is_firing = True