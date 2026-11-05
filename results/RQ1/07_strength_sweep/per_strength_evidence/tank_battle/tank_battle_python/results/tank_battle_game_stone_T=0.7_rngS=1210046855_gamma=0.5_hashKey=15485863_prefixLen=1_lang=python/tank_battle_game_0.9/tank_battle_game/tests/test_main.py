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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_returns_string():
    """Test that the Game.run() method returns a string."""
    game = Game()
    result = game.run()
    
    # Verify that run() returns a string as expected
    assert isinstance(result, str)
    assert result == "Game is running"


def test_tank_initialization():
    """Test that the Tank class can be initialized correctly."""
    tank = Tank()
    
    # Verify default values
    assert tank.position_x == 0.0
    assert tank.position_y == 0.0
    assert tank.direction == 0.0
    assert tank.health == 100


def test_projectile_initialization():
    """Test that the Projectile class can be initialized correctly."""
    projectile = Projectile()
    
    # Verify default values
    assert projectile.position_x == 0.0
    assert projectile.position_y == 0.0
    assert projectile.velocity_x == 0.0
    assert projectile.velocity_y == 0.0
    assert projectile.active is False


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    # Collision class has no state to verify in this simple implementation
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized correctly."""
    state = State()
    
    # Verify default values
    assert state.score == 0
    assert state.round_number == 1
    assert state.game_over is False
    assert state.winner == ""


def test_collision_detection_returns_bool():
    """Test that the Collision.detect() method returns a boolean."""
    collision = Collision()
    result = collision.detect()
    
    # Verify that detect() returns a boolean as expected
    assert isinstance(result, bool)


def test_state_update_executes_without_error():
    """Test that the State.update() method executes without raising an exception."""
    state = State()
    
    # This should not raise any exceptions
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("State.update() raised an exception")


def test_game_integration():
    """Test integration between Game components."""
    game = Game()
    
    # Verify that all components are properly linked
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that calling run doesn't raise an exception
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")