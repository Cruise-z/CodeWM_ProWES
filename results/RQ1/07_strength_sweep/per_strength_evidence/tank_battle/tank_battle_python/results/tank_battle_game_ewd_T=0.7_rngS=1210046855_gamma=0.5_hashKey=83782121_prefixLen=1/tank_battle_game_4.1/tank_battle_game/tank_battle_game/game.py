"""
Game orchestration module for the tank battle game.

This module coordinates the various game components including tanks,
projectiles, collision detection, and game state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the main game loop and coordinates all game components."""
    
    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank: Optional[Tank] = None
        self._projectile: Optional[Projectile] = None
        self._collision: Optional[Collision] = None
        self._state: Optional[State] = None
        
        # Initialize components
        self._initialize_components()
    
    def _initialize_components(self) -> None:
        """Initialize all game components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """Execute the main game loop."""
        # In a real implementation, this would contain the actual game loop logic
        # For now, we'll just demonstrate the orchestration flow
        
        # Move the tank
        if self._tank:
            self._tank.move()
        
        # Fire projectile (if applicable)
        if self._tank and self._projectile:
            self._tank.fire(self._projectile)
        
        # Move projectile
        if self._projectile:
            self._projectile.move()
        
        # Check for collisions
        if self._projectile and self._tank and self._collision:
            self._collision.detect(self._projectile, self._tank)
        
        # Update game state
        if self._state:
            self._state.update()