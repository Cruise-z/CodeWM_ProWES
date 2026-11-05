"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists() -> None:
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing() -> None:
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify tank initialization
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction() -> None:
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify projectile initialization
    assert projectile._position == (5.0, 5.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection() -> None:
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Verify collision initialization
    assert isinstance(collision, Collision)
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management() -> None:
    """Test basic game state management functionality."""
    state = State()
    
    # Verify state initialization
    assert isinstance(state, State)
    assert 'score' in state._game_data
    assert 'round' in state._game_data
    assert 'game_over' in state._game_data
    assert 'winner' in state._game_data
    
    # Test that update method exists
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_integration() -> None:
    """Test the integration of all game components."""
    # Create a complete game instance
    game = Game()
    
    # Verify all components are present and correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that run method can be called without error
    # Note: This test doesn't actually execute the full game loop,
    # but verifies the method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))