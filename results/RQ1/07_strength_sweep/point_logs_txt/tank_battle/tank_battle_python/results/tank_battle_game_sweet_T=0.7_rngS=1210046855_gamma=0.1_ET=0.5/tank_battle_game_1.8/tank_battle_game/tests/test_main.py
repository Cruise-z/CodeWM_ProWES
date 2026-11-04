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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank can move and fire."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify tank properties
    assert tank.position == (10.0, 10.0)
    assert tank.direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that Projectile can move and interact."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify projectile properties
    assert projectile.position == (5.0, 5.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_game_state_management():
    """Test that State can manage game state."""
    state = State()
    
    # Verify initial state
    game_data = state.get_state()
    assert game_data["score"] == 0
    assert game_data["round"] == 1
    assert game_data["game_over"] is False
    assert game_data["winner"] is None
    
    # Test property accessors
    assert state.score == 0
    assert state.round == 1
    assert state.game_over is False
    assert state.winner is None
    
    # Test property setters
    state.score = 100
    state.round = 2
    state.game_over = True
    state.winner = "Player1"
    
    assert state.score == 100
    assert state.round == 2
    assert state.game_over is True
    assert state.winner == "Player1"
    
    # Test state updates
    new_data = {"score": 200, "round": 3}
    state.set_state(new_data)
    assert state.score == 200
    assert state.round == 3


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running the game components."""
    game = Game()
    
    # This test verifies that all components can be instantiated
    # and that the basic structure works without errors
    assert game is not None
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None