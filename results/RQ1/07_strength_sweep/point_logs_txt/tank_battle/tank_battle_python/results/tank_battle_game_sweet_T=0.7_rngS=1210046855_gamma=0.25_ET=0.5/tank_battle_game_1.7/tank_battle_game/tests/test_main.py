"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game can be initialized and run without errors,
and that the core collision detection logic returns the expected result.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be instantiated without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be instantiated with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be instantiated with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be instantiated without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be instantiated without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_collision_detection_returns_boolean():
    """Test that the collision detection method returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_move_method_exists():
    """Test that the Tank class has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_fire_method_exists():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_move_method_exists():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interact_method_exists():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_state_update_method_exists():
    """Test that the State class has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_state_get_state_method_exists():
    """Test that the State class has a get_state method."""
    state = State()
    assert hasattr(state, 'get_state')
    assert callable(getattr(state, 'get_state'))


def test_state_set_state_method_exists():
    """Test that the State class has a set_state method."""
    state = State()
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'set_state'))


def test_game_components_are_properly_initialized():
    """Test that all game components are properly initialized within the Game class."""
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


def test_collision_detect_returns_false_by_default():
    """Test that the collision detection returns False by default (as per current implementation)."""
    collision = Collision()
    result = collision.detect()
    assert result is False


def test_state_has_correct_initial_values():
    """Test that the State class initializes with correct default values."""
    state = State()
    game_data = state.get_state()
    
    assert game_data["score"] == 0
    assert game_data["health"] == 100
    assert game_data["round"] == 1
    assert game_data["game_over"] is False


def test_state_update_does_not_raise_exception():
    """Test that the state update method does not raise an exception."""
    state = State()
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_game_run_executes_without_exception():
    """Test that the game run method executes without raising an exception."""
    game = Game()
    try:
        # We're not actually running the full game loop, just testing
        # that the method exists and doesn't immediately fail
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")