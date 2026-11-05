"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when objects overlap
    assert collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(0.0, 0.0)
    ) == True
    
    # Test no collision when objects are far apart
    assert collision.detect(
        tank_position=(0.0, 0.0),
        projectile_position=(2.0, 2.0)
    ) == False


def test_state_update_hit_event():
    """Test that the state updates correctly on a 'hit' event."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state['health'] == 100
    assert initial_state['score'] == 0
    assert initial_state['game_over'] == False
    
    # Apply hit event
    state.update("hit", {"damage": 20, "winner": "player"})
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state['health'] == 80  # 100 - 20
    assert updated_state['score'] == 0    # No change for hit event
    assert updated_state['game_over'] == False
    assert updated_state['winner'] == "player"


def test_state_update_miss_event():
    """Test that the state updates correctly on a 'miss' event."""
    state = State()
    
    # Apply miss event
    state.update("miss", {"points": 10})
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state['health'] == 100  # No change for miss event
    assert updated_state['score'] == 10    # 0 + 10
    assert updated_state['game_over'] == False


def test_state_update_game_over_event():
    """Test that the state updates correctly on a 'game_over' event."""
    state = State()
    
    # Apply game over event
    state.update("game_over", {"winner": "enemy"})
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state['health'] == 100   # No change for game over event
    assert updated_state['score'] == 0      # No change for game over event
    assert updated_state['game_over'] == True
    assert updated_state['winner'] == "enemy"


def test_state_reset():
    """Test that the state can be reset to initial values."""
    state = State()
    
    # Modify state
    state.update("hit", {"damage": 30})
    state.update("miss", {"points": 15})
    
    # Verify modification
    modified_state = state.get_state()
    assert modified_state['health'] == 70
    assert modified_state['score'] == 15
    
    # Reset state
    state.update("reset")
    
    # Verify reset
    reset_state = state.get_state()
    assert reset_state['health'] == 100
    assert reset_state['score'] == 0
    assert reset_state['game_over'] == False
    assert reset_state['winner'] is None


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_move_method_exists():
    """Test that the Tank class has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_fire_method_exists():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_move_method_exists():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interact_method_exists():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))