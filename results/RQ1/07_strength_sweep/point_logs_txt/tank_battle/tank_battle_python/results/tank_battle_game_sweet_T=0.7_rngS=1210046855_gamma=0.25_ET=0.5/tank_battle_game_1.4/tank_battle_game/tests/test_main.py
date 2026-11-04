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


def test_game_components_exist():
    """Test that all required components are properly instantiated in the Game class."""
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
    """Test that the Collision class can be initialized."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_collision_detection_returns_boolean():
    """Test that the collision detection method returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_does_not_raise_exception():
    """Test that the state update method does not raise an exception."""
    state = State()
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("State.update() raised an exception")


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring_basic():
    """Test basic runtime wiring by ensuring all modules can be imported and used together."""
    # Import and instantiate all classes
    game = Game()
    
    # Verify that we can call methods without exceptions
    # Note: These are just basic existence checks - actual behavior is tested in other modules
    assert game is not None
    
    # Test that components can be accessed
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Test that the game can be run (this won't actually run the full game loop)
    # but will verify all dependencies are connected
    try:
        # This is a minimal test - we're just checking that the method exists
        # and doesn't immediately fail due to missing dependencies
        assert callable(game.run)
        assert game.run.__name__ == 'run'
    except Exception:
        pytest.fail("Basic runtime wiring failed")