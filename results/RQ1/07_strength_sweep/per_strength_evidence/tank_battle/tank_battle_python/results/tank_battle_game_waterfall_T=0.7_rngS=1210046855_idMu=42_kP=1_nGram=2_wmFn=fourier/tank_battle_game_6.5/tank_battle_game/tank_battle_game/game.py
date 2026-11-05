"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle and coordinates
between different game components.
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
    updating game state, and handling game events.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of all required game components with default settings.
        """
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method contains the primary game loop logic that:
        - Updates tank movements
        - Handles firing actions
        - Updates projectile positions
        - Checks for collisions
        - Updates game state
        
        The loop continues until the game is explicitly stopped.
        """
        # Initialize game state
        self.state.initialize()
        
        # Main game loop
        while not self.state.is_game_over():
            # Update tank movements
            self.tank.move()
            
            # Handle tank firing (if needed)
            if self.tank.can_fire():
                self.projectile = self.tank.fire()
            
            # Update projectile movement if exists
            if self.projectile:
                self.projectile.move()
                
                # Check projectile interaction with environment
                self.projectile.interact()
                
                # Check if projectile has hit anything
                if self.collision.detect(self.projectile):
                    # Handle collision effects
                    self.state.update_score(10)
                    self.projectile = None  # Remove projectile after hit
                    
            # Check for any other collisions
            self.collision.detect(self.tank)
            
            # Update overall game state
            self.state.update()
            
            # Small delay to control game speed (simulated)
            # In actual implementation this might be replaced by proper timing
            pass
            
        # Finalize game
        self.state.end_game()