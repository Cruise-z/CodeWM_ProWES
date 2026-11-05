"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Sets up the tank, projectile, collision detector, and state manager.
        """
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the execution of game components in the
        correct sequence to maintain proper game flow.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile from tank
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment (projectile behavior)
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()