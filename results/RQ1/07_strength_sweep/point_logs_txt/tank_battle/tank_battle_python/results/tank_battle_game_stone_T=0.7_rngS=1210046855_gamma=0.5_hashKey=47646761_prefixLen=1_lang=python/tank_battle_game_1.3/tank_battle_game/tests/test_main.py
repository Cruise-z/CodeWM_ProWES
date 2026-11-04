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


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    initial_position = tank.get_position()
    tank.move()
    new_position = tank.get_position()
    # Position should have changed after movement
    assert new_position != initial_position


def test_projectile_movement():
    """Test that the Projectile can move without errors."""
    projectile = Projectile()
    initial_position = projectile.get_position()
    # Activate projectile before moving
    projectile.activate()
    projectile.move()
    new_position = projectile.get_position()
    # Position should have changed after movement
    assert new_position != initial_position


def test_collision_detection():
    """Test that Collision detection works with basic setup."""
    tank = Tank()
    projectile = Projectile()
    
    # Set both tank and projectile to same position for collision
    tank.set_position((0.0, 0.0))
    projectile.set_position((0.0, 0.0))
    projectile.activate()
    
    collision = Collision()
    result = collision.detect(tank, projectile)
    # Should detect collision since they're at the same position
    assert result is True


def test_game_state_update():
    """Test that State.update() method executes without errors."""
    state = State()
    initial_round = state.get_round_number()
    state.update()
    new_round = state.get_round_number()
    # Round number should have incremented
    assert new_round == initial_round + 1