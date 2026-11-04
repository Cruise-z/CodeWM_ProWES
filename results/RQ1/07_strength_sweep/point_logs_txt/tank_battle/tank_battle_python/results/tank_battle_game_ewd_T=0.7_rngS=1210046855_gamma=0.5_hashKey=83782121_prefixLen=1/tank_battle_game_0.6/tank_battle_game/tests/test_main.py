"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Verify that the tank has a move method
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Verify that the tank has a fire method
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Verify that the projectile has a move method
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Verify that the projectile has an interact method
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Verify that the collision detector has a detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Verify that the state manager has an update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_runtime_wiring():
    """Test basic runtime wiring by running the game initialization."""
    # This test ensures that all imports work correctly and the basic
    # structure of the game can be created without errors
    try:
        game = Game()
        assert game is not None
        assert isinstance(game, Game)
    except Exception as e:
        pytest.fail(f"Failed to initialize game: {e}")


def test_core_rule_collision_detection_returns_bool():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    
    # The detect method should always return a boolean
    result = collision.detect()
    assert isinstance(result, bool)