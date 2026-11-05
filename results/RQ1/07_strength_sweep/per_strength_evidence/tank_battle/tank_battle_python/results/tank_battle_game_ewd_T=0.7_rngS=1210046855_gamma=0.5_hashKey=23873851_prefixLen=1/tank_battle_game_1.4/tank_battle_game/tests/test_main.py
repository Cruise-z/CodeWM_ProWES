"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the project protocol.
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
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_update_basic():
    """Test basic game state update functionality."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    
    # Update state with collision
    state.update(collision_detected=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Update state with projectile destruction
    state.update(projectile_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["round_number"] == 2
    
    # Check game over condition
    state.reset()
    for _ in range(5):
        state.update(projectile_destroyed=True)
    final_state = state.get_state()
    assert final_state["game_over"] is True


def test_game_run_method_exists():
    """Test that Game.run() method exists and can be called."""
    game = Game()
    
    # This should not raise an exception
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() method raised an exception")


def test_runtime_wiring():
    """Test basic runtime wiring - ensuring modules can be imported and used together."""
    # Import and create instances of all modules
    game = Game()
    tank = Tank(1.0, 2.0)
    projectile = Projectile(3.0, 4.0)
    collision = Collision()
    state = State(100, 2, False)
    
    # Verify they are all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify specific values
    assert tank._x == 1.0
    assert tank._y == 2.0
    assert projectile._x == 3.0
    assert projectile._y == 4.0
    assert state._score == 100
    assert state._round_number == 2
    assert state._game_over is False