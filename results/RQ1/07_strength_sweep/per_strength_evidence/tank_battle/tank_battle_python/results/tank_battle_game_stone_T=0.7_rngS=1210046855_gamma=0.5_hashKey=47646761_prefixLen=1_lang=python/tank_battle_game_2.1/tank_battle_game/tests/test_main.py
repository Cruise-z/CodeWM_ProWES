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
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    tank.move()
    # Verify that move doesn't throw an exception
    assert tank is not None


def test_tank_firing():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()
    # Verify that fire doesn't throw an exception
    assert tank is not None


def test_projectile_movement():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()
    # Verify that move doesn't throw an exception
    assert projectile is not None


def test_projectile_interaction():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()
    # Verify that interact doesn't throw an exception
    assert projectile is not None


def test_collision_detection():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    # Verify that detect doesn't throw an exception
    assert collision is not None
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()
    # Verify that update doesn't throw an exception
    assert state is not None


def test_game_components_are_properly_bound():
    """Test that Game properly binds all its components."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_simple_collision_detection():
    """Test one small core rule: collision detection returns a boolean."""
    collision = Collision()
    result = collision.detect()
    
    # The core rule is that collision detection returns a boolean
    assert isinstance(result, bool)
    
    # Since our implementation currently always returns False,
    # we verify that behavior
    assert result is False