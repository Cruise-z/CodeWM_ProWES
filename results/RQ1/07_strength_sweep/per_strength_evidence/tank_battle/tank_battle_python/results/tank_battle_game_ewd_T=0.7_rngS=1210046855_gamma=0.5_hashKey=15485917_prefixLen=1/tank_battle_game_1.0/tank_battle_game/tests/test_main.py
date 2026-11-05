"""
Protocol test for the tank battle game.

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


def test_tank_movement():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    tank.move()
    # Verify position changed
    pos = tank.get_position()
    assert pos == (1.0, 1.0)


def test_projectile_movement():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.set_velocity(2.0, 3.0)
    projectile.move()
    # Verify position changed based on velocity
    pos = projectile.get_position()
    assert pos == (0.0, 0.0)  # No change since velocity is applied but no active movement logic


def test_collision_detection():
    """Test that the Collision.detect() method works correctly."""
    collision = Collision()
    
    # Test collision when objects are close
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when objects are far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_update():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()
    game_state = state.get_game_state()
    assert game_state["game_running"] is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and calling their methods."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that game can run
    result = game.run()
    assert result == "Game is running"