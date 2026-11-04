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
    Main game class that orchestrates the tank battle game lifecycle.
    
    This class manages the game state, coordinates between game components,
    and controls the main game loop.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Sets up the tank, projectile, collision detector, and state manager
        with their default configurations.
        """
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method executes the core game logic including:
        - Tank movement
        - Tank firing
        - Projectile movement
        - Collision detection
        - Game state updates
        """
        # Example game loop logic
        # In a real implementation, this would contain actual game loop logic
        # with proper timing and event handling
        
        # Move the tank
        self._tank.move()
        
        # Fire projectile (if applicable)
        self._projectile = self._tank.fire()
        
        # Move the projectile (if exists)
        if self._projectile:
            self._projectile.move()
            
        # Detect collisions
        if self._projectile:
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            
        # Update game state
        self._state.update()
        
    @property
    def tank(self) -> Tank:
        """
        Get the game's tank instance.
        
        Returns:
            Tank: The tank instance used in the game.
        """
        return self._tank
        
    @property
    def projectile(self) -> Optional[Projectile]:
        """
        Get the current projectile instance.
        
        Returns:
            Optional[Projectile]: The current projectile or None if not fired.
        """
        return self._projectile
        
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision: The collision detection system.
        """
        return self._collision
        
    @property
    def state(self) -> State:
        """
        Get the game state manager instance.
        
        Returns:
            State: The game state management system.
        """
        return self._state