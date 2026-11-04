"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can perform movement."""
    tank = Tank()
    
    # Since move() is a placeholder, we just verify it doesn't raise an exception
    try:
        tank.move()
        assert True  # If no exception, test passes
    except Exception:
        pytest.fail("Tank.move() raised an exception")


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Test firing returns expected value
    result = tank.fire()
    assert result is True
    
    # Test that firing state is updated
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move projectile
    projectile.move()
    
    # Since velocity is 0, position should remain the same
    assert projectile._x == initial_x
    assert projectile._y == initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test that detect() returns expected type (None for now)
    result = collision.detect()
    assert result is None


def test_state_update():
    """Test that the State class can update based on collision results."""
    state = State()
    
    # Test update with None collision result (no change expected)
    state.update(None)
    assert state._score == 0
    assert state._game_over is False
    assert state._winner is None


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # This test ensures that all modules can be imported and connected properly
    game = Game()
    
    # Verify that all components are accessible
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that methods exist and are callable
    assert callable(getattr(game, 'run', None))
    assert callable(getattr(game.tank, 'move', None))
    assert callable(getattr(game.tank, 'fire', None))
    assert callable(getattr(game.projectile, 'move', None))
    assert callable(getattr(game.projectile, 'interact', None))
    assert callable(getattr(game.collision, 'detect', None))
    assert callable(getattr(game.state, 'update', None))