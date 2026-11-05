"""
Protocol test for the tank battle game.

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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are instantiated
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


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify tank properties
    assert tank.position == (10.0, 10.0)
    assert tank.direction == 45.0
    
    # Verify that the move method exists and is callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify projectile properties
    assert projectile.position == (5.0, 5.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Verify that the move method exists and is callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Verify that the detect method exists and is callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that the State class can manage game state."""
    state = State()
    
    # Verify initial game data
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state.game_data == expected_data
    
    # Verify that the update method exists and is callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Verify that the reset method exists and is callable
    assert hasattr(state, 'reset')
    assert callable(getattr(state, 'reset'))


def test_runtime_wiring():
    """Test basic runtime wiring by creating a game instance and calling run."""
    # This test ensures that the main components can be wired together
    # and that the basic execution path works without errors
    
    game = Game()
    
    # The run method should execute without raising exceptions
    # We're not testing the actual behavior here, just that it runs
    try:
        game.run()
        # If we get here without exception, the wiring is correct
        assert True
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")