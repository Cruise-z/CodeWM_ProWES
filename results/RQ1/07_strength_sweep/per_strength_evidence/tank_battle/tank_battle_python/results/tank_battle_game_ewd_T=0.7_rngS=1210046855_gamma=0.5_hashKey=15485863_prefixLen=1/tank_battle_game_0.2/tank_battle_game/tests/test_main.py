"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together correctly.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank()
    
    # Verify tank has required methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile()
    
    # Verify projectile has required methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision()
    
    # Verify collision has required methods
    assert hasattr(collision, 'detect')
    assert hasattr(collision, 'check_tank_projectile_collision')
    assert hasattr(collision, 'check_projectile_wall_collision')
    assert callable(getattr(collision, 'detect'))
    assert callable(getattr(collision, 'check_tank_projectile_collision'))
    assert callable(getattr(collision, 'check_projectile_wall_collision'))


def test_state_management():
    """Test game state management functionality."""
    state = State()
    
    # Verify state has required methods and properties
    assert hasattr(state, 'game_running')
    assert hasattr(state, 'score')
    assert hasattr(state, 'level')
    assert hasattr(state, 'game_objects')
    
    assert hasattr(state, 'update')
    assert hasattr(state, 'set_game_running')
    assert hasattr(state, 'get_score')
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'get_level')
    assert hasattr(state, 'next_level')
    assert hasattr(state, 'add_game_object')
    assert hasattr(state, 'remove_game_object')
    assert hasattr(state, 'get_game_object')
    
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'set_game_running'))
    assert callable(getattr(state, 'get_score'))
    assert callable(getattr(state, 'increment_score'))
    assert callable(getattr(state, 'get_level'))
    assert callable(getattr(state, 'next_level'))
    assert callable(getattr(state, 'add_game_object'))
    assert callable(getattr(state, 'remove_game_object'))
    assert callable(getattr(state, 'get_game_object'))


def test_collision_detection_logic():
    """Test the core collision detection logic."""
    collision = Collision()
    
    # Test tank-projectile collision detection with no collision
    tank_pos = (0.0, 0.0)
    proj_pos = (20.0, 0.0)
    result = collision.check_tank_projectile_collision(tank_pos, proj_pos)
    assert result is False
    
    # Test tank-projectile collision detection with collision
    tank_pos = (0.0, 0.0)
    proj_pos = (5.0, 0.0)
    result = collision.check_tank_projectile_collision(tank_pos, proj_pos)
    assert result is True
    
    # Test projectile-wall collision detection with no collision
    proj_pos = (50.0, 50.0)
    boundaries = (0.0, 100.0, 0.0, 100.0)
    result = collision.check_projectile_wall_collision(proj_pos, boundaries)
    assert result is False
    
    # Test projectile-wall collision detection with collision
    proj_pos = (-10.0, 50.0)
    boundaries = (0.0, 100.0, 0.0, 100.0)
    result = collision.check_projectile_wall_collision(proj_pos, boundaries)
    assert result is True


def test_state_management_functions():
    """Test the core state management functions."""
    state = State()
    
    # Test initial state
    assert state.game_running is True
    assert state.score == 0
    assert state.level == 1
    assert state.game_objects == {}
    
    # Test score manipulation
    assert state.get_score() == 0
    state.increment_score(10)
    assert state.get_score() == 10
    
    # Test level progression
    assert state.get_level() == 1
    state.next_level()
    assert state.get_level() == 2
    
    # Test game object management
    state.add_game_object("tank1", {"type": "tank", "health": 100})
    assert state.get_game_object("tank1") is not None
    assert state.get_game_object("tank1")["type"] == "tank"
    
    state.remove_game_object("tank1")
    assert state.get_game_object("tank1") is None
    
    # Test game running status
    state.set_game_running(False)
    assert state.game_running is False
    state.set_game_running(True)
    assert state.game_running is True