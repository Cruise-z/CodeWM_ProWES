"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components such as tanks, projectiles, collision detection,
and game state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game flow."""
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of all required game components with default values.
        """
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game by calling the necessary
        methods in the correct order for each game cycle.
        """
        # Example game loop logic
        # In a real implementation, this would contain actual game loop logic
        # with input handling, updating, rendering, etc.
        
        # Move tank
        self.tank.move()
        
        # Fire projectile (if applicable)
        self.projectile = self.tank.fire()
        
        # Move projectile
        if self.projectile:
            self.projectile.move()
            
        # Detect collisions
        if self.projectile:
            collision_result = self.collision.detect(self.tank, self.projectile)
            if collision_result:
                self.projectile.interact(collision_result)
                
        # Update game state
        self.state.update(self.tank, self.projectile)