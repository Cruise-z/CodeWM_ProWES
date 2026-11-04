"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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


def test_tank_movement():
    """Test that the Tank class can perform movement."""
    tank = Tank()
    
    # Verify initial state
    assert tank._position == (0.0, 0.0)
    assert tank._is_firing is False
    
    # Test movement (should not change position in current implementation)
    tank.move()
    assert tank._position == (0.0, 0.0)


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Verify initial state
    assert tank._is_firing is False
    
    # Test firing
    tank.fire()
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)
    assert projectile._is_active is False
    
    # Test movement (should not change position in current implementation)
    projectile.move()
    assert projectile._position == (0.0, 0.0)


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Verify initial state
    assert collision._collision_threshold == 1.0
    
    # Test collision detection (should return False in current implementation)
    result = collision.detect()
    assert result is False


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Verify initial state
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'is_game_over': False
    }
    assert state._game_state == expected_state
    
    # Test state update
    state.update()
    assert state._game_state == expected_state


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")