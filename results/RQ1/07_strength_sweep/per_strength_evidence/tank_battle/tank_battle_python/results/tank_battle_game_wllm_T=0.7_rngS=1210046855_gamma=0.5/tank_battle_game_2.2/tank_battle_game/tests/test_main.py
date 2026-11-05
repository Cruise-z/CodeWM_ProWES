"""
Protocol test for the tank battle game.

This module contains the automated test for the core functionality
of the tank battle game, ensuring that the basic runtime wiring
and one small core rule work correctly.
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
    
    # Verify that all required components are initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Initially, tank should have default position
    assert tank._x_position == 0.0
    assert tank._y_position == 0.0
    
    # Move the tank
    tank.move()
    
    # Movement logic is currently a placeholder, so positions should remain the same
    assert tank._x_position == 0.0
    assert tank._y_position == 0.0


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Initially, tank should not be firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Tank should now be firing
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Initially, projectile should have default position and velocity
    assert projectile._x_position == 0.0
    assert projectile._y_position == 0.0
    assert projectile._x_velocity == 0.0
    assert projectile._y_velocity == 0.0
    
    # Set some initial velocity
    projectile._x_velocity = 1.0
    projectile._y_velocity = 1.0
    
    # Move the projectile
    projectile.move()
    
    # Position should have updated based on velocity
    assert projectile._x_position == 1.0
    assert projectile._y_position == 1.0


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Collision detection returns a boolean, so we test that it returns a bool
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_management():
    """Test that the State class can manage game state."""
    state = State()
    
    # Test getting initial state values
    assert state.get_score() == 0
    assert state.get_game_over() is False
    assert state.get_tank_health() == 100
    assert state.get_enemy_health() == 100
    
    # Test setting new values
    state.set_score(100)
    state.set_game_over(True)
    state.set_tank_health(50)
    state.set_enemy_health(75)
    
    # Test that values were updated correctly
    assert state.get_score() == 100
    assert state.get_game_over() is True
    assert state.get_tank_health() == 50
    assert state.get_enemy_health() == 75


def test_game_run():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This test ensures that the game loop can execute without throwing exceptions
    # It doesn't verify specific behaviors since those are placeholders
    try:
        game.run()
        # If we reach here, no exception was raised
        assert True
    except Exception as e:
        # If an exception occurred, fail the test with the exception info
        pytest.fail(f"Game.run() raised an exception: {e}")