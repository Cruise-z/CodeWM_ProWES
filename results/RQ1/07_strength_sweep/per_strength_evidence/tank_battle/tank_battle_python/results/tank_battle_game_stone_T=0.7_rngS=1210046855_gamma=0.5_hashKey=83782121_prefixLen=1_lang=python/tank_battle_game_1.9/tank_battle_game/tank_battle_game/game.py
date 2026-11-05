"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tank, projectile, collision detection,
and state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle game."""
    
    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
        
    def run(self) -> None:
        """Run the main game loop."""
        # Initialize game state
        self._state.initialize()
        
        # Main game loop
        while not self._state.is_game_over():
            # Process tank movement and firing
            self._tank.move()
            
            # Handle firing if needed
            if self._tank.should_fire():
                self._projectile = self._tank.fire()
            
            # Move projectile if exists
            if self._projectile:
                self._projectile.move()
                
                # Check for collisions
                if self._collision.detect(self._projectile, self._tank):
                    self._projectile.interact()
                    
                    # Update game state
                    self._state.update()
                    
                    # Remove projectile after interaction
                    self._projectile = None
                    
        # Game over - finalize state
        self._state.finalize()