"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, including initializing
game components, running the game loop, and managing interactions between
various game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """Initialize the game with default components."""
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the game flow by calling the appropriate
        methods on game entities in the correct sequence.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile if needed
        if self.tank.can_fire():
            self.projectile = self.tank.fire()
        
        # Move the projectile if it exists
        if self.projectile:
            self.projectile.move()
            
            # Interact with environment
            self.projectile.interact()
            
            # Check for collisions
            if self.collision.detect(self.projectile, self.tank):
                # Update game state when collision occurs
                self.state.update()