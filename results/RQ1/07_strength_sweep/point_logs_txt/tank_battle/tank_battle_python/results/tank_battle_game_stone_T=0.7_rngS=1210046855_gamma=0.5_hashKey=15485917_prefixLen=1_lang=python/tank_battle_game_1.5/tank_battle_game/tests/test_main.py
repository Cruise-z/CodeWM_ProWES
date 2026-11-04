"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core game logic
are functioning correctly according to the protocol specifications.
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
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert isinstance(state, State)
    assert state._game_time == 0
    assert state._scores == {'player_1': 0, 'player_2': 0}
    assert state._health == {'tank_1': 100, 'tank_2': 100}
    assert state._round_number == 1


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_movement():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    # Since move() just prints, we're checking it doesn't raise an exception
    try:
        tank.move()
    except Exception:
        pytest.fail("Tank.move() raised an exception")


def test_tank_firing():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    # Since fire() just prints, we're checking it doesn't raise an exception
    try:
        tank.fire()
    except Exception:
        pytest.fail("Tank.fire() raised an exception")


def test_projectile_movement():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    # Since move() just prints, we're checking it doesn't raise an exception
    try:
        projectile.move()
    except Exception:
        pytest.fail("Projectile.move() raised an exception")


def test_projectile_interaction():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    # Since interact() just prints, we're checking it doesn't raise an exception
    try:
        projectile.interact()
    except Exception:
        pytest.fail("Projectile.interact() raised an exception")


def test_collision_detection():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    # Since detect() just prints, we're checking it doesn't raise an exception
    try:
        collision.detect()
    except Exception:
        pytest.fail("Collision.detect() raised an exception")


def test_state_update():
    """Test that the State.update() method executes without errors."""
    state = State()
    # Since update() just prints, we're checking it doesn't raise an exception
    try:
        state.update()
    except Exception:
        pytest.fail("State.update() raised an exception")


def test_game_components_are_correctly_initialized():
    """Test that Game properly initializes its components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)