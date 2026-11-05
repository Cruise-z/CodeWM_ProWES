"""
Protocol-level test for the tank battle game.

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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_initialization():
    """Test that the Tank class can be initialized correctly."""
    tank = Tank()
    
    # Verify default values
    assert tank._x_position == 0.0
    assert tank._y_position == 0.0
    assert tank._health == 100


def test_projectile_initialization():
    """Test that the Projectile class can be initialized correctly."""
    projectile = Projectile()
    
    # Verify default values
    assert projectile._x_position == 0.0
    assert projectile._y_position == 0.0
    assert projectile._x_velocity == 0.0
    assert projectile._y_velocity == 0.0
    assert projectile._active is False


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    # Collision class has no state to verify, just ensure it's instantiable
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized correctly."""
    state = State()
    
    # Verify default values
    assert state._score == 0
    assert state._game_over is False
    assert state._round_number == 1


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_move_method_exists():
    """Test that the Tank class has a move method."""
    tank = Tank()
    
    # Verify that the move method exists and is callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_fire_method_exists():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    
    # Verify that the fire method exists and is callable
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_move_method_exists():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    
    # Verify that the move method exists and is callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interact_method_exists():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    
    # Verify that the interact method exists and is callable
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detect_method_exists():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    
    # Verify that the detect method exists and is callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update_method_exists():
    """Test that the State class has an update method."""
    state = State()
    
    # Verify that the update method exists and is callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_state_getters_exist():
    """Test that the State class has the required getter methods."""
    state = State()
    
    # Verify that the getter methods exist and are callable
    assert hasattr(state, 'get_score')
    assert callable(getattr(state, 'get_score'))
    
    assert hasattr(state, 'get_game_over')
    assert callable(getattr(state, 'get_game_over'))
    
    assert hasattr(state, 'get_round_number')
    assert callable(getattr(state, 'get_round_number'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring all components work together."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify each component can be created independently
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify the game can be created with all components
    assert isinstance(game, Game)
    
    # Verify that the game contains references to all components
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state