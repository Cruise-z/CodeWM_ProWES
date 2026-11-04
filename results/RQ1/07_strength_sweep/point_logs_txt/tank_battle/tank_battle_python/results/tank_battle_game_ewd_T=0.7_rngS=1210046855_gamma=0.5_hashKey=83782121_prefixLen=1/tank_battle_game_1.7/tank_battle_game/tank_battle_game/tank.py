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
        Move the tank within the game arena.
        
        This method updates the tank's position based on game physics
        and movement rules.
        """
        # In a more complex implementation, this would contain movement logic
        # For now, we'll just indicate that movement occurred
        self._x_position += 1.0
        self._y_position += 1.0
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method sets the firing state of the tank to indicate
        that a projectile should be launched.
        """
        self._is_firing = True