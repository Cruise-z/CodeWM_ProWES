"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position and firing state.
        """
        self._x_position = 0.0
        self._y_position = 0.0
        self._is_firing = False
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on its movement logic.
        """
        # In a more complex implementation, this would contain movement logic
        # such as updating x_position and y_position based on input or AI
        self._x_position += 1.0
        self._y_position += 1.0
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method sets the firing state to True, indicating that a projectile
        should be created and launched from the tank's current position.
        """
        self._is_firing = True