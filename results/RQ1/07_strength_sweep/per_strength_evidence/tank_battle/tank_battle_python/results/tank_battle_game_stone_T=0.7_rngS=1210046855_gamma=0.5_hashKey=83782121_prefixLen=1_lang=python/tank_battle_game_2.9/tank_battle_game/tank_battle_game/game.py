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
        self._tank: Optional[Tank] = None
        self._projectile: Optional[Projectile] = None
        self._collision: Optional[Collision] = None
        self._state: Optional[State] = None
        
        # Initialize game components
        self._initialize_components()
    
    def _initialize_components(self) -> None:
        """Initialize all game components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """Run the main game loop."""
        # Simple game loop - in a real implementation this would be more complex
        # and handle input, rendering, timing, etc.
        print("Starting tank battle game...")
        
        # Example sequence of game actions
        if self._tank:
            self._tank.move()
            self._tank.fire()
        
        if self._projectile:
            self._projectile.move()
            self._projectile.interact()
        
        if self._collision:
            self._collision.detect()
        
        if self._state:
            self._state.update()
        
        print("Game loop completed.")