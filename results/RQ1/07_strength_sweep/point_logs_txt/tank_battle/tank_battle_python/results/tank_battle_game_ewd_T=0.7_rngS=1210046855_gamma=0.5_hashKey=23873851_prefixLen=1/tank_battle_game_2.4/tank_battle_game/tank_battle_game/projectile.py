"""Projectile entity module for the tank battle game."""

class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self) -> None:
        """Initialize the projectile with default position and state."""
        self.x: float = 0.0
        self.y: float = 0.0
        self.active: bool = False
    
    def move(self) -> None:
        """Move the projectile to a new position."""
        # In a real implementation, this would update the projectile's position
        # For now, we'll just simulate the action
        if self.active:
            self.x += 2.0
            self.y += 2.0
    
    def interact(self) -> None:
        """Handle interaction of the projectile with other game elements."""
        # In a real implementation, this would check for collisions or other interactions
        # For now, we'll just simulate the action
        if self.active:
            self.active = False