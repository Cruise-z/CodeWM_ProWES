"""
Game orchestration module for the tank battle game.

This module handles the main game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from typing import Optional

from .tank import Tank
from .projectile import Projectile
from .collision import Collision
from .state import State


class Game:
    """Orchestrates the game lifecycle and coordinates game components."""

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow by calling
        the appropriate methods on game components in the correct order.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile if applicable
        if self.tank.can_fire():
            self.projectile = self.tank.fire()
        
        # Move the projectile if it exists
        if self.projectile:
            self.projectile.move()
            
            # Interact with environment
            self.projectile.interact()
            
            # Check for collisions
            if self.collision.detect(self.projectile):
                # Update game state when collision occurs
                self.state.update()