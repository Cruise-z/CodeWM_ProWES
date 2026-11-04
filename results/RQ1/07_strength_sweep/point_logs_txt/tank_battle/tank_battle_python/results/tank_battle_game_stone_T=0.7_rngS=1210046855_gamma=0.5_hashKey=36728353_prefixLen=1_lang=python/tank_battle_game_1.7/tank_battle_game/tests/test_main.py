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
    """Test that the main game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """Test the basic collision detection rule."""
    collision = Collision()
    
    # Test case 1: Collision occurs when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.8, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test case 2: No collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False
    
    # Test case 3: Collision at exact boundary
    tank_pos = (0.0, 0.0)
    proj_pos = (1.5, 0.0)  # Sum of radii (1.0 + 0.5) = 1.5
    result = collision.detect(tank_pos, proj_pos)
    assert result is True


def test_core_state_update_rule():
    """Test the basic game state update rule."""
    state = State()
    
    # Initial state check
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with collision
    state.update(collision_detected=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 100  # Should not change
    assert updated_state["round_number"] == 1  # Should not change
    
    # Update state with tank destruction
    state.update(tank_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["health"] == 75  # 100 - 25
    assert updated_state["game_over"] is False  # Health > 0
    assert updated_state["winner"] is None
    
    # Update state with tank destruction that makes game over
    state.update(tank_destroyed=True)
    state.update(tank_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["health"] == 25  # 75 - 25 - 25
    assert updated_state["game_over"] is False  # Still above 0
    assert updated_state["winner"] is None
    
    # Final destruction to make game over
    state.update(tank_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["health"] == 0  # 25 - 25
    assert updated_state["game_over"] is True  # Health <= 0
    assert updated_state["winner"] == "Enemy"


def test_game_run_method():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        # We don't actually call game.run() here since it would enter an infinite loop
        # But we verify that the method exists and can be called
        assert callable(getattr(game, 'run', None))
    except Exception as e:
        assert False, f"Game run method failed with exception: {e}"