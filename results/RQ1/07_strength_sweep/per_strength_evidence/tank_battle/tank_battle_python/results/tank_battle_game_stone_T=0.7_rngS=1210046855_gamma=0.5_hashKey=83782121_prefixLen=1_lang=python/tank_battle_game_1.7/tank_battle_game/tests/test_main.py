"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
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
    """Test that the Tank class can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x_position == initial_x + 1.0
    assert tank._y_position == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank class can fire correctly."""
    tank = Tank()
    
    # Verify initial firing state
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Verify firing state changed
    assert tank._is_firing is True


def test_projectile_activation():
    """Test that the Projectile class can be activated correctly."""
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._is_active is False
    assert projectile._x_position == 0.0
    assert projectile._y_position == 0.0
    assert projectile._x_velocity == 0.0
    assert projectile._y_velocity == 0.0
    
    # Activate the projectile
    projectile.activate(10.0, 20.0, 5.0, 3.0)
    
    # Verify activation worked
    assert projectile._is_active is True
    assert projectile._x_position == 10.0
    assert projectile._y_position == 20.0
    assert projectile._x_velocity == 5.0
    assert projectile._y_velocity == 3.0


def test_projectile_deactivation():
    """Test that the Projectile class can be deactivated correctly."""
    projectile = Projectile()
    
    # Activate first
    projectile.activate(10.0, 20.0, 5.0, 3.0)
    assert projectile._is_active is True
    
    # Deactivate
    projectile.deactivate()
    
    # Verify deactivation worked
    assert projectile._is_active is False


def test_projectile_is_active():
    """Test the is_active method of Projectile."""
    projectile = Projectile()
    
    # Initially inactive
    assert projectile.is_active() is False
    
    # Activate
    projectile.activate(10.0, 20.0, 5.0, 3.0)
    assert projectile.is_active() is True
    
    # Deactivate
    projectile.deactivate()
    assert projectile.is_active() is False


def test_projectile_get_position():
    """Test the get_position method of Projectile."""
    projectile = Projectile()
    
    # Activate with specific position
    projectile.activate(15.0, 25.0, 5.0, 3.0)
    
    # Get position
    pos = projectile.get_position()
    assert pos == (15.0, 25.0)


def test_projectile_get_velocity():
    """Test the get_velocity method of Projectile."""
    projectile = Projectile()
    
    # Activate with specific velocity
    projectile.activate(15.0, 25.0, 5.0, 3.0)
    
    # Get velocity
    vel = projectile.get_velocity()
    assert vel == (5.0, 3.0)


def test_collision_detection():
    """Test that the Collision class can be instantiated and has detect method."""
    collision = Collision()
    
    # Verify class instantiation
    assert isinstance(collision, Collision)
    
    # Verify detect method exists and returns boolean (even if it's a stub)
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_initialization():
    """Test that the State class can be initialized correctly."""
    state = State()
    
    # Verify initial state values
    assert state._score == 0
    assert state._round_number == 1
    assert state._game_over is False
    assert state._winner is None


def test_state_update():
    """Test that the State class has an update method."""
    state = State()
    
    # Verify method exists (implementation may be empty)
    state.update()
    
    # Should not raise an exception
    assert True


def test_state_getters_and_setters():
    """Test the getters and setters of State class."""
    state = State()
    
    # Test initial values
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Test setting values
    state.set_score(100)
    state.set_round_number(2)
    state.set_game_over(True)
    state.set_winner("Player1")
    
    # Test getting values
    assert state.get_score() == 100
    assert state.get_round_number() == 2
    assert state.is_game_over() is True
    assert state.get_winner() == "Player1"


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # The run method should exist and not raise an exception
    try:
        game.run()
        assert True
    except Exception:
        assert False, "Game.run() should not raise an exception"