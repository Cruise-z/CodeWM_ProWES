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
    """Test that the Game class can be initialized successfully."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank()
    
    # Verify that tank has movement and firing methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile()
    
    # Verify that projectile has movement and interaction methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Verify that collision has detection method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify that state has required methods
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_score')
    assert hasattr(state, 'get_round')
    assert hasattr(state, 'is_game_over')
    assert hasattr(state, 'set_score')
    assert hasattr(state, 'set_game_over')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_score'))
    assert callable(getattr(state, 'get_round'))
    assert callable(getattr(state, 'is_game_over'))
    assert callable(getattr(state, 'set_score'))
    assert callable(getattr(state, 'set_game_over'))


def test_game_state_updates():
    """Test that game state updates correctly."""
    state = State()
    
    # Initially, game should not be over and score should be 0
    assert state.get_score() == 0
    assert state.get_round() == 1
    assert not state.is_game_over()
    
    # Set score to trigger game over
    state.set_score(100)
    state.update()
    
    # After update, game should be over
    assert state.is_game_over()
    
    # Reset score and check round increment
    state.set_score(50)
    state.set_game_over(False)
    state.update()
    
    # Round should have incremented
    assert state.get_round() == 2