"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_attributes():
    """Test that the Tank class has correct default attributes."""
    tank = Tank()
    
    # Verify default tank attributes
    assert tank.position_x == 0.0
    assert tank.position_y == 0.0
    assert tank.direction == 0.0
    assert tank.health == 100


def test_projectile_attributes():
    """Test that the Projectile class has correct default attributes."""
    projectile = Projectile()
    
    # Verify default projectile attributes
    assert projectile.position_x == 0.0
    assert projectile.position_y == 0.0
    assert projectile.velocity_x == 0.0
    assert projectile.velocity_y == 0.0
    assert projectile.active is False


def test_collision_detection():
    """Test that the Collision class can be instantiated and has basic functionality."""
    collision = Collision()
    
    # Verify collision detection returns expected type
    result = collision.detect()
    assert result is False or result is None


def test_state_management():
    """Test that the State class has correct default attributes."""
    state = State()
    
    # Verify default state attributes
    assert state.score == 0
    assert state.game_over is False
    assert state.winner is None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game instance and calling run method."""
    # This test ensures that the basic runtime setup works
    game = Game()
    
    # Verify we can call run without exceptions
    # Note: Since run() contains placeholder implementations,
    # we're just testing that it doesn't raise an exception
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")