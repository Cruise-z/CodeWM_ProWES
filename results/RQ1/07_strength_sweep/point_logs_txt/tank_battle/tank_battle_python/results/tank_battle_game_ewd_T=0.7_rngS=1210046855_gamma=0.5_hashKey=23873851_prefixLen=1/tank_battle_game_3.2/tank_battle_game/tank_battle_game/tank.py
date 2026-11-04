"""Domain entity module for the tank in the tank battle game."""

from typing import Tuple


class Tank:
    """Represents a tank entity in the game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and fire status."""
        self._position: Tuple[int, int] = (0, 0)
        self._fired: bool = False
    
    def move(self) -> None:
        """Move the tank to a new position."""
        # In a more complex implementation, this would contain logic
        # for tank movement based on input or AI decisions
        self._position = (self._position[0] + 1, self._position[1] + 1)
    
    def fire(self) -> None:
        """Fire a projectile from the tank."""
        self._fired = True
    
    def has_fired(self) -> bool:
        """Check if the tank has fired a projectile.
        
        Returns:
            bool: True if the tank has fired, False otherwise.
        """
        return self._fired
    
    def get_position(self) -> Tuple[int, int]:
        """Get the current position of the tank.
        
        Returns:
            Tuple[int, int]: The x and y coordinates of the tank's position.
        """
        return self._position