"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle and coordinates
between different game components like tanks, projectiles,
collision detection, and state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle gameplay.
    
    This class manages the game lifecycle, including initialization,
    updating game state, and handling interactions between game objects.
    """

    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of all required game components with default settings.
        """
        self.tank: Tank = Tank()
        self.projectile: Optional[Projectile] = None
        self.collision: Collision = Collision()
        self.state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Executes the game loop which includes:
        - Updating tank movements
        - Handling tank firing
        - Moving projectiles
        - Checking collisions
        - Updating game state
        
        Note: This is a simplified version that runs once for demonstration.
        In a real implementation, this would contain a proper game loop
        with timing controls and continuous execution.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile (if tank decides to)
        if self.tank.can_fire():
            self.projectile = self.tank.fire()
        
        # Move projectile (if exists)
        if self.projectile:
            self.projectile.move()
            
            # Interact with environment (e.g., check if hit something)
            self.projectile.interact()
        
        # Detect collisions
        if self.projectile:
            collision_result = self.collision.detect(self.tank, self.projectile)
            if collision_result:
                # Handle collision - for now just remove projectile
                self.projectile = None
        
        # Update game state
        self.state.update(self.tank, self.projectile)