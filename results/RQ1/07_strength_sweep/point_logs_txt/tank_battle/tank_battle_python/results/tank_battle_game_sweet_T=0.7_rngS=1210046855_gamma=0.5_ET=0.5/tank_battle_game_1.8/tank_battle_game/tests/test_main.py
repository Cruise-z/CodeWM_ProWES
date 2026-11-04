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
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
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


def test_tank_fire_method():
    """Test that the Tank.fire() method executes without errors."""
    tank = Tank()
    tank.fire()


def test_projectile_move_method():
    """Test that the Projectile.move() method executes without errors."""
    projectile = Projectile()
    projectile.move()


def test_projectile_interact_method():
    """Test that the Projectile.interact() method executes without errors."""
    projectile = Projectile()
    projectile.interact()


def test_collision_detect_method():
    """Test that the Collision.detect() method executes and returns a boolean."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_method():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()


def test_state_get_state_method():
    """Test that the State.get_state() method returns a dictionary."""
    state = State()
    state_data = state.get_state()
    assert isinstance(state_data, dict)


def test_state_set_state_method():
    """Test that the State.set_state() method accepts a dictionary."""
    state = State()
    new_state = {'score': 50, 'health': 75}
    state.set_state(new_state)
    assert state.get_state()['score'] == 50
    assert state.get_state()['health'] == 75


def test_state_reset_method():
    """Test that the State.reset() method resets the state to defaults."""
    state = State()
    # Modify the state
    state.set_state({'score': 100, 'health': 50})
    # Reset the state
    state.reset()
    # Check that it's back to defaults
    assert state.get_state()['score'] == 0
    assert state.get_state()['health'] == 100
    assert state.get_state()['game_over'] is False
    assert state.get_state()['winner'] is None


def test_runtime_wiring():
    """Test basic runtime wiring by creating a complete game instance."""
    # This test ensures all components can be imported and instantiated together
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can run without exceptions
    result = game.run()
    assert result == "Game is running"