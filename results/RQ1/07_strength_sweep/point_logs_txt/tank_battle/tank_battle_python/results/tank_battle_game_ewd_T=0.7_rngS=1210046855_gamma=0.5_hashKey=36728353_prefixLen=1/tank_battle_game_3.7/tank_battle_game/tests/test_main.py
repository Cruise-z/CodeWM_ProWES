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
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False
    }
    assert state.get_state() == expected_state


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position
    projectile = Projectile(position=(0.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_update():
    """Test that the State class can update its internal state."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['level'] == 1
    assert initial_state['game_over'] is False
    
    # Update score and health
    state.increment_score(10)
    state.update_health(-20)
    
    # Verify updated state
    updated_state = state.get_state()
    assert updated_state['score'] == 10
    assert updated_state['health'] == 80
    assert updated_state['level'] == 1
    assert updated_state['game_over'] is False


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))