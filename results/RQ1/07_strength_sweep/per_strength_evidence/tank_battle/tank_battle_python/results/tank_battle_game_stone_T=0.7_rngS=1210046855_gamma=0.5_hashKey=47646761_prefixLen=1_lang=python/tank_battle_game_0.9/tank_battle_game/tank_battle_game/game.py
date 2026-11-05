"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game lifecycle.
    
    This class manages the game state, coordinates interactions between
    game entities, and controls the main game loop.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of all required game components with default values.
        """
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()
    
    def run(self) -> str:
        """
        Run the main game loop.
        
        Executes the game lifecycle by coordinating between all game components.
        This method simulates a basic game cycle.
        
        Returns:
            str: A message indicating the game execution status.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile from tank
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()
        
        return "Game cycle completed successfully"