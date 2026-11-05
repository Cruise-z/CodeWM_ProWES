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
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the game execution by calling
        the appropriate methods on game components in the correct order.
        """
        # Initialize game state
        self.state.initialize()
        
        # Main game loop
        while not self.state.is_game_over():
            # Handle tank movement
            self.tank.move()
            
            # Handle tank firing
            if self.tank.can_fire():
                self.projectile = self.tank.fire()
            
            # Handle projectile movement
            if self.projectile:
                self.projectile.move()
                
                # Handle projectile interaction
                self.projectile.interact()
                
                # Check for collisions
                if self.collision.detect(self.tank, self.projectile):
                    # Update game state when collision occurs
                    self.state.update(self.tank, self.projectile)
                    
                    # Remove the projectile after collision
                    self.projectile = None
            
            # Update game state
            self.state.update(self.tank, self.projectile)