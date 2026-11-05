"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_can_be_imported():
    """Test that all game components can be imported successfully."""
    # This test ensures that all the modules can be imported without errors
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert hasattr(tank, '_position')
    assert hasattr(tank, '_direction')


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert hasattr(projectile, '_position')
    assert hasattr(projectile, '_velocity')


def test_collision_initialization():
    """Test that the Collision class can be initialized."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default game data."""
    state = State()
    assert state is not None
    assert hasattr(state, '_game_data')
    expected_keys = {"score", "health", "round", "game_over"}
    assert set(state._game_data.keys()) >= expected_keys


def test_game_run_method_executes():
    """Test that the Game.run() method executes without raising exceptions."""
    game = Game()
    # This test verifies that the run method doesn't throw an exception
    # It doesn't verify functional correctness, just that it runs
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_returns_boolean():
    """Test that the Collision.detect() method returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_changes_round():
    """Test that the State.update() method increments the round number."""
    state = State()
    initial_round = state._game_data["round"]
    state.update()
    assert state._game_data["round"] == initial_round + 1


def test_tank_movement_and_firing_methods_exist():
    """Test that the Tank class has the required methods."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    # Test that methods are callable
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """Test that the Projectile class has the required methods."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    # Test that methods are callable
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_game_orchestration_basic_flow():
    """Test the basic orchestration flow of the game components."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that we can call methods on each component
    # These calls should not raise exceptions
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect()
    state.update()
    
    # If we get here without exceptions, the basic flow works
    assert True