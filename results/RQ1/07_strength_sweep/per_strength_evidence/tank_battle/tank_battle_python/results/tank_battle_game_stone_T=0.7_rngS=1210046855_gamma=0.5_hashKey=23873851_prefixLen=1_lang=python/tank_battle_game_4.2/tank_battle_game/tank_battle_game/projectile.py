"""Projectile entity module for the tank battle game."""

from typing import Tuple


class Projectile:
    """Represents a projectile in the tank battle game.
    
    The projectile can move and interact with the environment.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a starting position.
        
        Args:
            position: Starting (x, y) coordinates of the projectile. Defaults to (0.0, 0.0).
        """
        self._position = position
    
    def move(self) -> None:
        """Move the projectile.
        
        This is a placeholder implementation. In a real game, this would update
        the projectile's position based on velocity or physics.
        """
        # Example movement logic - in practice this would be more complex
        # For now we'll just print a message to indicate movement occurred
        print("Projectile moved")
    
    def interact(self) -> None:
        """Interact with the environment.
        
        This is a placeholder implementation. In a real game, this could involve
        checking boundaries, interacting with terrain, or other environmental effects.
        """
        # Example interaction logic - in practice this would be more complex
        # For now we'll just print a message to indicate interaction occurred
        print("Projectile interacted with environment")