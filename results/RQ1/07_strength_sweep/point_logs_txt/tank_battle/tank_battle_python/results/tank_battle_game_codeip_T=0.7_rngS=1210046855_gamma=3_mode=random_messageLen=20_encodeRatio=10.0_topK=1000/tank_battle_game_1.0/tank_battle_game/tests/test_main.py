"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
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
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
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


def test_tank_movement():
    """Test that Tank has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_firing():
    """Test that Tank has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test that Projectile has a move method."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interaction():
    """Test that Projectile has an interact method."""
    projectile = Projectile()
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that Collision has a detect method."""
    collision = Collision()
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update():
    """Test that State has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_state_get_and_set():
    """Test that State has get_state and set_state methods."""
    state = State()
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))


def test_game_run_method_exists():
    """Test that Game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_core_rule_collision_returns_boolean():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_update_does_not_raise():
    """Test that state update does not raise an exception."""
    state = State()
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("State.update() raised an exception")


def test_runtime_wiring_basic():
    """Test basic runtime wiring by creating a complete game instance."""
    # This test ensures that all components can be imported and instantiated
    # as expected, verifying the basic runtime wiring
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the run method can be called (even if it doesn't do much yet)
    # This validates the wiring of the main game loop
    try:
        # We don't actually run the game, just verify the method exists
        # and is callable
        assert callable(game.run)
    except Exception:
        pytest.fail("Game.run() could not be called or is not callable")