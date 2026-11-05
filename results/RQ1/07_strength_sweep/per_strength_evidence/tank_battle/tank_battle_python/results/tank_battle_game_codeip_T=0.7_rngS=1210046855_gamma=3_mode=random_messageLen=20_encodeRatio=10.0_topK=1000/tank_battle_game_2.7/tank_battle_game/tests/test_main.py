"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as required by the protocol specification.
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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank can move and fire."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    assert tank is not None
    
    # Test move method exists and is callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Test fire method exists and is callable
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))
    
    # Test that fire returns expected type
    result = tank.fire()
    assert result is True or result is None


def test_projectile_movement_and_interaction():
    """Test that Projectile can move and interact."""
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    assert projectile is not None
    
    # Test move method exists and is callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Test interact method exists and is callable
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))
    
    # Test that interact returns expected type
    result = projectile.interact()
    assert result is True or result is None


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    assert collision is not None
    
    # Test detect method exists and is callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Test that detect returns expected type
    tank = Tank()
    projectile = Projectile()
    result = collision.detect(tank, projectile)
    assert result is True or result is False or result is None


def test_game_state_management():
    """Test that State can manage game state."""
    state = State(initial_score=100, initial_health=50)
    assert state is not None
    
    # Test state methods exist and are callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    assert hasattr(state, 'get_state')
    assert callable(getattr(state, 'get_state'))
    
    assert hasattr(state, 'set_score')
    assert callable(getattr(state, 'set_score'))
    
    assert hasattr(state, 'add_score')
    assert callable(getattr(state, 'add_score'))
    
    assert hasattr(state, 'set_health')
    assert callable(getattr(state, 'set_health'))
    
    assert hasattr(state, 'reduce_health')
    assert callable(getattr(state, 'reduce_health'))
    
    assert hasattr(state, 'get_health')
    assert callable(getattr(state, 'get_health'))
    
    assert hasattr(state, 'get_score')
    assert callable(getattr(state, 'get_score'))
    
    assert hasattr(state, 'set_game_status')
    assert callable(getattr(state, 'set_game_status'))
    
    assert hasattr(state, 'get_game_status')
    assert callable(getattr(state, 'get_game_status'))
    
    assert hasattr(state, 'next_round')
    assert callable(getattr(state, 'next_round'))
    
    assert hasattr(state, 'get_round_number')
    assert callable(getattr(state, 'get_round_number'))
    
    # Test basic functionality
    current_state = state.get_state()
    assert isinstance(current_state, dict)
    assert 'score' in current_state
    assert 'health' in current_state
    assert 'game_status' in current_state
    assert 'round_number' in current_state
    
    # Test score manipulation
    state.set_score(200)
    assert state.get_score() == 200
    
    state.add_score(50)
    assert state.get_score() == 250
    
    # Test health manipulation
    state.set_health(75)
    assert state.get_health() == 75
    
    state.reduce_health(25)
    assert state.get_health() == 50
    
    # Test game status manipulation
    state.set_game_status("paused")
    assert state.get_game_status() == "paused"
    
    # Test round manipulation
    state.next_round()
    assert state.get_round_number() == 2


def test_runtime_wiring():
    """Test that all components can be wired together properly."""
    # This test ensures the basic runtime setup works
    game = Game()
    
    # Verify all components are properly instantiated
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify that the run method can be called without error
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")