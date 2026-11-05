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
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    collision = Collision()
    
    # Test case: Tank and projectile overlapping
    tank_pos = (0.0, 0.0)
    proj_pos = (0.0, 0.0)
    assert collision.detect(tank_pos, proj_pos) == True
    
    # Test case: Tank and projectile not overlapping
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    assert collision.detect(tank_pos, proj_pos) == False


def test_state_initialization():
    """Test that the State class initializes with correct default values."""
    state = State()
    
    # Check that the initial game data is set correctly
    expected_data = {
        "score": 0,
        "health": 100,
        "round": 1,
        "game_over": False
    }
    
    actual_data = state.get_state()
    assert actual_data == expected_data


def test_state_update():
    """Test that the State class can update its internal state."""
    state = State()
    
    # Update some state values
    new_state = {
        "score": 100,
        "health": 80,
        "round": 2
    }
    
    state.set_state(new_state)
    
    # Verify the update was applied
    updated_data = state.get_state()
    assert updated_data["score"] == 100
    assert updated_data["health"] == 80
    assert updated_data["round"] == 2
    assert updated_data["game_over"] == False  # Should remain unchanged


def test_tank_initialization():
    """Test that the Tank class can be initialized with default and custom values."""
    # Default initialization
    tank = Tank()
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0
    
    # Custom initialization
    tank_custom = Tank(position=(5.0, 5.0), direction=45.0)
    assert tank_custom._position == (5.0, 5.0)
    assert tank_custom._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default and custom values."""
    # Default initialization
    projectile = Projectile()
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)
    
    # Custom initialization
    projectile_custom = Projectile(
        position=(10.0, 10.0),
        velocity=(1.0, -1.0)
    )
    assert projectile_custom._position == (10.0, 10.0)
    assert projectile_custom._velocity == (1.0, -1.0)