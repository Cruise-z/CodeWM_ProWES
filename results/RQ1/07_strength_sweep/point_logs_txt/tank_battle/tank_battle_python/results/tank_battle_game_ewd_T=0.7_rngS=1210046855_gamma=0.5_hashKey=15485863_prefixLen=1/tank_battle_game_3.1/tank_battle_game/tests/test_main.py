"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None


def test_tank_initialization():
    """Test that the Tank class can be initialized properly."""
    tank = Tank()
    
    # Verify initial state
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._health == 100
    assert tank._can_fire_flag is True


def test_projectile_initialization():
    """Test that the Projectile class can be initialized properly."""
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial state
    assert projectile._x == 10.0
    assert projectile._y == 20.0
    assert projectile._speed == 5.0
    assert projectile._active is True


def test_collision_detection():
    """Test the collision detection logic."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Test collision detection when projectile is close to tank
    result = collision.detect(tank, projectile)
    assert result is True  # Should collide based on our simplified logic


def test_state_management():
    """Test the state management functionality."""
    state = State()
    
    # Verify initial state
    assert state._game_over is False
    assert state._score == 0
    
    # Create a tank and projectile for testing
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Update state
    state.update(tank, projectile)
    
    # Verify state was updated correctly
    assert state._game_over is False  # Tank health is still 100
    assert state._score == 0  # No projectile was deactivated yet


def test_game_run_integration():
    """Test that the game can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        # We're not actually running the full game loop here,
        # just checking that the methods can be called
        game._tank.move()
        game._tank.fire()
        game._collision.detect(game._tank, game._projectile)
        game._state.update(game._tank, game._projectile)
        assert True  # If we reach here, no exceptions were raised
    except Exception as e:
        pytest.fail(f"Game integration test failed with exception: {e}")