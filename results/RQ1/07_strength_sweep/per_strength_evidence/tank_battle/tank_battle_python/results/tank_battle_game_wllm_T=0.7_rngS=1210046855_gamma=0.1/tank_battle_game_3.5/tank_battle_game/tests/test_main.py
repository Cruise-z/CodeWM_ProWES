"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all modules can be imported and that the core classes
    can be instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that components can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify that components are properly initialized
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)


def test_core_collision_rule():
    """
    Test the core collision detection rule.
    
    This test verifies that the collision detection logic works correctly
    with a simple scenario where a projectile and tank are close enough
    to trigger a collision.
    """
    # Create instances of game components
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    
    # Move tank and projectile to positions that should collide
    tank.x = 1.0
    tank.y = 1.0
    projectile.x = 1.0
    projectile.y = 1.0
    
    # Verify collision detection returns True when entities are close
    assert collision.detect(tank, projectile) is True
    
    # Move projectile further away to verify no collision
    projectile.x = 2.0
    projectile.y = 2.0
    
    # Verify collision detection returns False when entities are far apart
    assert collision.detect(tank, projectile) is False


def test_game_state_update():
    """
    Test that the game state updates correctly after a collision.
    
    This test verifies that the state management logic correctly
    modifies the game state variables when the update method is called.
    """
    # Create instances of game components
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["lives"] == 3
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["won"] is False
    
    # Update state (simulating a collision)
    state.update()
    
    # Verify state has been updated correctly
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["lives"] == 2
    assert updated_state["level"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["won"] is False


def test_tank_firing_and_projectile_creation():
    """
    Test that the tank can fire a projectile and that it's created correctly.
    
    This test verifies that the tank's firing mechanism works correctly
    and that projectiles are created with the proper initial positions.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify tank can initially fire
    assert tank.can_fire() is True
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created and tank can't fire again immediately
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.can_fire() is False
    
    # Verify projectile has correct initial position
    pos = projectile.get_position()
    assert pos[0] == 0.0
    assert pos[1] == 0.0
    
    # Fire another projectile (should return None since tank can't fire)
    second_projectile = tank.fire()
    assert second_projectile is None


def test_tank_movement():
    """
    Test that the tank moves correctly.
    
    This test verifies that the tank's movement logic correctly
    updates the tank's position.
    """
    # Create a tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y + 1.0


def test_projectile_movement():
    """
    Test that the projectile moves correctly.
    
    This test verifies that the projectile's movement logic correctly
    updates the projectile's position based on its velocity.
    """
    # Create a projectile instance
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed according to velocity
    assert projectile.x == initial_x + projectile.velocity_x
    assert projectile.y == initial_y + projectile.velocity_y