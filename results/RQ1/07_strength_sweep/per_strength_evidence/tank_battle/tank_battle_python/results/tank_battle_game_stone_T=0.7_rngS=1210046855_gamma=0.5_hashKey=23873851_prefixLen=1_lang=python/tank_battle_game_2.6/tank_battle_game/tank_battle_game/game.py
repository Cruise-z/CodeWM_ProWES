"""Game orchestration module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the game lifecycle and interactions between components."""

    def __init__(
        self,
        tank: Optional[Tank] = None,
        projectile: Optional[Projectile] = None,
        collision: Optional[Collision] = None,
        state: Optional[State] = None,
    ) -> None:
        """Initialize the game with optional components.

        Args:
            tank: The tank entity. Defaults to a new Tank instance.
            projectile: The projectile entity. Defaults to a new Projectile instance.
            collision: The collision detection system. Defaults to a new Collision instance.
            state: The game state manager. Defaults to a new State instance.
        """
        self._tank = tank or Tank()
        self._projectile = projectile or Projectile()
        self._collision = collision or Collision()
        self._state = state or State()

    def run(self) -> None:
        """Run the main game loop."""
        # Initialize game state
        self._state.initialize()
        
        # Main game loop
        while not self._state.is_game_over():
            # Handle tank movement and firing
            self._tank.move()
            self._tank.fire()
            
            # Update projectile position and interactions
            self._projectile.move()
            self._projectile.interact()
            
            # Detect collisions
            self._collision.detect(
                self._tank.get_position(),
                self._projectile.get_position()
            )
            
            # Update game state
            self._state.update(
                self._tank.get_position(),
                self._projectile.get_position()
            )
            
            # Check if game should continue
            if self._state.is_game_over():
                break