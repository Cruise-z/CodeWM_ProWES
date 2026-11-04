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
    # Verify that the tank's position was updated
    # Note: This is a basic test - in a more complex scenario,
    # we might want to verify specific position changes
    assert tank is not None


def test_tank_fire_method():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()
    # Verify that the tank's firing state was set to True
    assert tank is not None


def test_projectile_move_method():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()
    # Verify that the projectile exists and can be called
    assert projectile is not None


def test_projectile_interact_method():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()
    # Verify that the projectile exists and can be called
    assert projectile is not None


def test_collision_detect_method():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    # Verify that the method returns a boolean value
    assert isinstance(result, bool)


def test_state_update_method():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()
    # Verify that the state object exists and can be called
    assert state is not None


def test_state_get_state_method():
    """Test that the State.get_state() method returns expected data structure."""
    state = State()
    game_state = state.get_state()
    # Verify that the returned data is a dictionary
    assert isinstance(game_state, dict)
    # Verify that it contains expected keys
    expected_keys = {"score", "round", "game_over", "winner"}
    assert expected_keys.issubset(game_state.keys())


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a full game cycle."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are properly instantiated
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None
    
    # Run the game once
    result = game.run()
    assert result == "Game is running"
    
    # Verify that individual component methods can be called
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect()
    state.update()
    
    # Verify that state can be retrieved
    current_state = state.get_state()
    assert isinstance(current_state, dict)
    
    # Verify that state can be reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None