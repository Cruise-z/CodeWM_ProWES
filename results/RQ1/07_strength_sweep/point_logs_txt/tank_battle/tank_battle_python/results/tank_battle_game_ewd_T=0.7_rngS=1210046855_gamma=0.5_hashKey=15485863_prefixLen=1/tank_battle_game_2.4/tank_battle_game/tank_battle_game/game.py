"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle and coordinates
between different game components like tanks, projectiles,
collision detection, and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of all required game components with default values.
        """
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the execution of game components
        in the correct sequence for each game tick.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile (if applicable)
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()