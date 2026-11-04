"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    collision = Collision()
    
    # Test case 1: Collision should occur when objects are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test case 2: No collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_update_basic():
    """Test basic game state updates."""
    state = State()
    
    # Initial state check
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update with collision
    state.update(collision_detected=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["round"] == 2  # Should advance round
    
    # Reset state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method_exists():
    """Test that the Game.run() method exists and can be called."""
    game = Game()
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, method exists and runs without error
    except Exception:
        pytest.fail("Game.run() method should exist and not raise exceptions")


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports should not raise ImportError
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify we can create instances
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # All should be valid instances
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)