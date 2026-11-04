"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(5.0, 5.0))
    
    # Test initial position and direction
    assert tank.position == (5.0, 5.0)
    assert tank.direction == 0.0
    
    # Test setting direction
    tank.direction = 90.0
    assert tank.direction == 90.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test initial position and velocity
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test setting velocity
    projectile.velocity = (2.0, 2.0)
    assert projectile.velocity == (2.0, 2.0)
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Test that detect_wall_collision method exists
    assert hasattr(collision, 'detect_wall_collision')
    assert callable(getattr(collision, 'detect_wall_collision'))


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "round": 1,
        "is_game_over": False,
        "winner": None
    }
    assert initial_state == expected_initial
    
    # Test updating state
    state.update("projectile_hit")
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Test resetting state
    state.reset()
    reset_state = state.get_state()
    assert reset_state == expected_initial


def test_runtime_wiring():
    """Test that all components work together as expected in the game flow."""
    # Create game instance
    game = Game()
    
    # Verify all components are accessible
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Test that the run method executes without error
    try:
        game.run()
        # If we reach here, the method executed successfully
        assert True
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")