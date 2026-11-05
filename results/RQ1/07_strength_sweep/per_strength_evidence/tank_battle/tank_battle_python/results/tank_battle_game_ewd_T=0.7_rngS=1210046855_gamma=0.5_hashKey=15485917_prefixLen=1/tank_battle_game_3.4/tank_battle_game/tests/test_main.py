"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core rule functionality
of the tank battle game works as expected. It verifies that all modules can be
imported correctly and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_import():
    """Test that the Game class can be imported successfully."""
    assert Game is not None


def test_tank_import():
    """Test that the Tank class can be imported successfully."""
    assert Tank is not None


def test_projectile_import():
    """Test that the Projectile class can be imported successfully."""
    assert Projectile is not None


def test_collision_import():
    """Test that the Collision class can be imported successfully."""
    assert Collision is not None


def test_state_import():
    """Test that the State class can be imported successfully."""
    assert State is not None


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    assert game is not None
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    # Since move() prints output, we just verify it doesn't raise an exception
    try:
        tank.move()
    except Exception:
        pytest.fail("Tank.move() raised an exception")


def test_tank_firing():
    """Test that the Tank can fire."""
    tank = Tank()
    # Since fire() prints output, we just verify it doesn't raise an exception
    try:
        tank.fire()
    except Exception:
        pytest.fail("Tank.fire() raised an exception")


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile()
    # Since move() prints output, we just verify it doesn't raise an exception
    try:
        projectile.move()
    except Exception:
        pytest.fail("Projectile.move() raised an exception")


def test_projectile_interaction():
    """Test that the Projectile can interact."""
    projectile = Projectile()
    # Since interact() prints output, we just verify it doesn't raise an exception
    try:
        projectile.interact()
    except Exception:
        pytest.fail("Projectile.interact() raised an exception")


def test_collision_detection():
    """Test that Collision can detect."""
    collision = Collision()
    # Since detect() prints output, we just verify it doesn't raise an exception
    try:
        collision.detect()
    except Exception:
        pytest.fail("Collision.detect() raised an exception")


def test_state_update():
    """Test that State can update."""
    state = State()
    # Since update() prints output, we just verify it doesn't raise an exception
    try:
        state.update(False)
    except Exception:
        pytest.fail("State.update() raised an exception")


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    # Since run() prints output, we just verify it doesn't raise an exception
    try:
        game.run()
    except Exception:
        pytest.fail("Game.run() raised an exception")