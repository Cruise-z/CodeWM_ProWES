"""Tank entity module for the tank battle game."""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._angle: float = 0.0
        self._is_firing: bool = False
    
    def move(self) -> None:
        """Move the tank forward."""
        # Simple movement logic - in a real implementation this would update position
        # based on angle and speed
        self._x += 1.0
        self._y += 1.0
    
    def fire(self) -> Optional[bool]:
        """Fire a projectile from the tank.
        
        Returns:
            Optional[bool]: True if fired successfully, None otherwise.
        """
        # In a more complex implementation, this might return a projectile object
        # or handle firing logic
        self._is_firing = True
        return True