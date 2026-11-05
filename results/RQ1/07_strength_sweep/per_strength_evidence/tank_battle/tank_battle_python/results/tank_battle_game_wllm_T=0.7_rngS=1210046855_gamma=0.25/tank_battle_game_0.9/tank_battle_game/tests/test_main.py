"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game's domain logic.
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


def test_game_components_exist():
    """Test that all required components are properly instantiated in the Game."""
    game = Game()
    
    # Check that all required components exist
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    collision = Collision()
    
    # Test case where collision occurs
    tank_pos = (0.0, 0.0)
    proj_pos = (0.0, 0.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test case where no collision occurs
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_state_management():
    """Test that the State class manages game state correctly."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    
    # Test setting new state
    new_state = {"score": 100, "health": 50, "round": 2, "game_over": True}
    state.set_state(new_state)
    
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["health"] == 50
    assert updated_state["round"] == 2
    assert updated_state["game_over"] is True


def test_runtime_wiring():
    """Test that the runtime entry point can be called without errors."""
    # Import main function
    from Main import main
    
    # Call main function and check return value
    result = main()
    assert result == "Game started successfully"