"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    
    # Verify that all required components are properly initialized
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


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    # Create instances of required classes
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 1.0))
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    
    # With positions (0,0) and (1,1), distance is sqrt(2) ≈ 1.414
    # Collision threshold is 2.0 (sqrt(4)), so they should collide
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects are far apart."""
    # Create instances of required classes
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(3.0, 3.0))
    collision = Collision()
    
    # Test collision detection when objects are far apart
    result = collision.detect(tank, projectile)
    
    # With positions (0,0) and (3,3), distance is sqrt(18) ≈ 4.24
    # Collision threshold is 2.0, so they should not collide
    assert result is False


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test updating score
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Test advancing round
    state.next_round()
    updated_state = state.get_state()
    assert updated_state["round"] == 2
    
    # Test ending game
    state.end_game("Player1")
    updated_state = state.get_state()
    assert updated_state["game_over"] is True
    assert updated_state["winner"] == "Player1"