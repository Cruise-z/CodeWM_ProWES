"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, including initializing
game components and running the main game loop.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates all game components.
    
    This class manages the game state, tank, projectiles, collision detection,
    and game logic updates.
    """
    
    def __init__(self) -> None:
        """Initialize the game with all required components."""
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method executes the core game loop which handles:
        - Tank movement
        - Tank firing
        - Projectile movement
        - Collision detection
        - Game state updates
        """
        # Initialize game state
        self._state.update()
        
        # Game loop
        while True:
            # Move the tank
            self._tank.move()
            
            # Fire projectile (if tank is ready)
            if self._tank.can_fire():
                self._projectile = self._tank.fire()
            
            # Move projectile (if exists)
            if self._projectile:
                self._projectile.move()
                
                # Check for collisions
                if self._collision.detect(self._projectile):
                    self._projectile.interact()
                    
            # Update game state
            self._state.update()
            
            # Break condition (for testing purposes)
            # In a real implementation, this would be based on game conditions
            break