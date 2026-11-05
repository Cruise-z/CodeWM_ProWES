"""
Game orchestration module for the tank battle game.

This module coordinates the game components including tank, projectile,
collision detection, and state management to run the main game loop.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game by managing all game components."""

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the sequence of operations in each game tick,
        including updating tank position, handling firing, moving projectiles,
        detecting collisions, and updating game state.
        """
        # Initialize game state
        self._state.update()
        
        # Handle tank movement
        self._tank.move()
        
        # Handle tank firing (if applicable)
        if self._tank.can_fire():
            self._projectile = self._tank.fire()
        
        # Move projectile if exists
        if self._projectile:
            self._projectile.move()
            
            # Interact with environment
            self._projectile.interact()
            
            # Detect collisions
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            
            # Update game state based on collision
            if collision_result:
                self._state.update()
                
            # Remove projectile if it goes out of bounds or hits something
            if not self._projectile.is_active():
                self._projectile = None
                
        # Continue game loop - this would typically be in a while loop
        # For simplicity in this basic implementation, we just do one tick
        
    @property
    def tank(self) -> Tank:
        """Get the tank instance."""
        return self._tank
        
    @property
    def projectile(self) -> Optional[Projectile]:
        """Get the current projectile instance."""
        return self._projectile
        
    @property
    def collision(self) -> Collision:
        """Get the collision detector instance."""
        return self._collision
        
    @property
    def state(self) -> State:
        """Get the game state manager instance."""
        return self._state