"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates all game components.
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
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow by calling the necessary
        methods on game components in the correct order.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile if tank is ready
        if self.tank.can_fire():
            self.projectile = self.tank.fire()
        
        # Move projectile if it exists
        if self.projectile:
            self.projectile.move()
            
            # Interact with environment (e.g., hit walls)
            self.projectile.interact()
            
            # Check for collisions
            if self.collision.detect(self.projectile, self.tank):
                # Handle collision
                self.state.update("hit")
                
                # Reset projectile
                self.projectile = None
        
        # Update game state
        self.state.update("tick")