"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tank, projectile, collision detection,
and game state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle game."""

    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of tank, projectile, collision detector,
        and state manager with default configurations.
        """
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()

    def run(self) -> str:
        """
        Run the main game loop.
        
        Executes the sequence of operations for a single game cycle:
        - Move the tank
        - Fire projectile (if applicable)
        - Move the projectile
        - Detect collisions
        - Update game state
        
        Returns:
            str: A status message indicating the game execution result.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile if tank decides to fire
        if self.tank.should_fire():
            self.projectile = self.tank.fire()
        
        # Move the projectile if it exists
        if self.projectile:
            self.projectile.move()
            
            # Interact with environment (e.g., hit boundaries)
            self.projectile.interact()
        
        # Detect collisions
        if self.projectile:
            self.collision.detect(self.tank, self.projectile)
        
        # Update game state
        self.state.update()
        
        return "Game cycle executed successfully"