"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between different
game components like tanks, projectiles, collision detection, and state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.
    
    This class manages the game lifecycle, including initialization,
    updating game state, and handling the main game loop.
    """

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        interactions between game objects until the game ends.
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
                    self.state.update_score()
                    self.projectile = None
            
            # Update game state
            self.state.update()