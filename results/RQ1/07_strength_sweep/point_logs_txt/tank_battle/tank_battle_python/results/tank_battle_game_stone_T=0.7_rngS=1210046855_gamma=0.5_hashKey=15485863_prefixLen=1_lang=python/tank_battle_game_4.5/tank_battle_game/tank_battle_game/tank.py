"""
Tank domain entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position and state attributes.
        """
        self.position_x: float = 0.0
        self.position_y: float = 0.0
        self.is_firing: bool = False
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        Updates the tank's position based on its movement logic.
        """
        # Simple movement implementation - in a real game this would be more complex
        self.position_x += 1.0
        self.position_y += 1.0
    
    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        Sets the firing state to True to indicate that a projectile should be created.
        """
        self.is_firing = True