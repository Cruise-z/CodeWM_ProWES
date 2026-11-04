"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle gameplay."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Sets up the tank, projectile, collision detector, and state manager.
        """
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the game flow by calling the appropriate
        methods on the various game components in the correct order.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile if needed
        if self.tank.can_fire():
            self.projectile = self.tank.fire()
        
        # Move the projectile if it exists
        if self.projectile:
            self.projectile.move()
            
        # Handle projectile interactions
        if self.projectile:
            self.projectile.interact()
            
        # Detect collisions
        if self.projectile:
            collision_result = self.collision.detect(self.tank, self.projectile)
            if collision_result:
                # Handle collision effects
                pass
                
        # Update game state
        self.state.update(self.tank, self.projectile)