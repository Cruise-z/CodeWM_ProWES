"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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


def test_game_components_exist():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection_functionality():
    """Test the collision detection logic with a simple case."""
    collision = Collision()
    
    # Test case where collision should occur (objects too close)
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.5, 0.0),
        tank_radius=1.0,
        projectile_radius=0.5
    )
    assert result is True
    
    # Test case where collision should not occur (objects far apart)
    result = collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(5.0, 0.0),
        tank_radius=1.0,
        projectile_radius=0.5
    )
    assert result is False


def test_state_update_functionality():
    """Test that the state can be updated and retrieved."""
    state = State()
    
    # Initial state check
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round"] == 1
    assert initial_state["is_game_over"] is False
    
    # Update state
    new_state = {
        "score": 100,
        "health": 80,
        "round": 2,
        "is_game_over": False
    }
    state.set_state(new_state)
    
    # Verify update worked
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["health"] == 80
    assert updated_state["round"] == 2
    assert updated_state["is_game_over"] is False


def test_game_run_method():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Check that it returns the expected string
    assert result == "Game loop executed successfully"