"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_move_method():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    tank.move()
    # Verify that move doesn't throw an exception
    assert tank is not None


def test_tank_fire_method():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()
    # Verify that fire doesn't throw an exception
    assert tank is not None


def test_projectile_move_method():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()
    # Verify that move doesn't throw an exception
    assert projectile is not None


def test_projectile_interact_method():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()
    # Verify that interact doesn't throw an exception
    assert projectile is not None


def test_collision_detect_method():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    # Verify that detect doesn't throw an exception and returns a boolean
    assert isinstance(result, bool)


def test_state_update_method():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()
    # Verify that update doesn't throw an exception
    assert state is not None


def test_state_getters():
    """Test that the State getters return expected default values."""
    state = State()
    
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None


def test_state_reset():
    """Test that the State.reset() method resets values correctly."""
    state = State()
    
    # Modify some state values
    state._score = 100
    state._round_number = 5
    state._game_over = True
    state._winner = "Test Player"
    
    # Reset the state
    state.reset()
    
    # Verify that all values are reset to defaults
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert state.is_game_over() is False
    assert state.get_winner() is None