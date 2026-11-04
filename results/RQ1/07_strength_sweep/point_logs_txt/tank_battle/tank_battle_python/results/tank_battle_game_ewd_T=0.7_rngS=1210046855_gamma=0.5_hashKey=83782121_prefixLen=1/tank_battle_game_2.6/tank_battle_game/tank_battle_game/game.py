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
        running = True
        while running:
            # Handle tank movement
            self._tank.move()
            
            # Handle tank firing
            if self._tank.can_fire():
                self._projectile = self._tank.fire()
            
            # Handle projectile movement
            if self._projectile:
                self._projectile.move()
                
                # Check for collisions
                if self._collision.detect(self._projectile, self._tank):
                    # Handle collision
                    self._state.update_collision()
                    
                    # Remove projectile after collision
                    self._projectile = None
                    
            # Update game state
            self._state.update()
            
            # Check if game should continue
            if self._state.is_game_over():
                running = False
                
        # Finalize game
        self._state.finalize()