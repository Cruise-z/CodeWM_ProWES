"""Game orchestration module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the game lifecycle by managing tanks, projectiles, 
    collision detection, and state updates.
    """

    def __init__(
        self,
        tank: Optional[Tank] = None,
        projectile: Optional[Projectile] = None,
        collision: Optional[Collision] = None,
        state: Optional[State] = None
    ) -> None:
        """Initialize the game with optional components.
        
        Args:
            tank: An instance of Tank entity. Defaults to a new Tank.
            projectile: An instance of Projectile entity. Defaults to a new Projectile.
            collision: An instance of Collision handler. Defaults to a new Collision.
            state: An instance of State updater. Defaults to a new State.
        """
        self._tank = tank or Tank()
        self._projectile = projectile or Projectile()
        self._collision = collision or Collision()
        self._state = state or State()

    def run(self) -> None:
        """Execute the main game loop.
        
        This method orchestrates the sequence of operations required to run 
        the tank battle game, including tank movement, firing, projectile 
        movement, collision detection, and state updates.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile from tank
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Interact with environment
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()