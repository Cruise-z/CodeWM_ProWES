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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can perform movement."""
    tank = Tank()
    # Since move() currently just prints, we verify it exists and is callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_firing():
    """Test that the Tank class can perform firing."""
    tank = Tank()
    # Since fire() currently just prints, we verify it exists and is callable
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test that the Projectile class can perform movement."""
    projectile = Projectile()
    # Since move() currently just prints, we verify it exists and is callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interaction():
    """Test that the Projectile class can handle interactions."""
    projectile = Projectile()
    # Since interact() currently just prints, we verify it exists and is callable
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that the Collision class can perform detection."""
    collision = Collision()
    # Since detect() currently just returns False, we verify it exists and is callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_updates():
    """Test that the State class can perform updates."""
    state = State()
    # Since update() currently just prints, we verify it exists and is callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring_basic():
    """Test basic runtime wiring by running the game's run method."""
    game = Game()
    # This test verifies that the basic structure allows calling the run method
    # without throwing an exception. The actual implementation details are tested
    # in other more specific tests.
    try:
        game.run()
        assert True  # If we reach here, no exception was thrown
    except Exception:
        pytest.fail("Game.run() should not raise an exception during basic wiring test")


def test_core_rule_collision_detection_returns_bool():
    """Test that the collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)