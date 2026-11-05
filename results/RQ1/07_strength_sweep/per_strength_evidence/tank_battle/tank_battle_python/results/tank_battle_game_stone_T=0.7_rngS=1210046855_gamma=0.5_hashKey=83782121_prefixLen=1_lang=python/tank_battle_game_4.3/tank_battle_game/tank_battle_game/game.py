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
        self._tank: Optional[Tank] = None
        self._projectile: Optional[Projectile] = None
        self._collision: Optional[Collision] = None
        self._state: Optional[State] = None
        
        # Initialize game components
        self._initialize_components()
        
    def _initialize_components(self) -> None:
        """Initialize all game components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
        
    def run(self) -> None:
        """Run the main game loop."""
        # In a real implementation, this would contain the actual game loop
        # For now, we'll just demonstrate the orchestration
        if self._tank is None or self._projectile is None or \
           self._collision is None or self._state is None:
            raise RuntimeError("Game components not initialized properly")
            
        # Example orchestration - in reality these would be called in a loop
        # with actual game logic
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()
        
    def get_tank(self) -> Tank:
        """Get the tank component.
        
        Returns:
            Tank: The tank component.
        """
        if self._tank is None:
            raise RuntimeError("Tank component not initialized")
        return self._tank
        
    def get_projectile(self) -> Projectile:
        """Get the projectile component.
        
        Returns:
            Projectile: The projectile component.
        """
        if self._projectile is None:
            raise RuntimeError("Projectile component not initialized")
        return self._projectile
        
    def get_collision(self) -> Collision:
        """Get the collision component.
        
        Returns:
            Collision: The collision component.
        """
        if self._collision is None:
            raise RuntimeError("Collision component not initialized")
        return self._collision
        
    def get_state(self) -> State:
        """Get the state component.
        
        Returns:
            State: The state component.
        """
        if self._state is None:
            raise RuntimeError("State component not initialized")
        return self._state