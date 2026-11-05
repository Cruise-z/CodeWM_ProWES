"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, including initializing
game components, running the game loop, and managing interactions
between game entities.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game by managing game entities and their interactions."""
    
    def __init__(self) -> None:
        """Initialize the game with default entities and systems."""
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the game flow by calling the appropriate
        methods on game entities and systems in the correct order.
        """
        # Move the tank
        self.tank.move()
        
        # Fire a projectile
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with the environment
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()