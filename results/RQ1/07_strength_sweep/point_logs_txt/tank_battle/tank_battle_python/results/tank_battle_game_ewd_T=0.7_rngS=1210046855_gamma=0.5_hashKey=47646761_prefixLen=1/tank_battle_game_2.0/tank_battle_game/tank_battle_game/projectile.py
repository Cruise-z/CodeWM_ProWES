"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with a position, direction, and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Initial traveling direction in degrees (0 = right)
            speed: Speed of the projectile in units per tick
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = True  # Whether the projectile is currently active
        
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        """
        if not self._active:
            return
            
        # Calculate movement vector
        rad = math.radians(self._direction)
        dx = self._speed * math.cos(rad)
        dy = self._speed * math.sin(rad)
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
    
    def interact(self, other_entities: list) -> None:
        """
        Handle interactions between the projectile and other game entities.
        
        Args:
            other_entities: List of other game entities to interact with
        """
        if not self._active:
            return
            
        # Simple interaction: mark as inactive if it goes off-screen
        # In a more complex game, this could check for collisions with tanks, walls, etc.
        x, y = self._position
        
        # For simplicity, consider projectile inactive if it moves too far from center
        # This is a basic implementation - a real game might have more sophisticated bounds
        if abs(x) > 1000 or abs(y) > 1000:
            self._active = False
            
        # Check for interactions with other entities (simplified)
        # In a real implementation, this would check collision with tanks or obstacles
        for entity in other_entities:
            if hasattr(entity, 'position'):
                entity_x, entity_y = entity.position
                distance = math.sqrt((x - entity_x)**2 + (y - entity_y)**2)
                
                # If close enough, trigger some interaction
                # This is a placeholder for more complex interaction logic
                if distance < 20:  # Simple proximity check
                    # For now, just mark as inactive upon interaction
                    self._active = False
    
    def update(self) -> None:
        """
        Update projectile state (e.g., check if it should be removed).
        """
        # In a more complex implementation, this might handle particle effects,
        # sound, or other visual/audio feedback
        pass
        
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile."""
        return self._position
        
    @property
    def active(self) -> bool:
        """Get whether the projectile is currently active."""
        return self._active
        
    @property
    def direction(self) -> float:
        """Get the current direction of the projectile."""
        return self._direction
        
    def reset(self, position: Tuple[float, float], direction: float) -> None:
        """
        Reset the projectile to a new position and direction.
        
        Args:
            position: New (x, y) coordinates for the projectile
            direction: New traveling direction in degrees
        """
        self._position = position
        self._direction = direction
        self._active = True