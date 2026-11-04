"""Tank entity module for the tank battle game."""

class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self.x: float = 0.0
        self.y: float = 0.0
        self.health: int = 100
    
    def move(self) -> None:
        """Move the tank to a new position."""
        # In a real implementation, this would update the tank's position
        # For now, we'll just simulate the action
        self.x += 1.0
        self.y += 1.0
    
    def fire(self) -> None:
        """Fire a projectile from the tank."""
        # In a real implementation, this would create a projectile
        # For now, we'll just simulate the action
        pass