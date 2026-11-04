"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    """Test that the State class can be initialized with default values."""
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
    """Test that the Collision.detect() method executes without errors."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_method():
    """Test that the State.update() method executes without errors."""
    state = State()
    state.update()


def test_state_get_and_set_methods():
    """Test that the State.get_state() and State.set_state() methods work correctly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    
    # Modify and set state
    new_state = {"score": 50, "round": 2, "game_over": True, "winner": "Player"}
    state.set_state(new_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state == new_state


def test_runtime_wiring():
    """Test basic runtime wiring by ensuring all components can be imported and instantiated."""
    # Import and instantiate all components used in the game
    game_components = [
        Game(),
        Tank(),
        Projectile(),
        Collision(),
        State()
    ]
    
    # Verify all components are properly instantiated
    for component in game_components:
        assert component is not None