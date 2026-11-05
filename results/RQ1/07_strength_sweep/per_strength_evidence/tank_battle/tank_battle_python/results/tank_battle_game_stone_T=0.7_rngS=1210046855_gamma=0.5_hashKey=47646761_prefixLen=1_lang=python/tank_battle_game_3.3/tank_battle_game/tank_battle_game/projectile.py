"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction behaviors.
"""

class Projectile:
    """
    Projectile domain entity class.
    
    This class represents a projectile in the game and handles its movement and interaction capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the projectile's initial position at (0, 0) and default active state.
        """
        self._x_position = 0
        self._y_position = 0
        self._is_active = False
    
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its movement logic.
        In a more complex implementation, this might handle velocity, direction,
        or other movement parameters.
        """
        # For simplicity, we'll just increment the position
        self._x_position += 2
        self._y_position += 2
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        This method manages the projectile's behavior when interacting with
        other game objects like tanks or obstacles. It may include effects
        such as damage or destruction.
        """
        # For simplicity, we'll just deactivate the projectile after interaction
        self._is_active = False