"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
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
    verifying that all modules can be imported and their classes can be instantiated.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of game components
    game = Game()
    assert game is not None
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_core_collision_rule():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection logic works correctly
    by creating a scenario where a projectile should collide with a tank.
    """
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at the same position (should collide)
    projectile = Projectile(0.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test with a projectile that is far away (should not collide)
    projectile_far = Projectile(5.0, 5.0)
    result = collision.detect(tank, projectile_far)
    assert result is False
    
    # Test with a projectile within collision threshold
    projectile_near = Projectile(0.5, 0.5)
    result = collision.detect(tank, projectile_near)
    assert result is True


def test_game_state_update():
    """
    Test that game state updates correctly after a collision.
    
    This test verifies that the state management logic works as expected
    by simulating a collision and checking the resulting state.
    """
    # Create game components
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["lives"] == 3
    assert initial_state["game_over"] is False
    assert initial_state["won"] is False
    
    # Update state (simulating a collision)
    state.update()
    
    # Verify updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["lives"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["won"] is False
    
    # Continue updating to trigger game over
    state.update()
    state.update()
    
    final_state = state.get_state()
    assert final_state["lives"] == 0
    assert final_state["game_over"] is True
    assert final_state["won"] is False


def test_tank_movement_and_firing():
    """
    Test tank movement and firing functionality.
    
    This test verifies that the tank can move and fire projectiles correctly.
    """
    # Create a tank
    tank = Tank()
    
    # Verify initial position
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.can_fire() is True
    
    # Move the tank
    tank.move()
    assert tank.x == 1.0
    assert tank.y == 1.0
    
    # Fire a projectile
    projectile = tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 1.0  # Tank's position after moving
    assert projectile.y == 1.0
    
    # Verify tank can't fire again immediately
    assert tank.can_fire() is False
    
    # Fire again (should return None)
    projectile2 = tank.fire()
    assert projectile2 is None


def test_projectile_movement():
    """
    Test projectile movement functionality.
    
    This test verifies that projectiles move correctly through the game world.
    """
    # Create a projectile at position (0, 0)
    projectile = Projectile(0.0, 0.0)
    
    # Verify initial position
    pos = projectile.get_position()
    assert pos[0] == 0.0
    assert pos[1] == 0.0
    
    # Move the projectile
    projectile.move()
    
    # Verify new position
    pos = projectile.get_position()
    assert pos[0] == 1.0
    assert pos[1] == 1.0
    
    # Move again
    projectile.move()
    
    # Verify final position
    pos = projectile.get_position()
    assert pos[0] == 2.0
    assert pos[1] == 2.0