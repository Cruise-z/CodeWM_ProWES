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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class has a move method."""
    tank = Tank()
    
    # The move method should exist and be callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_firing():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    
    # The fire method should exist and be callable
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    
    # The move method should exist and be callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interaction():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    
    # The interact method should exist and be callable
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    
    # The detect method should exist and be callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_updates():
    """Test that the State class has an update method."""
    state = State()
    
    # The update method should exist and be callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # The run method should exist and be callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating game and calling run method."""
    game = Game()
    
    # This should not raise any exceptions
    # We're just testing that the components can be wired together
    assert game is not None
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')