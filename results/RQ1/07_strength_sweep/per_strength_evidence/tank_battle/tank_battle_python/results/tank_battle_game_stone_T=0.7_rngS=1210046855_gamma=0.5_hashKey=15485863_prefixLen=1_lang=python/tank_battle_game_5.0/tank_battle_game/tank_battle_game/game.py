"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle, coordinating between
the tank, projectiles, collision detection, and game state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        This constructor sets up the core game elements including the tank,
        projectile, collision detector, and state manager.
        """
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the execution of game components in each frame,
        handling tank movement, projectile firing and movement, collision detection,
        and state updates.
        """
        # Example game loop logic
        # In a real implementation, this would be more complex with proper timing
        
        # Move the tank
        self.tank.move()
        
        # Fire projectile (if applicable)
        self.projectile = self.tank.fire()
        
        # Move projectile if it exists
        if self.projectile:
            self.projectile.move()
            
        # Detect collisions
        if self.projectile:
            collision_result = self.collision.detect(self.tank, self.projectile)
            if collision_result:
                self.projectile.interact(collision_result)
                
        # Update game state
        self.state.update(self.tank, self.projectile)