"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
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
    """Test that the Game class contains all required components."""
    game = Game()
    
    # Check that the game has the expected components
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
    """Test that the Tank class has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_firing():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interaction():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update():
    """Test that the State class has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game and calling run method."""
    # This test verifies that the main components can be wired together
    # and that the game can be instantiated and run without exceptions
    game = Game()
    
    # Verify that we can call the run method without exceptions
    # Note: This doesn't actually execute game logic, just verifies method existence
    try:
        game.run()
        # If we reach here, the method exists and doesn't raise an exception
        assert True
    except Exception as e:
        # If an exception occurs, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_core_rule_collision_detection_returns_boolean():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    
    # Call detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)