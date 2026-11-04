"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
the different game components like tank, projectile, collision,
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
        
        # Initialize components
        self._initialize_components()
    
    def _initialize_components(self) -> None:
        """Initialize all game components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A message indicating the game is running.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll just return a simple message
        return "Game is running"
    
    @property
    def tank(self) -> Tank:
        """Get the tank component.
        
        Returns:
            Tank: The tank instance.
        """
        if self._tank is None:
            raise RuntimeError("Tank component not initialized")
        return self._tank
    
    @property
    def projectile(self) -> Projectile:
        """Get the projectile component.
        
        Returns:
            Projectile: The projectile instance.
        """
        if self._projectile is None:
            raise RuntimeError("Projectile component not initialized")
        return self._projectile
    
    @property
    def collision(self) -> Collision:
        """Get the collision component.
        
        Returns:
            Collision: The collision instance.
        """
        if self._collision is None:
            raise RuntimeError("Collision component not initialized")
        return self._collision
    
    @property
    def state(self) -> State:
        """Get the state component.
        
        Returns:
            State: The state instance.
        """
        if self._state is None:
            raise RuntimeError("State component not initialized")
        return self._state