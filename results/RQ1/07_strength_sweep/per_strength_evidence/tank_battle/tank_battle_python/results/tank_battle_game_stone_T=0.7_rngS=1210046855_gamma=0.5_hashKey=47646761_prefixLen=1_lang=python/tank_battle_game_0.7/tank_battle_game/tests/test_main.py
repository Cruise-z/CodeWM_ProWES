"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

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
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank.get_position() == (0.0, 0.0)
    assert tank.get_health() == 100


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.get_position() == (0.0, 0.0)
    assert projectile.get_velocity() == (0.0, 0.0)
    assert projectile.is_active() is True


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_state = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state.get_state() == expected_state


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    result = game.run()
    assert result == "Game is running"


def test_tank_movement():
    """Test that the Tank.move() method executes without errors."""
    tank = Tank()
    # This should not raise an exception
    tank.move()


def test_tank_firing():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    # This should not raise an exception
    tank.fire()


def test_projectile_movement():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    # This should not raise an exception
    projectile.move()


def test_projectile_interaction():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    # This should not raise an exception
    projectile.interact()


def test_collision_detection():
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    # This should not raise an exception
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State.update() method executes without errors."""
    state = State()
    # This should not raise an exception
    state.update()


def test_game_components_are_correctly_assigned():
    """Test that Game correctly assigns its components."""
    game = Game()
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)