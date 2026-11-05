"""Domain entity module for the projectile in the tank battle game."""

from typing import Tuple


class Projectile:
    """Represents a projectile entity in the game with movement and interaction capabilities."""
    
    def __init__(self) -> None:
        """Initialize the projectile with default position."""
        self._position: Tuple[int, int] = (0, 0)
    
    def move(self) -> None:
        """Move the projectile to a new position."""
        # In a more complex implementation, this would contain logic
        # for projectile movement based on trajectory or physics
        self._position = (self._position[0] + 2, self._position[1] + 2)
    
    def interact(self) -> None:
        """Handle interaction of the projectile with game elements."""
        # In a more complex implementation, this could trigger effects
        # like explosions, damage calculation, etc.
        pass
    
    def get_position(self) -> Tuple[int, int]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple[int, int]: The x and y coordinates of the projectile's position.
        """
        return self._position