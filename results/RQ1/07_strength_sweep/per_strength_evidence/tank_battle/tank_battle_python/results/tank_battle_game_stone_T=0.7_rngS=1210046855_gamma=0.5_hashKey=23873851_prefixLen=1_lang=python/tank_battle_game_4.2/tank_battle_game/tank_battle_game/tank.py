"""Tank entity module for the tank battle game."""

from typing import Tuple


class Tank:
    """Represents a tank in the tank battle game.
    
    The tank can move and fire projectiles.
    """
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the tank with a starting position.
        
        Args:
            position: Starting (x, y) coordinates of the tank. Defaults to (0.0, 0.0).
        """
        self._position = position
    
    def move(self) -> None:
        """Move the tank.
        
        This is a placeholder implementation. In a real game, this would update
        the tank's position based on input or AI logic.
        """
        # Example movement logic - in practice this would be more complex
        # For now we'll just print a message to indicate movement occurred
        print("Tank moved")
    
    def fire(self) -> None:
        """Fire a projectile from the tank.
        
        This is a placeholder implementation. In a real game, this would create
        a new projectile at the tank's position.
        """
        # Example firing logic - in practice this would create a new projectile
        # For now we'll just print a message to indicate firing occurred
        print("Tank fired projectile")